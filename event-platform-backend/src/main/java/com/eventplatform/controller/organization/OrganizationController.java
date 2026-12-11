
package com.eventplatform.controller.organization;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.eventplatform.dto.response.OrganizationResponse;
import com.eventplatform.security.OrganizationPrincipal;
import com.eventplatform.service.OrganizationService;

@RestController
@RequestMapping("/api/organizations")
public class OrganizationController {

	private final OrganizationService organizationService;

	public OrganizationController(OrganizationService organizationService) {
		this.organizationService = organizationService;
	}

	@GetMapping("/me")
	public ResponseEntity<OrganizationResponse> getCurrentOrganization() {

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		OrganizationPrincipal principal = (OrganizationPrincipal) authentication.getPrincipal();

		OrganizationResponse response = organizationService.getOrganizationById(principal.getOrganizationId());

		return ResponseEntity.ok(response);
	}
}
