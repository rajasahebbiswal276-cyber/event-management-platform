package com.eventplatform.controller.auth;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.eventplatform.dto.request.LoginRequest;
import com.eventplatform.dto.request.OrganizationRegisterRequest;
import com.eventplatform.dto.response.LoginResponse;
import com.eventplatform.dto.response.OrganizationResponse;
import com.eventplatform.service.OrganizationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
	private final OrganizationService organizationService;

	public AuthController(OrganizationService organizationService) {
		this.organizationService = organizationService;
	}

	@PostMapping("/register")
	public ResponseEntity<OrganizationResponse> registerOrganization(
			@Valid @RequestBody OrganizationRegisterRequest request) {

		OrganizationResponse response = organizationService.registerOrganization(request);

		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@PostMapping("/login")
	public ResponseEntity<LoginResponse> loginOrganization(@Valid @RequestBody LoginRequest request) {

		LoginResponse response = organizationService.loginOrganization(request);

		return ResponseEntity.ok(response);
	}
}
