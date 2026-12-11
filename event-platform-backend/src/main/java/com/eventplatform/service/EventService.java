
package com.eventplatform.service;

import java.util.List;

import com.eventplatform.dto.request.EventCreateRequest;
import com.eventplatform.dto.response.EventResponse;
import com.eventplatform.dto.response.PublicEventResponse;
import com.eventplatform.entity.EventStatus;

public interface EventService {

	// Create a new event
	EventResponse createEvent(EventCreateRequest request, Long organizationId);

	// Get all events of an organization
	List<EventResponse> getOrganizationEvents(Long organizationId);

	// Get one event by ID
	EventResponse getEventById(Long eventId, Long organizationId);

	// Update event details
	EventResponse updateEvent(Long eventId, EventCreateRequest request, Long organizationId);

	// Delete an event
	void deleteEvent(Long eventId, Long organizationId);

	// Update event status
	EventResponse updateEventStatus(Long eventId, Long organizationId, EventStatus status);

	PublicEventResponse getPublicEventBySlug(String slug);

}
