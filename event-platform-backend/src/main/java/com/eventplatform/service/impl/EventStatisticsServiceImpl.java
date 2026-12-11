
package com.eventplatform.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.eventplatform.dto.response.EventStatisticsResponse;
import com.eventplatform.dto.response.TicketCategoryStatisticsResponse;
import com.eventplatform.entity.Event;
import com.eventplatform.entity.RegistrationStatus;
import com.eventplatform.entity.TicketCategory;
import com.eventplatform.exception.ResourceNotFoundException;
import com.eventplatform.repository.EventRepository;
import com.eventplatform.repository.RegistrationRepository;
import com.eventplatform.repository.TicketCategoryRepository;
import com.eventplatform.service.EventStatisticsService;

@Service

@Transactional(readOnly = true)
public class EventStatisticsServiceImpl implements EventStatisticsService {

	private final EventRepository eventRepository;
	private final RegistrationRepository registrationRepository;
	private final TicketCategoryRepository ticketCategoryRepository;

	public EventStatisticsServiceImpl(EventRepository eventRepository, RegistrationRepository registrationRepository,
			TicketCategoryRepository ticketCategoryRepository) {
		super();
		this.eventRepository = eventRepository;
		this.registrationRepository = registrationRepository;
		this.ticketCategoryRepository = ticketCategoryRepository;
	}

	@Override
	public EventStatisticsResponse getEventStatistics(Long eventId, Long organizationId) {

		// 1. Verify event ownership.
		Event event = eventRepository.findByIdAndOrganizationId(eventId, organizationId)
				.orElseThrow(() -> new ResourceNotFoundException("Event not found"));

		// 2. Count registrations.
		long totalRegistrations = registrationRepository.countByEventId(eventId);

		long confirmedRegistrations = registrationRepository.countByEventIdAndStatus(eventId,
				RegistrationStatus.CONFIRMED);

		long cancelledRegistrations = registrationRepository.countByEventIdAndStatus(eventId,
				RegistrationStatus.CANCELLED);

		// 3. Get ticket categories.
		List<TicketCategory> categories = ticketCategoryRepository.findAllByEventId(eventId);

		long totalCapacity = 0;
		long registeredSeats = 0;

		List<TicketCategoryStatisticsResponse> categoryResponses = categories.stream().map(category -> {

			TicketCategoryStatisticsResponse response = new TicketCategoryStatisticsResponse();

			int capacity = category.getTotalQuantity();
			int registered = category.getRegisteredCount();
			int remaining = category.getRemainingQuantity();

			response.setTicketCategoryId(category.getId());
			response.setTicketCategoryName(category.getName());
			response.setTotalQuantity(capacity);
			response.setRegisteredCount(registered);
			response.setRemainingQuantity(remaining);

			double percentage = capacity > 0 ? (registered * 100.0) / capacity : 0.0;

			response.setRegistrationPercentage(Math.round(percentage * 100.0) / 100.0);

			return response;

		}).toList();

		// 4. Calculate total ticket capacity and registered seats.
		for (TicketCategory category : categories) {
			totalCapacity += category.getTotalQuantity();
			registeredSeats += category.getRegisteredCount();
		}

		// 5. Calculate overall remaining seats.
		long remainingSeats = totalCapacity - registeredSeats;

		double overallPercentage = totalCapacity > 0 ? (registeredSeats * 100.0) / totalCapacity : 0.0;

		// 6. Prepare response.
		EventStatisticsResponse response = new EventStatisticsResponse();

		response.setEventId(event.getId());
		response.setEventTitle(event.getTitle());

		response.setTotalRegistrations(totalRegistrations);
		response.setConfirmedRegistrations(confirmedRegistrations);
		response.setCancelledRegistrations(cancelledRegistrations);

		response.setTotalTicketCapacity(totalCapacity);
		response.setRegisteredSeats(registeredSeats);
		response.setRemainingSeats(remainingSeats);

		response.setRegistrationPercentage(Math.round(overallPercentage * 100.0) / 100.0);

		response.setTicketCategories(categoryResponses);

		return response;
	}
}
