
package com.eventplatform.service;

import com.eventplatform.dto.response.ParticipantSearchResponse;
import com.eventplatform.entity.RegistrationStatus;

public interface ParticipantService {

	ParticipantSearchResponse searchParticipants(Long eventId, Long organizationId, String search,
			RegistrationStatus status, Long ticketCategoryId);

	String exportParticipantsCsv(Long eventId, Long organizationId, String search, RegistrationStatus status,
			Long ticketCategoryId);
}
