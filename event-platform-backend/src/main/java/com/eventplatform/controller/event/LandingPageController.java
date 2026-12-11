
package com.eventplatform.controller.event;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.eventplatform.dto.request.LandingPageSectionRequest;
import com.eventplatform.dto.request.LandingPageUpdateRequest;
import com.eventplatform.dto.response.LandingPageResponse;
import com.eventplatform.dto.response.LandingPageSectionResponse;
import com.eventplatform.security.OrganizationPrincipal;
import com.eventplatform.service.LandingPageService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/events/{eventId}/landing-page")
public class LandingPageController {

	private final LandingPageService landingPageService;

	public LandingPageController(LandingPageService landingPageService) {
		this.landingPageService = landingPageService;
	}

	// Get landing page
	@GetMapping
	public ResponseEntity<LandingPageResponse> getLandingPage(@PathVariable Long eventId) {

		Long organizationId = getOrganizationId();

		return ResponseEntity.ok(landingPageService.getLandingPage(eventId, organizationId));
	}

	// Update landing page design
	@PutMapping
	public ResponseEntity<LandingPageResponse> updateLandingPage(@PathVariable Long eventId,
			@Valid @RequestBody LandingPageUpdateRequest request) {

		Long organizationId = getOrganizationId();

		return ResponseEntity.ok(landingPageService.updateLandingPage(eventId, organizationId, request));
	}

	// Add a section
	@PostMapping("/sections")
	public ResponseEntity<LandingPageSectionResponse> addSection(@PathVariable Long eventId,
			@Valid @RequestBody LandingPageSectionRequest request) {

		Long organizationId = getOrganizationId();

		return ResponseEntity.ok(landingPageService.addSection(eventId, organizationId, request));
	}

	// Update a section
	@PutMapping("/sections/{sectionId}")
	public ResponseEntity<LandingPageSectionResponse> updateSection(@PathVariable Long eventId,
			@PathVariable Long sectionId, @Valid @RequestBody LandingPageSectionRequest request) {

		Long organizationId = getOrganizationId();

		return ResponseEntity.ok(landingPageService.updateSection(eventId, sectionId, organizationId, request));
	}

	// Delete a section
	@DeleteMapping("/sections/{sectionId}")
	public ResponseEntity<Void> deleteSection(@PathVariable Long eventId, @PathVariable Long sectionId) {

		Long organizationId = getOrganizationId();

		landingPageService.deleteSection(eventId, sectionId, organizationId);

		return ResponseEntity.noContent().build();
	}

	// Reorder sections
	@PutMapping("/sections/reorder")
	public ResponseEntity<LandingPageResponse> reorderSections(@PathVariable Long eventId,
			@RequestBody List<Long> sectionIds) {

		Long organizationId = getOrganizationId();

		return ResponseEntity.ok(landingPageService.reorderSections(eventId, organizationId, sectionIds));
	}

	// Get logged-in organization's ID
	private Long getOrganizationId() {

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		OrganizationPrincipal principal = (OrganizationPrincipal) authentication.getPrincipal();

		return principal.getOrganizationId();
	}
}
