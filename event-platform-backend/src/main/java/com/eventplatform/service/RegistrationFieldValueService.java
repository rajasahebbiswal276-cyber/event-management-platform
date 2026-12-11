
package com.eventplatform.service;

import java.util.List;

import com.eventplatform.dto.request.RegistrationFieldValueRequest;
import com.eventplatform.dto.response.RegistrationFieldValueResponse;

public interface RegistrationFieldValueService {

	void saveRegistrationFieldValues(Long registrationId, Long eventId, List<RegistrationFieldValueRequest> requests);

	List<RegistrationFieldValueResponse> getRegistrationFieldValues(Long registrationId, Long eventId,
			Long organizationId);
}
