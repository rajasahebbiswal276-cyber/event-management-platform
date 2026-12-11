
package com.eventplatform.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.eventplatform.entity.EventLandingPage;

@Repository
public interface LandingPageRepository extends JpaRepository<EventLandingPage, Long> {

	// Find landing page using event ID
	Optional<EventLandingPage> findByEventId(Long eventId);

	// Check whether an event already has a landing page
	boolean existsByEventId(Long eventId);
}
