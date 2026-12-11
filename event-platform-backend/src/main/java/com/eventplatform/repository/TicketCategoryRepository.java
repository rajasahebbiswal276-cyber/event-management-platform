
package com.eventplatform.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.eventplatform.entity.TicketCategory;

@Repository
public interface TicketCategoryRepository extends JpaRepository<TicketCategory, Long> {

	List<TicketCategory> findAllByEventId(Long eventId);

	Optional<TicketCategory> findByIdAndEventId(Long ticketCategoryId, Long eventId);

	boolean existsByNameIgnoreCaseAndEventId(String name, Long eventId);
}
