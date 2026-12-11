
package com.eventplatform.controller.publicevent;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.eventplatform.dto.response.PublicEventResponse;
import com.eventplatform.service.EventService;

@RestController
@RequestMapping("/api/public/events")
public class PublicEventController {

	private final EventService eventService;

	public PublicEventController(EventService eventService) {
		this.eventService = eventService;
	}

	@GetMapping("/{slug}")
	public ResponseEntity<PublicEventResponse> getPublicEvent(@PathVariable String slug) {

		PublicEventResponse response = eventService.getPublicEventBySlug(slug);

		return ResponseEntity.ok(response);
	}
}
