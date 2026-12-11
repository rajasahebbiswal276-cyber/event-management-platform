
package com.eventplatform.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.eventplatform.dto.request.TicketCategoryCreateRequest;
import com.eventplatform.dto.response.TicketCategoryResponse;
import com.eventplatform.entity.Event;
import com.eventplatform.entity.TicketCategory;
import com.eventplatform.exception.InvalidEventDateException;
import com.eventplatform.exception.ResourceNotFoundException;
import com.eventplatform.repository.EventRepository;
import com.eventplatform.repository.TicketCategoryRepository;
import com.eventplatform.service.TicketCategoryService;

@Service
@Transactional
public class TicketCategoryServiceImpl implements TicketCategoryService {

	private final TicketCategoryRepository ticketCategoryRepository;
	private final EventRepository eventRepository;

	public TicketCategoryServiceImpl(TicketCategoryRepository ticketCategoryRepository,
			EventRepository eventRepository) {

		this.ticketCategoryRepository = ticketCategoryRepository;
		this.eventRepository = eventRepository;
	}

	// 1. Create ticket category
	@Override
	public TicketCategoryResponse createTicketCategory(Long eventId, Long organizationId,
			TicketCategoryCreateRequest request) {

		Event event = getOrganizationEvent(eventId, organizationId);

		validateRegistrationDates(request.getRegistrationStartDate(), request.getRegistrationEndDate());

		if (ticketCategoryRepository.existsByNameIgnoreCaseAndEventId(request.getName().trim(), eventId)) {
			throw new IllegalArgumentException("A ticket category with this name already exists for this event.");
		}

		TicketCategory category = new TicketCategory();

		category.setName(request.getName().trim());
		category.setDescription(request.getDescription());
		category.setTotalQuantity(request.getTotalQuantity());
		category.setRegisteredCount(0);
		category.setRegistrationStartDate(request.getRegistrationStartDate());
		category.setRegistrationEndDate(request.getRegistrationEndDate());
		category.setEvent(event);

		TicketCategory savedCategory = ticketCategoryRepository.save(category);

		return mapToResponse(savedCategory);
	}

	// 2. Get all ticket categories of an event
	@Override
	@Transactional(readOnly = true)
	public List<TicketCategoryResponse> getTicketCategories(Long eventId, Long organizationId) {

		getOrganizationEvent(eventId, organizationId);

		return ticketCategoryRepository.findAllByEventId(eventId).stream().map(this::mapToResponse).toList();
	}

	// 3. Get one ticket category
	@Override
	@Transactional(readOnly = true)
	public TicketCategoryResponse getTicketCategoryById(Long eventId, Long ticketCategoryId, Long organizationId) {

		getOrganizationEvent(eventId, organizationId);

		TicketCategory category = ticketCategoryRepository.findByIdAndEventId(ticketCategoryId, eventId)
				.orElseThrow(() -> new ResourceNotFoundException("Ticket category not found."));

		return mapToResponse(category);
	}

	// 4. Update ticket category
	@Override
	public TicketCategoryResponse updateTicketCategory(Long eventId, Long ticketCategoryId, Long organizationId,
			TicketCategoryCreateRequest request) {

		getOrganizationEvent(eventId, organizationId);

		TicketCategory category = ticketCategoryRepository.findByIdAndEventId(ticketCategoryId, eventId)
				.orElseThrow(() -> new ResourceNotFoundException("Ticket category not found."));

		validateRegistrationDates(request.getRegistrationStartDate(), request.getRegistrationEndDate());

		boolean duplicateName = ticketCategoryRepository.existsByNameIgnoreCaseAndEventId(request.getName().trim(),
				eventId);

		if (duplicateName && !category.getName().equalsIgnoreCase(request.getName().trim())) {
			throw new IllegalArgumentException("A ticket category with this name already exists for this event.");
		}

		if (request.getTotalQuantity() < category.getRegisteredCount()) {
			throw new IllegalArgumentException("Total quantity cannot be less than the number of registered tickets.");
		}

		category.setName(request.getName().trim());
		category.setDescription(request.getDescription());
		category.setTotalQuantity(request.getTotalQuantity());
		category.setRegistrationStartDate(request.getRegistrationStartDate());
		category.setRegistrationEndDate(request.getRegistrationEndDate());

		TicketCategory updatedCategory = ticketCategoryRepository.save(category);

		return mapToResponse(updatedCategory);
	}

	// 5. Delete ticket category
	@Override
	public void deleteTicketCategory(Long eventId, Long ticketCategoryId, Long organizationId) {

		getOrganizationEvent(eventId, organizationId);

		TicketCategory category = ticketCategoryRepository.findByIdAndEventId(ticketCategoryId, eventId)
				.orElseThrow(() -> new ResourceNotFoundException("Ticket category not found."));

		if (category.getRegisteredCount() > 0) {
			throw new IllegalArgumentException("Cannot delete a ticket category that already has registrations.");
		}

		ticketCategoryRepository.delete(category);
	}

	// Verify event ownership
	private Event getOrganizationEvent(Long eventId, Long organizationId) {

		return eventRepository.findByIdAndOrganizationId(eventId, organizationId)
				.orElseThrow(() -> new ResourceNotFoundException("Event not found."));
	}

	// Validate registration dates
	private void validateRegistrationDates(LocalDateTime startDate, LocalDateTime endDate) {

		if (startDate == null || endDate == null) {
			throw new InvalidEventDateException("Registration start and end dates are required.");
		}

		if (!endDate.isAfter(startDate)) {
			throw new InvalidEventDateException("Registration end date must be after registration start date.");
		}

		if (!startDate.isAfter(LocalDateTime.now())) {
			throw new InvalidEventDateException("Registration start date must be in the future.");
		}

		if (!endDate.isAfter(LocalDateTime.now())) {
			throw new InvalidEventDateException("Registration end date must be in the future.");
		}
	}

	// Convert entity into response DTO
	private TicketCategoryResponse mapToResponse(TicketCategory category) {

		return new TicketCategoryResponse(category.getId(), category.getName(), category.getDescription(),
				category.getTotalQuantity(), category.getRegisteredCount(), category.getRemainingQuantity(),
				category.getRegistrationStartDate(), category.getRegistrationEndDate(), category.getEvent().getId(),
				category.getCreatedAt());
	}
}
