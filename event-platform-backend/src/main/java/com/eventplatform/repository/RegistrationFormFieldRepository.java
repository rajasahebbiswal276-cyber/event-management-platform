
package com.eventplatform.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.eventplatform.entity.RegistrationFormField;

@Repository
public interface RegistrationFormFieldRepository extends JpaRepository<RegistrationFormField, Long> {

	List<RegistrationFormField> findAllByEventIdOrderByDisplayOrderAsc(Long eventId);

	Optional<RegistrationFormField> findByIdAndEventId(Long id, Long eventId);

	boolean existsByFieldKeyIgnoreCaseAndEventId(String fieldKey, Long eventId);

	boolean existsByFieldKeyIgnoreCaseAndEventIdAndIdNot(String fieldKey, Long eventId, Long id);
}
