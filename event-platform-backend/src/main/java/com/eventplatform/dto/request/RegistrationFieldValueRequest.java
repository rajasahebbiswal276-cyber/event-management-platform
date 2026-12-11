
package com.eventplatform.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegistrationFieldValueRequest {

	@NotNull(message = "Form field ID is required")
	private Long formFieldId;

	@NotBlank(message = "Field value is required")
	@Size(max = 5000, message = "Field value cannot exceed 5000 characters")
	private String fieldValue;

	public RegistrationFieldValueRequest() {
	}

	public Long getFormFieldId() {
		return formFieldId;
	}

	public void setFormFieldId(Long formFieldId) {
		this.formFieldId = formFieldId;
	}

	public String getFieldValue() {
		return fieldValue;
	}

	public void setFieldValue(String fieldValue) {
		this.fieldValue = fieldValue;
	}
}
