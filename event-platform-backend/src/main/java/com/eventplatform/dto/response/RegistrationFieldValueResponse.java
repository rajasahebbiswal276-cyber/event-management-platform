
package com.eventplatform.dto.response;

import java.time.LocalDateTime;

public class RegistrationFieldValueResponse {

	private Long id;

	private Long formFieldId;

	private String fieldLabel;

	private String fieldKey;

	private String fieldValue;

	private LocalDateTime createdAt;

	public RegistrationFieldValueResponse() {
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getFormFieldId() {
		return formFieldId;
	}

	public void setFormFieldId(Long formFieldId) {
		this.formFieldId = formFieldId;
	}

	public String getFieldLabel() {
		return fieldLabel;
	}

	public void setFieldLabel(String fieldLabel) {
		this.fieldLabel = fieldLabel;
	}

	public String getFieldKey() {
		return fieldKey;
	}

	public void setFieldKey(String fieldKey) {
		this.fieldKey = fieldKey;
	}

	public String getFieldValue() {
		return fieldValue;
	}

	public void setFieldValue(String fieldValue) {
		this.fieldValue = fieldValue;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
}
