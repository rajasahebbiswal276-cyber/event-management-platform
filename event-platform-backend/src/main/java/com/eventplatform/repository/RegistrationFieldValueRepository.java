
package com.eventplatform.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.eventplatform.entity.RegistrationFieldValue;

@Repository
public interface RegistrationFieldValueRepository extends JpaRepository<RegistrationFieldValue, Long> {

	List<RegistrationFieldValue> findAllByRegistrationId(Long registrationId);

	boolean existsByFormFieldId(Long formFieldId);

	boolean existsByRegistrationIdAndFormFieldId(Long registrationId, Long formFieldId);
}
