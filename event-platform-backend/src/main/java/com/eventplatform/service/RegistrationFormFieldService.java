
package com.eventplatform.service;

import java.util.List;

import com.eventplatform.dto.request.FormFieldCreateRequest;
import com.eventplatform.dto.response.FormFieldResponse;

public interface RegistrationFormFieldService {

	FormFieldResponse createFormField(Long eventId, Long organizationId, FormFieldCreateRequest request);

	List<FormFieldResponse> getFormFields(Long eventId, Long organizationId);

	FormFieldResponse updateFormField(Long eventId, Long fieldId, Long organizationId, FormFieldCreateRequest request);

	void deleteFormField(Long eventId, Long fieldId, Long organizationId);

	List<FormFieldResponse> getPublicFormFields(Long eventId);
}
