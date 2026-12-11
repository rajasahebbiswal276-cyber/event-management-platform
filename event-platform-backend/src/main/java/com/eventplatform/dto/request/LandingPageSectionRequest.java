
package com.eventplatform.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public class LandingPageSectionRequest {

	@NotBlank(message = "Section type is required")
	@Size(max = 50)
	private String sectionType;

	@NotBlank(message = "Section title is required")
	@Size(max = 150)
	private String sectionTitle;

	private String content;

	@Size(max = 500)
	private String imageUrl;

	@NotNull(message = "Section enabled status is required")
	private Boolean enabled = true;

	@NotNull(message = "Display order is required")
	@PositiveOrZero(message = "Display order cannot be negative")
	private Integer displayOrder = 0;

	public LandingPageSectionRequest() {
		super();
		// TODO Auto-generated constructor stub
	}

	public LandingPageSectionRequest(@NotBlank(message = "Section type is required") @Size(max = 50) String sectionType,
			@NotBlank(message = "Section title is required") @Size(max = 150) String sectionTitle, String content,
			@Size(max = 500) String imageUrl, @NotNull(message = "Section enabled status is required") Boolean enabled,
			@NotNull(message = "Display order is required") @PositiveOrZero(message = "Display order cannot be negative") Integer displayOrder) {
		super();
		this.sectionType = sectionType;
		this.sectionTitle = sectionTitle;
		this.content = content;
		this.imageUrl = imageUrl;
		this.enabled = enabled;
		this.displayOrder = displayOrder;
	}

	public String getSectionType() {
		return sectionType;
	}

	public void setSectionType(String sectionType) {
		this.sectionType = sectionType;
	}

	public String getSectionTitle() {
		return sectionTitle;
	}

	public void setSectionTitle(String sectionTitle) {
		this.sectionTitle = sectionTitle;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	public Boolean getEnabled() {
		return enabled;
	}

	public void setEnabled(Boolean enabled) {
		this.enabled = enabled;
	}

	public Integer getDisplayOrder() {
		return displayOrder;
	}

	public void setDisplayOrder(Integer displayOrder) {
		this.displayOrder = displayOrder;
	}

}
