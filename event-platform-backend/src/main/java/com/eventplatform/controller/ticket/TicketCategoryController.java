
package com.eventplatform.controller.ticket;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import com.eventplatform.dto.request.TicketCategoryCreateRequest;
import com.eventplatform.dto.response.TicketCategoryResponse;
import com.eventplatform.security.OrganizationPrincipal;
import com.eventplatform.service.TicketCategoryService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/events/{eventId}/ticket-categories")
public class TicketCategoryController {

	private final TicketCategoryService ticketCategoryService;

	public TicketCategoryController(TicketCategoryService ticketCategoryService) {

		this.ticketCategoryService = ticketCategoryService;
	}

	// 1. Create ticket category
	@PostMapping
	public ResponseEntity<TicketCategoryResponse> createTicketCategory(@PathVariable Long eventId,
			@Valid @RequestBody TicketCategoryCreateRequest request) {

		Long organizationId = getLoggedInOrganizationId();

		TicketCategoryResponse response = ticketCategoryService.createTicketCategory(eventId, organizationId, request);

		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	// 2. Get all ticket categories
	@GetMapping
	public ResponseEntity<List<TicketCategoryResponse>> getTicketCategories(@PathVariable Long eventId) {

		Long organizationId = getLoggedInOrganizationId();

		List<TicketCategoryResponse> categories = ticketCategoryService.getTicketCategories(eventId, organizationId);

		return ResponseEntity.ok(categories);
	}

	// 3. Get ticket category by ID
	@GetMapping("/{ticketCategoryId}")
	public ResponseEntity<TicketCategoryResponse> getTicketCategoryById(@PathVariable Long eventId,
			@PathVariable Long ticketCategoryId) {

		Long organizationId = getLoggedInOrganizationId();

		TicketCategoryResponse response = ticketCategoryService.getTicketCategoryById(eventId, ticketCategoryId,
				organizationId);

		return ResponseEntity.ok(response);
	}

	// 4. Update ticket category
	@PutMapping("/{ticketCategoryId}")
	public ResponseEntity<TicketCategoryResponse> updateTicketCategory(@PathVariable Long eventId,
			@PathVariable Long ticketCategoryId, @Valid @RequestBody TicketCategoryCreateRequest request) {

		Long organizationId = getLoggedInOrganizationId();

		TicketCategoryResponse response = ticketCategoryService.updateTicketCategory(eventId, ticketCategoryId,
				organizationId, request);

		return ResponseEntity.ok(response);
	}

	// 5. Delete ticket category
	@DeleteMapping("/{ticketCategoryId}")
	public ResponseEntity<Void> deleteTicketCategory(@PathVariable Long eventId, @PathVariable Long ticketCategoryId) {

		Long organizationId = getLoggedInOrganizationId();

		ticketCategoryService.deleteTicketCategory(eventId, ticketCategoryId, organizationId);

		return ResponseEntity.noContent().build();
	}

	// Get logged-in organization ID from JWT authentication
	private Long getLoggedInOrganizationId() {

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		OrganizationPrincipal principal = (OrganizationPrincipal) authentication.getPrincipal();

		return principal.getOrganizationId();
	}
}
