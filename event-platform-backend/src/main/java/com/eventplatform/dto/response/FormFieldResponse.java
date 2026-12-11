
package com.eventplatform.dto.response;

import java.time.LocalDateTime;
import java.util.List;

import com.eventplatform.entity.FormFieldType;

public class FormFieldResponse {

	private Long id;

	private String label;

	private String fieldKey;

	private FormFieldType fieldType;

	private Boolean required;

	private List<String> options;

	private String placeholder;

	private Integer displayOrder;

	private String validationRegex;

	private Long eventId;

	private LocalDateTime createdAt;

	private LocalDateTime updatedAt;

	public FormFieldResponse(Long id, String label, String fieldKey, FormFieldType fieldType, Boolean required,
			List<String> options, String placeholder, Integer displayOrder, String validationRegex, Long eventId,
			LocalDateTime createdAt, LocalDateTime updatedAt) {
		super();
		this.id = id;
		this.label = label;
		this.fieldKey = fieldKey;
		this.fieldType = fieldType;
		this.required = required;
		this.options = options;
		this.placeholder = placeholder;
		this.displayOrder = displayOrder;
		this.validationRegex = validationRegex;
		this.eventId = eventId;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}

	public FormFieldResponse() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	public String getFieldKey() {
		return fieldKey;
	}

	public void setFieldKey(String fieldKey) {
		this.fieldKey = fieldKey;
	}

	public FormFieldType getFieldType() {
		return fieldType;
	}

	public void setFieldType(FormFieldType fieldType) {
		this.fieldType = fieldType;
	}

	public Boolean getRequired() {
		return required;
	}

	public void setRequired(Boolean required) {
		this.required = required;
	}

	public List<String> getOptions() {
		return options;
	}

	public void setOptions(List<String> options) {
		this.options = options;
	}

	public String getPlaceholder() {
		return placeholder;
	}

	public void setPlaceholder(String placeholder) {
		this.placeholder = placeholder;
	}

	public Integer getDisplayOrder() {
		return displayOrder;
	}

	public void setDisplayOrder(Integer displayOrder) {
		this.displayOrder = displayOrder;
	}

	public String getValidationRegex() {
		return validationRegex;
	}

	public void setValidationRegex(String validationRegex) {
		this.validationRegex = validationRegex;
	}

	public Long getEventId() {
		return eventId;
	}

	public void setEventId(Long eventId) {
		this.eventId = eventId;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

}
