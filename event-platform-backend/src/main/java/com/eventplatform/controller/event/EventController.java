
package com.eventplatform.controller.event;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import com.eventplatform.dto.request.EventCreateRequest;
import com.eventplatform.dto.request.EventStatusUpdateRequest;
import com.eventplatform.dto.response.EventResponse;
import com.eventplatform.security.OrganizationPrincipal;
import com.eventplatform.service.EventService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/events")
public class EventController {

	private final EventService eventService;

	public EventController(EventService eventService) {
		this.eventService = eventService;
	}

	// Create a new event
	@PostMapping
	public ResponseEntity<EventResponse> createEvent(@Valid @RequestBody EventCreateRequest request) {

		Long organizationId = getLoggedInOrganizationId();

		EventResponse response = eventService.createEvent(request, organizationId);

		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	// Get all events of logged-in organization
	@GetMapping
	public ResponseEntity<List<EventResponse>> getOrganizationEvents() {

		Long organizationId = getLoggedInOrganizationId();

		List<EventResponse> events = eventService.getOrganizationEvents(organizationId);

		return ResponseEntity.ok(events);
	}

	// Get event by ID
	@GetMapping("/{eventId}")
	public ResponseEntity<EventResponse> getEventById(@PathVariable Long eventId) {

		Long organizationId = getLoggedInOrganizationId();

		EventResponse response = eventService.getEventById(eventId, organizationId);

		return ResponseEntity.ok(response);
	}

	// Update event details
	@PutMapping("/{eventId}")
	public ResponseEntity<EventResponse> updateEvent(@PathVariable Long eventId,
			@Valid @RequestBody EventCreateRequest request) {

		Long organizationId = getLoggedInOrganizationId();

		EventResponse response = eventService.updateEvent(eventId, request, organizationId);

		return ResponseEntity.ok(response);
	}

	// Delete event
	@DeleteMapping("/{eventId}")
	public ResponseEntity<Void> deleteEvent(@PathVariable Long eventId) {

		Long organizationId = getLoggedInOrganizationId();

		eventService.deleteEvent(eventId, organizationId);

		return ResponseEntity.noContent().build();
	}

	// Publish, unpublish, close or return event to draft
	@PatchMapping("/{eventId}/status")
	public ResponseEntity<EventResponse> updateEventStatus(@PathVariable Long eventId,
			@Valid @RequestBody EventStatusUpdateRequest request) {

		Long organizationId = getLoggedInOrganizationId();

		EventResponse response = eventService.updateEventStatus(eventId, organizationId, request.getStatus());

		return ResponseEntity.ok(response);
	}

	// Get organization ID from authenticated JWT
	private Long getLoggedInOrganizationId() {

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		OrganizationPrincipal principal = (OrganizationPrincipal) authentication.getPrincipal();

		return principal.getOrganizationId();
	}
}
