
package com.eventplatform.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.eventplatform.dto.request.RegistrationCreateRequest;
import com.eventplatform.dto.response.RegistrationResponse;
import com.eventplatform.entity.Event;
import com.eventplatform.entity.EventStatus;
import com.eventplatform.entity.Registration;
import com.eventplatform.entity.RegistrationStatus;
import com.eventplatform.entity.TicketCategory;
import com.eventplatform.event.RegistrationCancelledEvent;
import com.eventplatform.event.RegistrationConfirmedEvent;
import com.eventplatform.exception.ResourceNotFoundException;
import com.eventplatform.repository.EventRepository;
import com.eventplatform.repository.RegistrationRepository;
import com.eventplatform.repository.TicketCategoryRepository;
import com.eventplatform.service.RegistrationFieldValueService;
import com.eventplatform.service.RegistrationService;

@Service
@Transactional
public class RegistrationServiceImpl implements RegistrationService {

	private final RegistrationRepository registrationRepository;
	private final EventRepository eventRepository;
	private final TicketCategoryRepository ticketCategoryRepository;
	private final RegistrationFieldValueService registrationFieldValueService;
	private final ApplicationEventPublisher eventPublisher;

	public RegistrationServiceImpl(RegistrationRepository registrationRepository, EventRepository eventRepository,
			TicketCategoryRepository ticketCategoryRepository,
			RegistrationFieldValueService registrationFieldValueService, ApplicationEventPublisher eventPublisher) {

		this.registrationRepository = registrationRepository;
		this.eventRepository = eventRepository;
		this.ticketCategoryRepository = ticketCategoryRepository;
		this.registrationFieldValueService = registrationFieldValueService;
		this.eventPublisher = eventPublisher;
	}

	// 1. Register a participant for an event.
	@Override
	public RegistrationResponse registerParticipant(Long eventId, RegistrationCreateRequest request) {

		Event event = eventRepository.findById(eventId)
				.orElseThrow(() -> new ResourceNotFoundException("Event not found"));

		// Only published events accept registrations.
		if (event.getStatus() != EventStatus.PUBLISHED) {
			throw new IllegalArgumentException("Registration is not available for this event");
		}

		LocalDateTime now = LocalDateTime.now();

		// Event must not have started.
		if (event.getStartDateTime() == null || !event.getStartDateTime().isAfter(now)) {

			throw new IllegalArgumentException("Registration is closed because the event has started");
		}

		// Find ticket category belonging to this event.
		TicketCategory category = ticketCategoryRepository.findByIdAndEventId(request.getTicketCategoryId(), eventId)
				.orElseThrow(() -> new ResourceNotFoundException("Ticket category not found for this event"));

		// Check ticket registration period.
		if (now.isBefore(category.getRegistrationStartDate()) || now.isAfter(category.getRegistrationEndDate())) {

			throw new IllegalArgumentException("Ticket sales are not currently open");
		}

		// Check available ticket quantity.
		if (category.getRemainingQuantity() <= 0) {
			throw new IllegalArgumentException("No tickets are available in this category");
		}

		// Only free tickets are supported in this version.
		// TicketCategory currently has no price field.

		Registration registration = new Registration();

		registration.setParticipantName(request.getParticipantName().trim());

		registration.setParticipantEmail(request.getParticipantEmail().trim().toLowerCase(Locale.ROOT));

		registration.setParticipantPhone(request.getParticipantPhone());

		registration.setStatus(RegistrationStatus.CONFIRMED);
		registration.setEvent(event);
		registration.setTicketCategory(category);

		// Save registration first to generate its ID.
		Registration savedRegistration = registrationRepository.save(registration);

		// Validate and save dynamic form answers.
		registrationFieldValueService.saveRegistrationFieldValues(savedRegistration.getId(), eventId,
				request.getCustomFields());

		// Increase registered ticket count.
		category.setRegisteredCount(category.getRegisteredCount() + 1);

		ticketCategoryRepository.save(category);

		// Publish confirmation event after registration processing.
		// Listener sends email only after transaction commits.
		eventPublisher.publishEvent(new RegistrationConfirmedEvent(savedRegistration.getParticipantEmail(),
				savedRegistration.getParticipantName(), savedRegistration.getRegistrationCode(),
				savedRegistration.getEvent().getTitle(), savedRegistration.getTicketCategory().getName(),
				savedRegistration.getEvent().getStartDateTime(), savedRegistration.getEvent().getVenue()));

		return mapToResponse(savedRegistration);
	}

	// 2. Find registration using its unique registration code.
	@Override
	@Transactional(readOnly = true)
	public RegistrationResponse getRegistrationByCode(String registrationCode) {

		Registration registration = registrationRepository.findByRegistrationCode(registrationCode)
				.orElseThrow(() -> new ResourceNotFoundException("Registration not found"));

		return mapToResponse(registration);
	}

	// 3. Get all registrations for an organization's event.
	@Override
	@Transactional(readOnly = true)
	public List<RegistrationResponse> getEventRegistrations(Long eventId, Long organizationId) {

		eventRepository.findByIdAndOrganizationId(eventId, organizationId)
				.orElseThrow(() -> new ResourceNotFoundException("Event not found or you do not have permission"));

		return registrationRepository.findAllByEventId(eventId).stream().map(this::mapToResponse).toList();
	}

	// 4. Cancel a registration.
	@Override
	public void cancelRegistration(String registrationCode, Long organizationId) {

		Registration registration = registrationRepository.findByRegistrationCode(registrationCode)
				.orElseThrow(() -> new ResourceNotFoundException("Registration not found"));

		if (!registration.getEvent().getOrganization().getId().equals(organizationId)) {

			throw new ResourceNotFoundException("Registration not found for this organization");
		}

		if (registration.getStatus() == RegistrationStatus.CANCELLED) {

			throw new IllegalArgumentException("Registration is already cancelled");
		}

		registration.setStatus(RegistrationStatus.CANCELLED);

		TicketCategory category = registration.getTicketCategory();

		if (category.getRegisteredCount() > 0) {
			category.setRegisteredCount(category.getRegisteredCount() - 1);
		}

		registrationRepository.save(registration);
		ticketCategoryRepository.save(category);

		eventPublisher.publishEvent(
				new RegistrationCancelledEvent(registration.getParticipantEmail(), registration.getParticipantName(),
						registration.getRegistrationCode(), registration.getEvent().getTitle(), category.getName()));
	}

	// 5. Convert entity into response DTO.
	private RegistrationResponse mapToResponse(Registration registration) {

		return new RegistrationResponse(registration.getId(), registration.getRegistrationCode(),
				registration.getParticipantName(), registration.getParticipantEmail(),
				registration.getParticipantPhone(), registration.getStatus(), registration.getEvent().getId(),
				registration.getEvent().getTitle(), registration.getTicketCategory().getId(),
				registration.getTicketCategory().getName(), registration.getRegisteredAt());
	}
}
