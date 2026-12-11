package com.eventplatform.service;

import com.eventplatform.dto.request.LoginRequest;
import com.eventplatform.dto.request.OrganizationRegisterRequest;
import com.eventplatform.dto.response.LoginResponse;
import com.eventplatform.dto.response.OrganizationResponse;

public interface OrganizationService {
	OrganizationResponse registerOrganization(OrganizationRegisterRequest request);

	OrganizationResponse getOrganizationById(Long id);

	LoginResponse loginOrganization(LoginRequest request);
}
