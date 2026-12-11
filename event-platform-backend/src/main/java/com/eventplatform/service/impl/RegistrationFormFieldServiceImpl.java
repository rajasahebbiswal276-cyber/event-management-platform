
package com.eventplatform.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.eventplatform.dto.request.FormFieldCreateRequest;
import com.eventplatform.dto.response.FormFieldResponse;
import com.eventplatform.entity.Event;
import com.eventplatform.entity.EventStatus;
import com.eventplatform.entity.FormFieldType;
import com.eventplatform.entity.RegistrationFormField;
import com.eventplatform.exception.ResourceNotFoundException;
import com.eventplatform.repository.EventRepository;
import com.eventplatform.repository.RegistrationFormFieldRepository;
import com.eventplatform.repository.RegistrationFieldValueRepository;
import com.eventplatform.service.RegistrationFormFieldService;

@Service
@Transactional
public class RegistrationFormFieldServiceImpl implements RegistrationFormFieldService {

	private final RegistrationFormFieldRepository formFieldRepository;
	private final EventRepository eventRepository;
	private final RegistrationFieldValueRepository registrationFieldValueRepository;
	private final ObjectMapper objectMapper;

	public RegistrationFormFieldServiceImpl(RegistrationFormFieldRepository formFieldRepository,
			EventRepository eventRepository, RegistrationFieldValueRepository registrationFieldValueRepository,
			ObjectMapper objectMapper) {

		this.formFieldRepository = formFieldRepository;
		this.eventRepository = eventRepository;
		this.registrationFieldValueRepository = registrationFieldValueRepository;
		this.objectMapper = objectMapper;
	}

	// 1. Create a registration form field.
	@Override
	public FormFieldResponse createFormField(Long eventId, Long organizationId, FormFieldCreateRequest request) {

		Event event = getOwnedEvent(eventId, organizationId);

		validateOptions(request);

		if (formFieldRepository.existsByFieldKeyIgnoreCaseAndEventId(request.getFieldKey(), eventId)) {

			throw new IllegalArgumentException("A form field with this field key already exists");
		}

		RegistrationFormField field = new RegistrationFormField();

		field.setLabel(request.getLabel());
		field.setFieldKey(request.getFieldKey());
		field.setFieldType(request.getFieldType());
		field.setRequired(request.getRequired());
		field.setOptionsJson(convertOptionsToJson(request.getOptions()));
		field.setPlaceholder(request.getPlaceholder());
		field.setDisplayOrder(request.getDisplayOrder());
		field.setValidationRegex(request.getValidationRegex());
		field.setEvent(event);

		return mapToResponse(formFieldRepository.save(field));
	}

	// 2. Get all form fields for an organization's event.
	@Override
	@Transactional(readOnly = true)
	public List<FormFieldResponse> getFormFields(Long eventId, Long organizationId) {

		getOwnedEvent(eventId, organizationId);

		return formFieldRepository.findAllByEventIdOrderByDisplayOrderAsc(eventId).stream().map(this::mapToResponse)
				.toList();
	}

	// 3. Update an existing form field.
	@Override
	public FormFieldResponse updateFormField(Long eventId, Long fieldId, Long organizationId,
			FormFieldCreateRequest request) {

		Event event = getOwnedEvent(eventId, organizationId);

		RegistrationFormField field = formFieldRepository.findByIdAndEventId(fieldId, eventId)
				.orElseThrow(() -> new ResourceNotFoundException("Registration form field not found"));

		validateOptions(request);

		if (formFieldRepository.existsByFieldKeyIgnoreCaseAndEventIdAndIdNot(request.getFieldKey(), eventId, fieldId)) {

			throw new IllegalArgumentException("A form field with this field key already exists");
		}

		field.setLabel(request.getLabel());
		field.setFieldKey(request.getFieldKey());
		field.setFieldType(request.getFieldType());
		field.setRequired(request.getRequired());
		field.setOptionsJson(convertOptionsToJson(request.getOptions()));
		field.setPlaceholder(request.getPlaceholder());
		field.setDisplayOrder(request.getDisplayOrder());
		field.setValidationRegex(request.getValidationRegex());
		field.setEvent(event);

		return mapToResponse(formFieldRepository.save(field));
	}

	// 4. Delete a form field only if no participant has answered it.
	@Override
	public void deleteFormField(Long eventId, Long fieldId, Long organizationId) {

		getOwnedEvent(eventId, organizationId);

		RegistrationFormField field = formFieldRepository.findByIdAndEventId(fieldId, eventId)
				.orElseThrow(() -> new ResourceNotFoundException("Registration form field not found"));

		// Protect participant answers from accidental deletion.
		if (registrationFieldValueRepository.existsByFormFieldId(fieldId)) {

			throw new IllegalArgumentException(
					"Cannot delete this form field because participants have already submitted answers");
		}

		formFieldRepository.delete(field);
	}

	// 5. Get public form fields for a published event.
	@Override
	@Transactional(readOnly = true)
	public List<FormFieldResponse> getPublicFormFields(Long eventId) {

		Event event = eventRepository.findById(eventId)
				.orElseThrow(() -> new ResourceNotFoundException("Event not found"));

		if (event.getStatus() != EventStatus.PUBLISHED) {
			throw new ResourceNotFoundException("Published event not found");
		}

		return formFieldRepository.findAllByEventIdOrderByDisplayOrderAsc(eventId).stream().map(this::mapToResponse)
				.toList();
	}

	// 6. Verify event ownership.
	private Event getOwnedEvent(Long eventId, Long organizationId) {

		return eventRepository.findByIdAndOrganizationId(eventId, organizationId)
				.orElseThrow(() -> new ResourceNotFoundException("Event not found or you do not have access"));
	}

	// 7. Validate dropdown, radio and checkbox options.
	private void validateOptions(FormFieldCreateRequest request) {

		FormFieldType type = request.getFieldType();
		List<String> options = request.getOptions();

		boolean needsOptions = type == FormFieldType.DROPDOWN || type == FormFieldType.RADIO
				|| type == FormFieldType.CHECKBOX;

		if (needsOptions) {

			if (options == null || options.isEmpty()) {
				throw new IllegalArgumentException("Options are required for dropdown, radio and checkbox fields");
			}

			if (options.stream().anyMatch(option -> option == null || option.isBlank())) {

				throw new IllegalArgumentException("Options cannot contain empty values");
			}

			if (options.stream().map(String::trim).distinct().count() != options.size()) {

				throw new IllegalArgumentException("Duplicate options are not allowed");
			}

		} else if (options != null && !options.isEmpty()) {

			throw new IllegalArgumentException("Options are only supported for dropdown, radio and checkbox fields");
		}
	}

	// 8. Convert options list into JSON.
	private String convertOptionsToJson(List<String> options) {

		if (options == null || options.isEmpty()) {
			return null;
		}

		try {
			return objectMapper.writeValueAsString(options);

		} catch (JsonProcessingException exception) {

			throw new IllegalArgumentException("Unable to process form field options");
		}
	}

	// 9. Convert saved JSON into options list.
	private List<String> convertJsonToOptions(String optionsJson) {

		if (optionsJson == null || optionsJson.isBlank()) {
			return List.of();
		}

		try {
			return objectMapper.readValue(optionsJson, new TypeReference<List<String>>() {
			});

		} catch (JsonProcessingException exception) {

			throw new IllegalStateException("Unable to read saved form field options");
		}
	}

	// 10. Convert entity into response DTO.
	private FormFieldResponse mapToResponse(RegistrationFormField field) {

		FormFieldResponse response = new FormFieldResponse();

		response.setId(field.getId());
		response.setLabel(field.getLabel());
		response.setFieldKey(field.getFieldKey());
		response.setFieldType(field.getFieldType());
		response.setRequired(field.isRequired());
		response.setOptions(convertJsonToOptions(field.getOptionsJson()));
		response.setPlaceholder(field.getPlaceholder());
		response.setDisplayOrder(field.getDisplayOrder());
		response.setValidationRegex(field.getValidationRegex());
		response.setEventId(field.getEvent().getId());
		response.setCreatedAt(field.getCreatedAt());
		response.setUpdatedAt(field.getUpdatedAt());

		return response;
	}
}
