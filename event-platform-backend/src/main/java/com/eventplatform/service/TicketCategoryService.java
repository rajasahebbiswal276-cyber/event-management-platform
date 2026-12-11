
package com.eventplatform.service;

import java.util.List;

import com.eventplatform.dto.request.TicketCategoryCreateRequest;
import com.eventplatform.dto.response.TicketCategoryResponse;

public interface TicketCategoryService {

	TicketCategoryResponse createTicketCategory(Long eventId, Long organizationId, TicketCategoryCreateRequest request);

	List<TicketCategoryResponse> getTicketCategories(Long eventId, Long organizationId);

	TicketCategoryResponse getTicketCategoryById(Long eventId, Long ticketCategoryId, Long organizationId);

	TicketCategoryResponse updateTicketCategory(Long eventId, Long ticketCategoryId, Long organizationId,
			TicketCategoryCreateRequest request);

	void deleteTicketCategory(Long eventId, Long ticketCategoryId, Long organizationId);
}
