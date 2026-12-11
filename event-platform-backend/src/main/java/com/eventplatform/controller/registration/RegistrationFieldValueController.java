package com.eventplatform.controller.registration;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.eventplatform.dto.response.RegistrationFieldValueResponse;
import com.eventplatform.security.OrganizationPrincipal;
import com.eventplatform.service.RegistrationFieldValueService;

@RestController
@RequestMapping("/api/events/{eventId}/registrations/{registrationId}/custom-fields")
public class RegistrationFieldValueController {

	private final RegistrationFieldValueService registrationFieldValueService;

	public RegistrationFieldValueController(RegistrationFieldValueService registrationFieldValueService) {
		this.registrationFieldValueService = registrationFieldValueService;
	}

	@GetMapping
	public ResponseEntity<List<RegistrationFieldValueResponse>> getRegistrationFieldValues(@PathVariable Long eventId,
			@PathVariable Long registrationId) {

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		OrganizationPrincipal principal = (OrganizationPrincipal) authentication.getPrincipal();

		List<RegistrationFieldValueResponse> responses = registrationFieldValueService
				.getRegistrationFieldValues(registrationId, eventId, principal.getOrganizationId());

		return ResponseEntity.ok(responses);
	}
}
