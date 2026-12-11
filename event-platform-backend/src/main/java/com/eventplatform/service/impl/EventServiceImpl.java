
package com.eventplatform.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.eventplatform.dto.request.EventCreateRequest;
import com.eventplatform.dto.response.EventResponse;
import com.eventplatform.dto.response.PublicEventResponse;
import com.eventplatform.dto.response.TicketCategoryResponse;
import com.eventplatform.entity.Event;
import com.eventplatform.entity.EventStatus;
import com.eventplatform.entity.Organization;
import com.eventplatform.event.EventStatusChangedEvent;
import com.eventplatform.exception.InvalidEventDateException;
import com.eventplatform.exception.ResourceNotFoundException;
import com.eventplatform.repository.EventRepository;
import com.eventplatform.repository.OrganizationRepository;
import com.eventplatform.repository.RegistrationRepository;
import com.eventplatform.repository.TicketCategoryRepository;
import com.eventplatform.service.EventService;

@Service
@Transactional
public class EventServiceImpl implements EventService {

	private final EventRepository eventRepository;
	private final OrganizationRepository organizationRepository;
	private final TicketCategoryRepository ticketCategoryRepository;
	private final RegistrationRepository registrationRepository;
	private final ApplicationEventPublisher eventPublisher;

	public EventServiceImpl(EventRepository eventRepository, OrganizationRepository organizationRepository,
			TicketCategoryRepository ticketCategoryRepository, RegistrationRepository registrationRepository,
			ApplicationEventPublisher eventPublisher) {

		this.eventRepository = eventRepository;
		this.organizationRepository = organizationRepository;
		this.ticketCategoryRepository = ticketCategoryRepository;
		this.registrationRepository = registrationRepository;
		this.eventPublisher = eventPublisher;
	}

	// 1. Create a new event
	@Override
	public EventResponse createEvent(EventCreateRequest request, Long organizationId) {

		Organization organization = organizationRepository.findById(organizationId)
				.orElseThrow(() -> new ResourceNotFoundException("Organization not found with id: " + organizationId));

		validateEventDates(request.getStartDateTime(), request.getEndDateTime());

		Event event = new Event();

		event.setTitle(request.getTitle().trim());
		event.setDescription(request.getDescription());
		event.setVenue(request.getVenue());
		event.setStartDateTime(request.getStartDateTime());
		event.setEndDateTime(request.getEndDateTime());
		event.setCoverImageUrl(request.getCoverImageUrl());
		event.setSlug(generateUniqueSlug(request.getTitle()));
		event.setStatus(EventStatus.DRAFT);
		event.setOrganization(organization);

		Event savedEvent = eventRepository.save(event);

		return mapToResponse(savedEvent);
	}

	// 2. Get all events of an organization
	@Override
	@Transactional(readOnly = true)
	public List<EventResponse> getOrganizationEvents(Long organizationId) {

		return eventRepository.findAllByOrganizationId(organizationId).stream().map(this::mapToResponse).toList();
	}

	// 3. Get one event by ID
	@Override
	@Transactional(readOnly = true)
	public EventResponse getEventById(Long eventId, Long organizationId) {

		Event event = eventRepository.findByIdAndOrganizationId(eventId, organizationId)
				.orElseThrow(() -> new ResourceNotFoundException("Event not found with id: " + eventId));

		return mapToResponse(event);
	}

	// 4. Update event details
	@Override
	public EventResponse updateEvent(Long eventId, EventCreateRequest request, Long organizationId) {

		Event event = eventRepository.findByIdAndOrganizationId(eventId, organizationId)
				.orElseThrow(() -> new ResourceNotFoundException("Event not found with id: " + eventId));

		validateEventDates(request.getStartDateTime(), request.getEndDateTime());

		event.setTitle(request.getTitle().trim());
		event.setDescription(request.getDescription());
		event.setVenue(request.getVenue());
		event.setStartDateTime(request.getStartDateTime());
		event.setEndDateTime(request.getEndDateTime());
		event.setCoverImageUrl(request.getCoverImageUrl());

		Event updatedEvent = eventRepository.save(event);

		return mapToResponse(updatedEvent);
	}

	// 5. Safely delete an event
	@Override
	public void deleteEvent(Long eventId, Long organizationId) {

		Event event = eventRepository.findByIdAndOrganizationId(eventId, organizationId)
				.orElseThrow(() -> new ResourceNotFoundException("Event not found with id: " + eventId));

		// Do not delete events that have registration history.
		long registrationCount = registrationRepository.countByEventId(eventId);

		if (registrationCount > 0) {
			throw new IllegalArgumentException("This event cannot be deleted because it has " + registrationCount
					+ " registration(s). You can close or unpublish the event instead.");
		}

		try {
			eventRepository.delete(event);

			// Execute the SQL delete now so database constraints are checked here.
			eventRepository.flush();

		} catch (DataIntegrityViolationException exception) {

			throw new IllegalArgumentException("This event cannot be deleted because it has related records, "
					+ "such as ticket categories, registration form fields, or landing page data. "
					+ "Please keep the event or archive it instead.");
		}
	}

	// 6. Update event status and notify organization
	@Override
	public EventResponse updateEventStatus(Long eventId, Long organizationId, EventStatus status) {

		Event event = eventRepository.findByIdAndOrganizationId(eventId, organizationId)
				.orElseThrow(() -> new ResourceNotFoundException("Event not found with id: " + eventId));

		event.setStatus(status);

		Event updatedEvent = eventRepository.save(event);

		eventPublisher.publishEvent(new EventStatusChangedEvent(updatedEvent.getOrganization().getEmail(),
				updatedEvent.getOrganization().getOrganizationName(), updatedEvent.getTitle(), updatedEvent.getSlug(),
				updatedEvent.getStatus().name()));

		return mapToResponse(updatedEvent);
	}

	// 7. Validate event dates
	private void validateEventDates(LocalDateTime startDateTime, LocalDateTime endDateTime) {

		if (!endDateTime.isAfter(startDateTime)) {
			throw new InvalidEventDateException("Event end date and time must be after the start date and time.");
		}
	}

	// 8. Generate a unique event URL slug
	private String generateUniqueSlug(String title) {

		String baseSlug = title.trim().toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]+", "-").replaceAll("^-|-$", "");

		if (baseSlug.isBlank()) {
			baseSlug = "event";
		}

		String slug;

		do {
			String randomPart = UUID.randomUUID().toString().substring(0, 8);

			slug = baseSlug + "-" + randomPart;

		} while (eventRepository.existsBySlug(slug));

		return slug;
	}

	// 9. Convert Event entity into EventResponse DTO
	private EventResponse mapToResponse(Event event) {

		return new EventResponse(event.getId(), event.getTitle(), event.getSlug(), event.getDescription(),
				event.getVenue(), event.getStartDateTime(), event.getEndDateTime(), event.getCoverImageUrl(),
				event.getStatus(), event.getOrganization().getId(), event.getCreatedAt());
	}

	// 10. Get public event by slug
	@Override
	@Transactional(readOnly = true)
	public PublicEventResponse getPublicEventBySlug(String slug) {

		Event event = eventRepository.findBySlugAndStatus(slug, EventStatus.PUBLISHED)
				.orElseThrow(() -> new ResourceNotFoundException("Published event not found"));

		List<TicketCategoryResponse> categories = ticketCategoryRepository.findAllByEventId(event.getId()).stream()
				.map(category -> new TicketCategoryResponse(category.getId(), category.getName(),
						category.getDescription(), category.getTotalQuantity(), category.getRegisteredCount(),
						category.getRemainingQuantity(), category.getRegistrationStartDate(),
						category.getRegistrationEndDate(), event.getId(), category.getCreatedAt()))
				.toList();

		return new PublicEventResponse(event.getId(), event.getTitle(), event.getSlug(), event.getDescription(),
				event.getVenue(), event.getStartDateTime(), event.getEndDateTime(), event.getCoverImageUrl(),
				event.getOrganization().getOrganizationName(), categories);
	}
}
