
package com.eventplatform.service;

import com.eventplatform.dto.response.EventStatisticsResponse;

public interface EventStatisticsService {

	EventStatisticsResponse getEventStatistics(Long eventId, Long organizationId);
}
