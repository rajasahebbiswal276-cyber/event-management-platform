
package com.eventplatform.controller.event;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.eventplatform.dto.response.EventStatisticsResponse;
import com.eventplatform.security.OrganizationPrincipal;
import com.eventplatform.service.EventStatisticsService;

@RestController
@RequestMapping("/api/events/{eventId}/statistics")

public class EventStatisticsController {

	private final EventStatisticsService eventStatisticsService;

	public EventStatisticsController(EventStatisticsService eventStatisticsService) {
		super();
		this.eventStatisticsService = eventStatisticsService;
	}

	@GetMapping
	public ResponseEntity<EventStatisticsResponse> getEventStatistics(@PathVariable Long eventId) {

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		OrganizationPrincipal principal = (OrganizationPrincipal) authentication.getPrincipal();

		Long organizationId = principal.getOrganizationId();

		return ResponseEntity.ok(eventStatisticsService.getEventStatistics(eventId, organizationId));
	}
}
