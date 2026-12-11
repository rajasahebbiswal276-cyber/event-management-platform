
package com.eventplatform.service.impl;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.eventplatform.dto.request.LandingPageSectionRequest;
import com.eventplatform.dto.request.LandingPageUpdateRequest;
import com.eventplatform.dto.response.LandingPageResponse;
import com.eventplatform.dto.response.LandingPageSectionResponse;
import com.eventplatform.entity.Event;
import com.eventplatform.entity.EventLandingPage;
import com.eventplatform.entity.LandingPageSection;
import com.eventplatform.exception.ResourceNotFoundException;
import com.eventplatform.repository.EventRepository;
import com.eventplatform.repository.LandingPageRepository;
import com.eventplatform.repository.LandingPageSectionRepository;
import com.eventplatform.service.LandingPageService;

@Service
@Transactional
public class LandingPageServiceImpl implements LandingPageService {

	private final EventRepository eventRepository;
	private final LandingPageRepository landingPageRepository;
	private final LandingPageSectionRepository sectionRepository;

	public LandingPageServiceImpl(EventRepository eventRepository, LandingPageRepository landingPageRepository,
			LandingPageSectionRepository sectionRepository) {

		this.eventRepository = eventRepository;
		this.landingPageRepository = landingPageRepository;
		this.sectionRepository = sectionRepository;
	}

	// Get or create landing page
	@Override
	public LandingPageResponse getLandingPage(Long eventId, Long organizationId) {

		Event event = getOwnedEvent(eventId, organizationId);

		EventLandingPage landingPage = landingPageRepository.findByEventId(eventId).orElseGet(() -> {

			EventLandingPage newPage = new EventLandingPage();

			newPage.setEvent(event);

			return landingPageRepository.save(newPage);
		});

		return mapToLandingPageResponse(landingPage);
	}

	// Update landing page design
	@Override
	public LandingPageResponse updateLandingPage(Long eventId, Long organizationId, LandingPageUpdateRequest request) {

		Event event = getOwnedEvent(eventId, organizationId);

		EventLandingPage landingPage = getOrCreateLandingPage(event);

		if (request.getTemplateName() != null) {
			landingPage.setTemplateName(request.getTemplateName().trim());
		}

		if (request.getHeroTitle() != null) {
			landingPage.setHeroTitle(request.getHeroTitle().trim());
		}

		if (request.getHeroSubtitle() != null) {
			landingPage.setHeroSubtitle(request.getHeroSubtitle().trim());
		}

		if (request.getHeroDescription() != null) {
			landingPage.setHeroDescription(request.getHeroDescription());
		}

		if (request.getBannerImageUrl() != null) {
			landingPage.setBannerImageUrl(request.getBannerImageUrl().trim());
		}

		if (request.getPrimaryColor() != null) {
			landingPage.setPrimaryColor(request.getPrimaryColor());
		}

		if (request.getSecondaryColor() != null) {
			landingPage.setSecondaryColor(request.getSecondaryColor());
		}

		if (request.getBackgroundColor() != null) {
			landingPage.setBackgroundColor(request.getBackgroundColor());
		}

		if (request.getFontFamily() != null) {
			landingPage.setFontFamily(request.getFontFamily().trim());
		}

		landingPage = landingPageRepository.save(landingPage);

		return mapToLandingPageResponse(landingPage);
	}

	// Add a section
	@Override
	public LandingPageSectionResponse addSection(Long eventId, Long organizationId, LandingPageSectionRequest request) {

		Event event = getOwnedEvent(eventId, organizationId);

		EventLandingPage landingPage = getOrCreateLandingPage(event);

		String sectionType = request.getSectionType().trim().toUpperCase();

		validateSectionType(sectionType);

		if (sectionRepository.existsByLandingPageIdAndSectionType(landingPage.getId(), sectionType)) {

			throw new IllegalArgumentException("This section type already exists");
		}

		if (sectionRepository.existsByLandingPageIdAndDisplayOrder(landingPage.getId(), request.getDisplayOrder())) {

			throw new IllegalArgumentException("This display order is already used");
		}

		LandingPageSection section = new LandingPageSection();

		section.setLandingPage(landingPage);
		section.setSectionType(sectionType);
		section.setSectionTitle(request.getSectionTitle().trim());
		section.setContent(request.getContent());
		section.setImageUrl(request.getImageUrl());
		section.setEnabled(request.getEnabled());
		section.setDisplayOrder(request.getDisplayOrder());

		section = sectionRepository.save(section);

		return mapToSectionResponse(section);
	}

	// Update a section
	@Override
	public LandingPageSectionResponse updateSection(Long eventId, Long sectionId, Long organizationId,
			LandingPageSectionRequest request) {

		Event event = getOwnedEvent(eventId, organizationId);

		EventLandingPage landingPage = getOrCreateLandingPage(event);

		LandingPageSection section = sectionRepository.findByIdAndLandingPageId(sectionId, landingPage.getId())
				.orElseThrow(() -> new ResourceNotFoundException("Landing page section not found"));

		String sectionType = request.getSectionType().trim().toUpperCase();

		validateSectionType(sectionType);

		List<LandingPageSection> existingSections = sectionRepository
				.findAllByLandingPageIdOrderByDisplayOrderAsc(landingPage.getId());

		for (LandingPageSection existing : existingSections) {

			if (!existing.getId().equals(sectionId) && existing.getSectionType().equals(sectionType)) {

				throw new IllegalArgumentException("This section type already exists");
			}

			if (!existing.getId().equals(sectionId) && existing.getDisplayOrder().equals(request.getDisplayOrder())) {

				throw new IllegalArgumentException("This display order is already used");
			}
		}

		section.setSectionType(sectionType);
		section.setSectionTitle(request.getSectionTitle().trim());
		section.setContent(request.getContent());
		section.setImageUrl(request.getImageUrl());
		section.setEnabled(request.getEnabled());
		section.setDisplayOrder(request.getDisplayOrder());

		section = sectionRepository.save(section);

		return mapToSectionResponse(section);
	}

	// Delete a section
	@Override
	public void deleteSection(Long eventId, Long sectionId, Long organizationId) {

		Event event = getOwnedEvent(eventId, organizationId);

		EventLandingPage landingPage = getOrCreateLandingPage(event);

		LandingPageSection section = sectionRepository.findByIdAndLandingPageId(sectionId, landingPage.getId())
				.orElseThrow(() -> new ResourceNotFoundException("Landing page section not found"));

		sectionRepository.delete(section);
	}

	// Reorder all sections
	@Override
	public LandingPageResponse reorderSections(Long eventId, Long organizationId, List<Long> sectionIds) {

		Event event = getOwnedEvent(eventId, organizationId);

		EventLandingPage landingPage = getOrCreateLandingPage(event);

		List<LandingPageSection> sections = sectionRepository
				.findAllByLandingPageIdOrderByDisplayOrderAsc(landingPage.getId());

		if (sectionIds == null || sectionIds.size() != sections.size()
				|| new HashSet<>(sectionIds).size() != sectionIds.size()) {

			throw new IllegalArgumentException("Provide every section ID exactly once");
		}

		Set<Long> existingIds = new HashSet<>();

		for (LandingPageSection section : sections) {
			existingIds.add(section.getId());
		}

		if (!existingIds.equals(new HashSet<>(sectionIds))) {
			throw new IllegalArgumentException("Invalid section IDs");
		}

		// Temporarily assign negative positions to avoid
		// conflicts with the unique display-order constraint.
		int temporaryOrder = -1;

		for (LandingPageSection section : sections) {
			section.setDisplayOrder(temporaryOrder--);
		}

		sectionRepository.flush();

		// Assign the final positions
		for (int i = 0; i < sectionIds.size(); i++) {

			Long sectionId = sectionIds.get(i);

			for (LandingPageSection section : sections) {

				if (section.getId().equals(sectionId)) {
					section.setDisplayOrder(i);
					break;
				}
			}
		}

		sectionRepository.saveAll(sections);

		return mapToLandingPageResponse(landingPage);
	}

	// Check event ownership
	private Event getOwnedEvent(Long eventId, Long organizationId) {

		return eventRepository.findByIdAndOrganizationId(eventId, organizationId)
				.orElseThrow(() -> new ResourceNotFoundException("Event not found"));
	}

	// Find or create landing page
	private EventLandingPage getOrCreateLandingPage(Event event) {

		return landingPageRepository.findByEventId(event.getId()).orElseGet(() -> {

			EventLandingPage page = new EventLandingPage();

			page.setEvent(event);

			return landingPageRepository.save(page);
		});
	}

	// Validate supported section types
	private void validateSectionType(String sectionType) {

		Set<String> allowedTypes = Set.of("ABOUT", "SCHEDULE", "SPEAKERS", "SPONSORS", "VENUE", "FAQ", "CONTACT",
				"HIGHLIGHTS");

		if (!allowedTypes.contains(sectionType)) {
			throw new IllegalArgumentException("Invalid section type: " + sectionType);
		}
	}

	// Convert entity to landing page response
	private LandingPageResponse mapToLandingPageResponse(EventLandingPage landingPage) {

		LandingPageResponse response = new LandingPageResponse();

		response.setId(landingPage.getId());
		response.setEventId(landingPage.getEvent().getId());
		response.setTemplateName(landingPage.getTemplateName());
		response.setHeroTitle(landingPage.getHeroTitle());
		response.setHeroSubtitle(landingPage.getHeroSubtitle());
		response.setHeroDescription(landingPage.getHeroDescription());
		response.setBannerImageUrl(landingPage.getBannerImageUrl());
		response.setPrimaryColor(landingPage.getPrimaryColor());
		response.setSecondaryColor(landingPage.getSecondaryColor());
		response.setBackgroundColor(landingPage.getBackgroundColor());
		response.setFontFamily(landingPage.getFontFamily());

		List<LandingPageSectionResponse> sectionResponses = sectionRepository
				.findAllByLandingPageIdOrderByDisplayOrderAsc(landingPage.getId()).stream()
				.map(this::mapToSectionResponse).toList();

		response.setSections(sectionResponses);
		response.setCreatedAt(landingPage.getCreatedAt());
		response.setUpdatedAt(landingPage.getUpdatedAt());

		return response;
	}

	@Override
	@Transactional(readOnly = true)
	public LandingPageResponse getPublicLandingPage(String slug) {

		Event event = eventRepository.findBySlugAndStatus(slug, com.eventplatform.entity.EventStatus.PUBLISHED)
				.orElseThrow(() -> new ResourceNotFoundException("Published event not found"));

		EventLandingPage landingPage = landingPageRepository.findByEventId(event.getId())
				.orElseThrow(() -> new ResourceNotFoundException("Landing page not found"));

		LandingPageResponse response = mapToLandingPageResponse(landingPage);

		// Only show enabled sections publicly
		response.setSections(
				response.getSections().stream().filter(section -> Boolean.TRUE.equals(section.getEnabled())).toList());

		return response;
	}

	// Convert section entity to response
	private LandingPageSectionResponse mapToSectionResponse(LandingPageSection section) {

		LandingPageSectionResponse response = new LandingPageSectionResponse();

		response.setId(section.getId());
		response.setLandingPageId(section.getLandingPage().getId());
		response.setSectionType(section.getSectionType());
		response.setSectionTitle(section.getSectionTitle());
		response.setContent(section.getContent());
		response.setImageUrl(section.getImageUrl());
		response.setEnabled(section.getEnabled());
		response.setDisplayOrder(section.getDisplayOrder());
		response.setCreatedAt(section.getCreatedAt());
		response.setUpdatedAt(section.getUpdatedAt());

		return response;
	}
}
