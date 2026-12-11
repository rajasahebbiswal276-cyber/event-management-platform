
package com.eventplatform.service;

import java.util.List;

import com.eventplatform.dto.request.RegistrationCreateRequest;
import com.eventplatform.dto.response.RegistrationResponse;

public interface RegistrationService {

	RegistrationResponse registerParticipant(Long eventId, RegistrationCreateRequest request);

	RegistrationResponse getRegistrationByCode(String registrationCode);

	List<RegistrationResponse> getEventRegistrations(Long eventId, Long organizationId);

	void cancelRegistration(String registrationCode, Long organizationId);
}
