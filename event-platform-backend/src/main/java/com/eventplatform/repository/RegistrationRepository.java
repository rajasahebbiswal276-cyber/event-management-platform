
package com.eventplatform.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.eventplatform.entity.Registration;
import com.eventplatform.entity.RegistrationStatus;

@Repository
public interface RegistrationRepository extends JpaRepository<Registration, Long> {

	Optional<Registration> findByRegistrationCode(String registrationCode);

	List<Registration> findAllByEventId(Long eventId);

	List<Registration> findAllByTicketCategoryId(Long ticketCategoryId);

	List<Registration> findAllByEventIdAndStatus(Long eventId, RegistrationStatus status);

	long countByEventId(Long eventId);

	long countByEventIdAndStatus(Long eventId, RegistrationStatus status);

	boolean existsByRegistrationCode(String registrationCode);

	long countByEventOrganizationId(Long organizationId);

	List<Registration> findTop5ByEventOrganizationIdOrderByRegisteredAtDesc(Long organizationId);

	long countByEvent_Organization_Id(Long organizationId);

	List<Registration> findTop10ByEvent_Organization_IdOrderByRegisteredAtDesc(Long organizationId);

	// Search participants by name/email and optional filters.

	@Query("""
			SELECT r FROM Registration r
			WHERE r.event.id = :eventId
			AND (
			    CAST(:search AS string) IS NULL
			    OR LOWER(r.participantName) LIKE
			       LOWER(CONCAT('%', CAST(:search AS string), '%'))
			    OR LOWER(r.participantEmail) LIKE
			       LOWER(CONCAT('%', CAST(:search AS string), '%'))
			)
			AND (
			    CAST(:status AS string) IS NULL
			    OR r.status = :status
			)
			AND (
			    :ticketCategoryId IS NULL
			    OR r.ticketCategory.id = :ticketCategoryId
			)
			ORDER BY r.registeredAt DESC
			""")
	List<Registration> searchEventRegistrations(@Param("eventId") Long eventId, @Param("search") String search,
			@Param("status") RegistrationStatus status, @Param("ticketCategoryId") Long ticketCategoryId);
	
	

}
