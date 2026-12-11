
package com.eventplatform.service;

import com.eventplatform.dto.response.DashboardResponse;

public interface DashboardService {

	DashboardResponse getOrganizationDashboard(Long organizationId);

}
