
package com.eventplatform.controller.registration;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import com.eventplatform.dto.request.RegistrationCreateRequest;
import com.eventplatform.dto.response.RegistrationResponse;
import com.eventplatform.security.OrganizationPrincipal;
import com.eventplatform.service.RegistrationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class RegistrationController {

	private final RegistrationService registrationService;

	public RegistrationController(RegistrationService registrationService) {

		this.registrationService = registrationService;
	}

	// Public API: Participant registration
	@PostMapping("/public/events/{eventId}/registrations")
	public ResponseEntity<RegistrationResponse> registerParticipant(@PathVariable Long eventId,
			@Valid @RequestBody RegistrationCreateRequest request) {

		RegistrationResponse response = registrationService.registerParticipant(eventId, request);

		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	// Public API: Check registration using registration code
	@GetMapping("/public/registrations/{registrationCode}")
	public ResponseEntity<RegistrationResponse> getRegistrationByCode(@PathVariable String registrationCode) {

		RegistrationResponse response = registrationService.getRegistrationByCode(registrationCode);

		return ResponseEntity.ok(response);
	}

	// Protected API: Organization views event registrations
	@GetMapping("/events/{eventId}/registrations")
	public ResponseEntity<List<RegistrationResponse>> getEventRegistrations(@PathVariable Long eventId) {

		Long organizationId = getLoggedInOrganizationId();

		List<RegistrationResponse> response = registrationService.getEventRegistrations(eventId, organizationId);

		return ResponseEntity.ok(response);
	}

	// Protected API: Organization cancels a registration
	@PatchMapping("/registrations/{registrationCode}/cancel")
	public ResponseEntity<Void> cancelRegistration(@PathVariable String registrationCode) {

		Long organizationId = getLoggedInOrganizationId();

		registrationService.cancelRegistration(registrationCode, organizationId);

		return ResponseEntity.noContent().build();
	}

	// Get logged-in organization ID from JWT
	private Long getLoggedInOrganizationId() {

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		OrganizationPrincipal principal = (OrganizationPrincipal) authentication.getPrincipal();

		return principal.getOrganizationId();
	}
}
