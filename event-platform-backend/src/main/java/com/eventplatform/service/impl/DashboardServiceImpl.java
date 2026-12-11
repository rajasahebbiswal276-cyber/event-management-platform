
package com.eventplatform.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.eventplatform.dto.response.DashboardResponse;
import com.eventplatform.dto.response.EventResponse;
import com.eventplatform.dto.response.RegistrationResponse;
import com.eventplatform.entity.Event;
import com.eventplatform.entity.EventStatus;
import com.eventplatform.entity.Registration;
import com.eventplatform.repository.EventRepository;
import com.eventplatform.repository.RegistrationRepository;
import com.eventplatform.service.DashboardService;

@Service
@Transactional(readOnly = true)
public class DashboardServiceImpl implements DashboardService {

	private final EventRepository eventRepository;
	private final RegistrationRepository registrationRepository;

	public DashboardServiceImpl(EventRepository eventRepository, RegistrationRepository registrationRepository) {

		this.eventRepository = eventRepository;
		this.registrationRepository = registrationRepository;
	}

	@Override
	public DashboardResponse getOrganizationDashboard(Long organizationId) {

		LocalDateTime currentDateTime = LocalDateTime.now();

		DashboardResponse response = new DashboardResponse();

		// Event statistics
		response.setTotalEvents(eventRepository.countByOrganization_Id(organizationId));

		response.setPublishedEvents(
				eventRepository.countByOrganization_IdAndStatus(organizationId, EventStatus.PUBLISHED));

		response.setDraftEvents(eventRepository.countByOrganization_IdAndStatus(organizationId, EventStatus.DRAFT));

		// Total registrations
		response.setTotalRegistrations(registrationRepository.countByEvent_Organization_Id(organizationId));

		// Upcoming events
		List<EventResponse> upcomingEvents = eventRepository
				.findAllByOrganization_IdAndStartDateTimeAfterOrderByStartDateTimeAsc(organizationId, currentDateTime)
				.stream().map(this::mapEventToResponse).toList();

		response.setUpcomingEvents(upcomingEvents);

		// Past events
		List<EventResponse> pastEvents = eventRepository
				.findAllByOrganization_IdAndStartDateTimeBeforeOrderByStartDateTimeDesc(organizationId, currentDateTime)
				.stream().map(this::mapEventToResponse).toList();

		response.setPastEvents(pastEvents);

		// Latest 10 registrations
		List<RegistrationResponse> recentRegistrations = registrationRepository
				.findTop10ByEvent_Organization_IdOrderByRegisteredAtDesc(organizationId).stream()
				.map(this::mapRegistrationToResponse).toList();

		response.setRecentRegistrations(recentRegistrations);

		return response;
	}

	private EventResponse mapEventToResponse(Event event) {

		EventResponse response = new EventResponse();

		response.setId(event.getId());
		response.setTitle(event.getTitle());
		response.setSlug(event.getSlug());
		response.setDescription(event.getDescription());
		response.setVenue(event.getVenue());
		response.setStartDateTime(event.getStartDateTime());
		response.setEndDateTime(event.getEndDateTime());
		response.setCoverImageUrl(event.getCoverImageUrl());
		response.setStatus(event.getStatus());
		response.setOrganizationId(event.getOrganization().getId());
		response.setCreatedAt(event.getCreatedAt());

		return response;
	}

	private RegistrationResponse mapRegistrationToResponse(Registration registration) {

		RegistrationResponse response = new RegistrationResponse();

		response.setId(registration.getId());
		response.setRegistrationCode(registration.getRegistrationCode());
		response.setParticipantName(registration.getParticipantName());
		response.setParticipantEmail(registration.getParticipantEmail());
		response.setParticipantPhone(registration.getParticipantPhone());
		response.setStatus(registration.getStatus());
		response.setEventId(registration.getEvent().getId());
		response.setEventTitle(registration.getEvent().getTitle());
		response.setTicketCategoryId(registration.getTicketCategory().getId());
		response.setTicketCategoryName(registration.getTicketCategory().getName());
		response.setRegisteredAt(registration.getRegisteredAt());

		return response;
	}
}
