package com.eventplatform.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.eventplatform.entity.Event;
import com.eventplatform.entity.EventStatus;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
	// Find an event using its public URL slug
	Optional<Event> findBySlug(String slug);

	// Check whether a slug already exists
	boolean existsBySlug(String slug);

	// Get all events belonging to an organization
	List<Event> findAllByOrganizationId(Long organizationId);

	// Get events belonging to an organization using their status
	List<Event> findAllByOrganizationIdAndStatus(Long organizationId, com.eventplatform.entity.EventStatus status);

	// Check whether an event belongs to a particular organization
	boolean existsByIdAndOrganizationId(Long eventId, Long organizationId);

	// Find a specific event owned by an organization
	Optional<Event> findByIdAndOrganizationId(Long eventId, Long organizationId);

	Optional<Event> findBySlugAndStatus(String slug, EventStatus status);

	long countByOrganizationId(Long organizationId);

	long countByOrganizationIdAndStatus(Long organizationId, EventStatus status);

	List<Event> findAllByOrganizationIdAndStartDateTimeAfterOrderByStartDateTimeAsc(Long organizationId,
			java.time.LocalDateTime dateTime);

	List<Event> findAllByOrganizationIdAndEndDateTimeBeforeOrderByEndDateTimeDesc(Long organizationId,
			java.time.LocalDateTime dateTime);

	long countByOrganization_Id(Long organizationId);

	long countByOrganization_IdAndStatus(Long organizationId, EventStatus status);

	List<Event> findAllByOrganization_IdAndStartDateTimeAfterOrderByStartDateTimeAsc(Long organizationId,
			LocalDateTime currentDateTime);

	List<Event> findAllByOrganization_IdAndStartDateTimeBeforeOrderByStartDateTimeDesc(Long organizationId,
			LocalDateTime currentDateTime);
}
