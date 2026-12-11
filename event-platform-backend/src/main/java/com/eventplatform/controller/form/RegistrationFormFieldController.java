package com.eventplatform.controller.form;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import com.eventplatform.dto.request.FormFieldCreateRequest;
import com.eventplatform.dto.response.FormFieldResponse;
import com.eventplatform.security.OrganizationPrincipal;
import com.eventplatform.service.RegistrationFormFieldService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class RegistrationFormFieldController {

	private final RegistrationFormFieldService formFieldService;

	public RegistrationFormFieldController(RegistrationFormFieldService formFieldService) {
		this.formFieldService = formFieldService;
	}

	// ORGANIZATION: Create a form field
	@PostMapping("/events/{eventId}/registration-form/fields")
	public ResponseEntity<FormFieldResponse> createFormField(@PathVariable Long eventId,
			@Valid @RequestBody FormFieldCreateRequest request) {

		Long organizationId = getLoggedInOrganizationId();

		FormFieldResponse response = formFieldService.createFormField(eventId, organizationId, request);

		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	// ORGANIZATION: Get all form fields
	@GetMapping("/events/{eventId}/registration-form/fields")
	public ResponseEntity<List<FormFieldResponse>> getFormFields(@PathVariable Long eventId) {

		Long organizationId = getLoggedInOrganizationId();

		List<FormFieldResponse> response = formFieldService.getFormFields(eventId, organizationId);

		return ResponseEntity.ok(response);
	}

	// ORGANIZATION: Update a form field
	@PutMapping("/events/{eventId}/registration-form/fields/{fieldId}")
	public ResponseEntity<FormFieldResponse> updateFormField(@PathVariable Long eventId, @PathVariable Long fieldId,
			@Valid @RequestBody FormFieldCreateRequest request) {

		Long organizationId = getLoggedInOrganizationId();

		FormFieldResponse response = formFieldService.updateFormField(eventId, fieldId, organizationId, request);

		return ResponseEntity.ok(response);
	}

	// ORGANIZATION: Delete a form field
	@DeleteMapping("/events/{eventId}/registration-form/fields/{fieldId}")
	public ResponseEntity<Void> deleteFormField(@PathVariable Long eventId, @PathVariable Long fieldId) {

		Long organizationId = getLoggedInOrganizationId();

		formFieldService.deleteFormField(eventId, fieldId, organizationId);

		return ResponseEntity.noContent().build();
	}

	// PUBLIC: Get registration form fields
	@GetMapping("/public/events/{eventId}/registration-form")
	public ResponseEntity<List<FormFieldResponse>> getPublicFormFields(@PathVariable Long eventId) {

		List<FormFieldResponse> response = formFieldService.getPublicFormFields(eventId);

		return ResponseEntity.ok(response);
	}

	private Long getLoggedInOrganizationId() {

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		OrganizationPrincipal principal = (OrganizationPrincipal) authentication.getPrincipal();

		return principal.getOrganizationId();
	}
}
