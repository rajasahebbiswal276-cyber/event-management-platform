
package com.eventplatform.service.impl;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.eventplatform.dto.request.RegistrationFieldValueRequest;
import com.eventplatform.dto.response.RegistrationFieldValueResponse;
import com.eventplatform.entity.FormFieldType;
import com.eventplatform.entity.Registration;
import com.eventplatform.entity.RegistrationFieldValue;
import com.eventplatform.entity.RegistrationFormField;
import com.eventplatform.exception.ResourceNotFoundException;
import com.eventplatform.repository.RegistrationFieldValueRepository;
import com.eventplatform.repository.RegistrationFormFieldRepository;
import com.eventplatform.repository.RegistrationRepository;
import com.eventplatform.service.RegistrationFieldValueService;

@Service
@Transactional
public class RegistrationFieldValueServiceImpl implements RegistrationFieldValueService {

	private final RegistrationFieldValueRepository valueRepository;
	private final RegistrationFormFieldRepository formFieldRepository;
	private final RegistrationRepository registrationRepository;
	private final ObjectMapper objectMapper;

	public RegistrationFieldValueServiceImpl(RegistrationFieldValueRepository valueRepository,
			RegistrationFormFieldRepository formFieldRepository, RegistrationRepository registrationRepository,
			ObjectMapper objectMapper) {

		this.valueRepository = valueRepository;
		this.formFieldRepository = formFieldRepository;
		this.registrationRepository = registrationRepository;
		this.objectMapper = objectMapper;
	}

	@Override
	public void saveRegistrationFieldValues(Long registrationId, Long eventId,
			List<RegistrationFieldValueRequest> requests) {

		Registration registration = registrationRepository.findById(registrationId)
				.orElseThrow(() -> new ResourceNotFoundException("Registration not found"));

		if (!registration.getEvent().getId().equals(eventId)) {
			throw new ResourceNotFoundException("Registration does not belong to this event");
		}

		List<RegistrationFormField> eventFields = formFieldRepository.findAllByEventIdOrderByDisplayOrderAsc(eventId);

		Map<Long, RegistrationFormField> fieldsById = new HashMap<>();

		for (RegistrationFormField field : eventFields) {
			fieldsById.put(field.getId(), field);
		}

		Map<Long, String> submittedValues = new HashMap<>();
		Set<Long> submittedFieldIds = new HashSet<>();

		if (requests != null) {
			for (RegistrationFieldValueRequest request : requests) {

				Long fieldId = request.getFormFieldId();

				if (!submittedFieldIds.add(fieldId)) {
					throw new IllegalArgumentException("A form field cannot be submitted more than once");
				}

				RegistrationFormField field = fieldsById.get(fieldId);

				if (field == null) {
					throw new IllegalArgumentException("Invalid form field for this event: " + fieldId);
				}

				String value = request.getFieldValue().trim();

				validateFieldValue(field, value);

				submittedValues.put(fieldId, value);
			}
		}

		for (RegistrationFormField field : eventFields) {

			String value = submittedValues.get(field.getId());

			if (field.isRequired() && (value == null || value.isBlank())) {

				throw new IllegalArgumentException("Required field is missing: " + field.getLabel());
			}
		}

		List<RegistrationFieldValue> valuesToSave = new ArrayList<>();

		for (Map.Entry<Long, String> entry : submittedValues.entrySet()) {

			RegistrationFormField field = fieldsById.get(entry.getKey());

			RegistrationFieldValue fieldValue = new RegistrationFieldValue();

			fieldValue.setRegistration(registration);
			fieldValue.setFormField(field);
			fieldValue.setFieldValue(entry.getValue());

			valuesToSave.add(fieldValue);
		}

		valueRepository.saveAll(valuesToSave);
	}

	@Override
	@Transactional(readOnly = true)
	public List<RegistrationFieldValueResponse> getRegistrationFieldValues(Long registrationId, Long eventId,
			Long organizationId) {

		Registration registration = registrationRepository.findById(registrationId)
				.orElseThrow(() -> new ResourceNotFoundException("Registration not found"));

		if (!registration.getEvent().getId().equals(eventId)
				|| !registration.getEvent().getOrganization().getId().equals(organizationId)) {

			throw new ResourceNotFoundException("Registration not found or you do not have access");
		}

		return valueRepository.findAllByRegistrationId(registrationId).stream().map(this::mapToResponse).toList();
	}

	private void validateFieldValue(RegistrationFormField field, String value) {

		FormFieldType type = field.getFieldType();

		switch (type) {

		case EMAIL:
			if (!Pattern.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$", value)) {

				throw new IllegalArgumentException("Invalid email for " + field.getLabel());
			}
			break;

		case PHONE:
			if (!Pattern.matches("^[0-9]{10,15}$", value)) {
				throw new IllegalArgumentException("Invalid phone number for " + field.getLabel());
			}
			break;

		case NUMBER:
			try {
				new BigDecimal(value);
			} catch (NumberFormatException exception) {
				throw new IllegalArgumentException("Invalid number for " + field.getLabel());
			}
			break;

		case DATE:
			try {
				LocalDate.parse(value);
			} catch (Exception exception) {
				throw new IllegalArgumentException("Date must use yyyy-MM-dd format for " + field.getLabel());
			}
			break;

		case DROPDOWN:
		case RADIO:
			List<String> options = getOptions(field);

			if (!options.contains(value)) {
				throw new IllegalArgumentException("Invalid option selected for " + field.getLabel());
			}
			break;

		case CHECKBOX:
			List<String> checkboxOptions = getOptions(field);

			String[] selectedOptions = value.split(",");

			for (String selected : selectedOptions) {
				if (!checkboxOptions.contains(selected.trim())) {
					throw new IllegalArgumentException("Invalid checkbox option for " + field.getLabel());
				}
			}
			break;

		case SHORT_TEXT:
		case LONG_TEXT:
			break;

		default:
			throw new IllegalArgumentException("Unsupported form field type");
		}

		String regex = field.getValidationRegex();

		if (regex != null && !regex.isBlank()) {
			try {
				if (!Pattern.matches(regex, value)) {
					throw new IllegalArgumentException("Invalid value for " + field.getLabel());
				}
			} catch (java.util.regex.PatternSyntaxException exception) {
				throw new IllegalArgumentException("Invalid validation pattern configured for " + field.getLabel());
			}
		}
	}

	private List<String> getOptions(RegistrationFormField field) {

		String optionsJson = field.getOptionsJson();

		if (optionsJson == null || optionsJson.isBlank()) {
			throw new IllegalArgumentException("No options configured for " + field.getLabel());
		}

		try {
			return objectMapper.readValue(optionsJson, new TypeReference<List<String>>() {
			});
		} catch (JsonProcessingException exception) {
			throw new IllegalStateException("Unable to read options for " + field.getLabel());
		}
	}

	private RegistrationFieldValueResponse mapToResponse(RegistrationFieldValue value) {

		RegistrationFieldValueResponse response = new RegistrationFieldValueResponse();

		response.setId(value.getId());
		response.setFormFieldId(value.getFormField().getId());
		response.setFieldLabel(value.getFormField().getLabel());
		response.setFieldKey(value.getFormField().getFieldKey());
		response.setFieldValue(value.getFieldValue());
		response.setCreatedAt(value.getCreatedAt());

		return response;
	}
}
