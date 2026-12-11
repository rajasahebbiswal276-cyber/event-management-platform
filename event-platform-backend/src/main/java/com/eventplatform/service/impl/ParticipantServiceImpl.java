
package com.eventplatform.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.eventplatform.dto.response.ParticipantSearchResponse;
import com.eventplatform.dto.response.RegistrationResponse;
import com.eventplatform.entity.Event;
import com.eventplatform.entity.Registration;
import com.eventplatform.entity.RegistrationStatus;
import com.eventplatform.exception.ResourceNotFoundException;
import com.eventplatform.repository.EventRepository;
import com.eventplatform.repository.RegistrationRepository;
import com.eventplatform.service.ParticipantService;

@Service
@Transactional(readOnly = true)
public class ParticipantServiceImpl implements ParticipantService {

	private final EventRepository eventRepository;
	private final RegistrationRepository registrationRepository;

	public ParticipantServiceImpl(EventRepository eventRepository, RegistrationRepository registrationRepository) {

		this.eventRepository = eventRepository;
		this.registrationRepository = registrationRepository;
	}

	@Override
	public ParticipantSearchResponse searchParticipants(Long eventId, Long organizationId, String search,
			RegistrationStatus status, Long ticketCategoryId) {

		// Verify event ownership.
		Event event = eventRepository.findByIdAndOrganizationId(eventId, organizationId)
				.orElseThrow(() -> new ResourceNotFoundException("Event not found or you do not have access"));

		// Convert empty search text into null.
		if (search != null && search.isBlank()) {
			search = null;
		}

		if (search != null) {
			search = search.trim();
		}

		// Search and filter participants.
		List<Registration> registrations = registrationRepository.searchEventRegistrations(eventId, search, status,
				ticketCategoryId);

		// Convert entities into response DTOs.
		List<RegistrationResponse> participants = registrations.stream().map(this::mapToResponse).toList();

		// Prepare response.
		ParticipantSearchResponse response = new ParticipantSearchResponse();

		response.setEventId(event.getId());
		response.setEventTitle(event.getTitle());
		response.setTotalParticipants(participants.size());
		response.setParticipants(participants);

		return response;
	}

	@Override
	public String exportParticipantsCsv(Long eventId, Long organizationId, String search, RegistrationStatus status,
			Long ticketCategoryId) {

		ParticipantSearchResponse result = searchParticipants(eventId, organizationId, search, status,
				ticketCategoryId);

		StringBuilder csv = new StringBuilder();

		csv.append("Registration Code,Participant Name,Email,Phone," + "Status,Ticket Category,Registered At\n");

		for (RegistrationResponse participant : result.getParticipants()) {

			csv.append(escapeCsv(participant.getRegistrationCode())).append(",");
			csv.append(escapeCsv(participant.getParticipantName())).append(",");
			csv.append(escapeCsv(participant.getParticipantEmail())).append(",");
			csv.append(escapeCsv(participant.getParticipantPhone())).append(",");
			csv.append(escapeCsv(participant.getStatus())).append(",");
			csv.append(escapeCsv(participant.getTicketCategoryName())).append(",");
			csv.append(escapeCsv(participant.getRegisteredAt())).append("\n");
		}

		return csv.toString();
	}

	// Escape CSV values and prevent spreadsheet formula execution.
	private String escapeCsv(Object value) {

		if (value == null) {
			return "\"\"";
		}

		String text = value.toString();

		if (!text.isEmpty()
				&& (text.startsWith("=") || text.startsWith("+") || text.startsWith("-") || text.startsWith("@"))) {

			text = "'" + text;
		}

		text = text.replace("\"", "\"\"");

		return "\"" + text + "\"";
	}

	private RegistrationResponse mapToResponse(Registration registration) {

		RegistrationResponse response = new RegistrationResponse();

		response.setId(registration.getId());
		response.setRegistrationCode(registration.getRegistrationCode());
		response.setParticipantName(registration.getParticipantName());
		response.setParticipantEmail(registration.getParticipantEmail());
		response.setParticipantPhone(registration.getParticipantPhone());
		response.setStatus(registration.getStatus());

		response.setEventId(registration.getEvent().getId());
		response.setEventTitle(registration.getEvent().getTitle());

		response.setTicketCategoryId(registration.getTicketCategory().getId());

		response.setTicketCategoryName(registration.getTicketCategory().getName());

		response.setRegisteredAt(registration.getRegisteredAt());

		return response;
	}
}
