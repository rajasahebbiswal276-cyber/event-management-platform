
package com.eventplatform.service;

import java.util.List;

import com.eventplatform.dto.request.LandingPageSectionRequest;
import com.eventplatform.dto.request.LandingPageUpdateRequest;
import com.eventplatform.dto.response.LandingPageResponse;
import com.eventplatform.dto.response.LandingPageSectionResponse;

public interface LandingPageService {

	// Get or create landing page for an event
	LandingPageResponse getLandingPage(Long eventId, Long organizationId);

	// Update landing page design and appearance
	LandingPageResponse updateLandingPage(Long eventId, Long organizationId, LandingPageUpdateRequest request);

	// Add a new section
	LandingPageSectionResponse addSection(Long eventId, Long organizationId, LandingPageSectionRequest request);

	// Update an existing section
	LandingPageSectionResponse updateSection(Long eventId, Long sectionId, Long organizationId,
			LandingPageSectionRequest request);

	// Delete a section
	void deleteSection(Long eventId, Long sectionId, Long organizationId);

	// Change the order of sections
	LandingPageResponse reorderSections(Long eventId, Long organizationId, List<Long> sectionIds);

	// Get published event landing page for public visitors
	LandingPageResponse getPublicLandingPage(String slug);
}
