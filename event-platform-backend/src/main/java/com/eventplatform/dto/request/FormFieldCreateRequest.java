
package com.eventplatform.dto.request;

import java.util.List;

import com.eventplatform.entity.FormFieldType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class FormFieldCreateRequest {

	@NotBlank(message = "Field label is required")
	@Size(max = 150, message = "Label cannot exceed 150 characters")
	private String label;

	@NotBlank(message = "Field key is required")
	@Size(max = 100, message = "Field key cannot exceed 100 characters")
	@Pattern(regexp = "^[a-z][a-z0-9_]*$", message = "Field key must start with a lowercase letter and contain only lowercase letters, numbers, and underscores")
	private String fieldKey;

	@NotNull(message = "Field type is required")
	private FormFieldType fieldType;

	@NotNull(message = "Required status must be specified")
	private Boolean required = false;

	private List<String> options;

	@Size(max = 255, message = "Placeholder cannot exceed 255 characters")
	private String placeholder;

	@NotNull(message = "Display order is required")
	private Integer displayOrder = 0;

	@Size(max = 500, message = "Validation regex cannot exceed 500 characters")
	private String validationRegex;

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

}
