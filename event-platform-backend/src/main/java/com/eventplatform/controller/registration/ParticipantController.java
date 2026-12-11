
package com.eventplatform.controller.registration;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.eventplatform.dto.response.ParticipantSearchResponse;
import com.eventplatform.entity.RegistrationStatus;
import com.eventplatform.security.OrganizationPrincipal;
import com.eventplatform.service.ParticipantService;
import java.nio.charset.StandardCharsets;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

@RestController
@RequestMapping("/api/events/{eventId}/participants")
public class ParticipantController {

	private final ParticipantService participantService;

	public ParticipantController(ParticipantService participantService) {
		this.participantService = participantService;
	}

	@GetMapping
	public ResponseEntity<ParticipantSearchResponse> searchParticipants(

			@PathVariable Long eventId,

			@RequestParam(required = false) String search,

			@RequestParam(required = false) RegistrationStatus status,

			@RequestParam(required = false) Long ticketCategoryId) {

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		OrganizationPrincipal principal = (OrganizationPrincipal) authentication.getPrincipal();

		Long organizationId = principal.getOrganizationId();

		ParticipantSearchResponse response = participantService.searchParticipants(eventId, organizationId, search,
				status, ticketCategoryId);

		return ResponseEntity.ok(response);
	}

	@GetMapping("/export")
	public ResponseEntity<byte[]> exportParticipantsCsv(@PathVariable Long eventId,
			@RequestParam(required = false) String search, @RequestParam(required = false) RegistrationStatus status,
			@RequestParam(required = false) Long ticketCategoryId) {

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		OrganizationPrincipal principal = (OrganizationPrincipal) authentication.getPrincipal();

		Long organizationId = principal.getOrganizationId();

		String csv = participantService.exportParticipantsCsv(eventId, organizationId, search, status,
				ticketCategoryId);

		// UTF-8 BOM helps Excel recognize UTF-8 CSV files.
		byte[] bom = new byte[] { (byte) 0xEF, (byte) 0xBB, (byte) 0xBF };

		byte[] csvBytes = csv.getBytes(StandardCharsets.UTF_8);

		byte[] fileBytes = new byte[bom.length + csvBytes.length];

		System.arraycopy(bom, 0, fileBytes, 0, bom.length);
		System.arraycopy(csvBytes, 0, fileBytes, bom.length, csvBytes.length);

		HttpHeaders headers = new HttpHeaders();

		headers.setContentType(MediaType.parseMediaType("text/csv; charset=UTF-8"));

		headers.setContentDispositionFormData("attachment", "event-" + eventId + "-participants.csv");

		headers.setContentLength(fileBytes.length);

		return ResponseEntity.ok().headers(headers).body(fileBytes);
	}

}
