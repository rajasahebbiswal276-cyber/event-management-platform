
package com.eventplatform.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.eventplatform.entity.LandingPageSection;

@Repository
public interface LandingPageSectionRepository extends JpaRepository<LandingPageSection, Long> {

	// Get all sections of a landing page in display order
	List<LandingPageSection> findAllByLandingPageIdOrderByDisplayOrderAsc(Long landingPageId);

	// Find a particular section belonging to a landing page
	Optional<LandingPageSection> findByIdAndLandingPageId(Long id, Long landingPageId);

	// Check whether a section order already exists
	boolean existsByLandingPageIdAndDisplayOrder(Long landingPageId, Integer displayOrder);

	// Check whether a section already exists with a given type
	boolean existsByLandingPageIdAndSectionType(Long landingPageId, String sectionType);
}
