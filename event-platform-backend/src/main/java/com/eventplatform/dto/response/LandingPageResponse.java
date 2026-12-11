
package com.eventplatform.dto.response;

import java.time.LocalDateTime;
import java.util.List;

public class LandingPageResponse {

	private Long id;

	private Long eventId;

	private String templateName;

	private String heroTitle;

	private String heroSubtitle;

	private String heroDescription;

	private String bannerImageUrl;

	private String primaryColor;

	private String secondaryColor;

	private String backgroundColor;

	private String fontFamily;

	private List<LandingPageSectionResponse> sections;

	private LocalDateTime createdAt;

	private LocalDateTime updatedAt;

	public LandingPageResponse() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getEventId() {
		return eventId;
	}

	public void setEventId(Long eventId) {
		this.eventId = eventId;
	}

	public String getTemplateName() {
		return templateName;
	}

	public void setTemplateName(String templateName) {
		this.templateName = templateName;
	}

	public String getHeroTitle() {
		return heroTitle;
	}

	public void setHeroTitle(String heroTitle) {
		this.heroTitle = heroTitle;
	}

	public String getHeroSubtitle() {
		return heroSubtitle;
	}

	public void setHeroSubtitle(String heroSubtitle) {
		this.heroSubtitle = heroSubtitle;
	}

	public String getHeroDescription() {
		return heroDescription;
	}

	public void setHeroDescription(String heroDescription) {
		this.heroDescription = heroDescription;
	}

	public String getBannerImageUrl() {
		return bannerImageUrl;
	}

	public void setBannerImageUrl(String bannerImageUrl) {
		this.bannerImageUrl = bannerImageUrl;
	}

	public String getPrimaryColor() {
		return primaryColor;
	}

	public void setPrimaryColor(String primaryColor) {
		this.primaryColor = primaryColor;
	}

	public String getSecondaryColor() {
		return secondaryColor;
	}

	public void setSecondaryColor(String secondaryColor) {
		this.secondaryColor = secondaryColor;
	}

	public String getBackgroundColor() {
		return backgroundColor;
	}

	public void setBackgroundColor(String backgroundColor) {
		this.backgroundColor = backgroundColor;
	}

	public String getFontFamily() {
		return fontFamily;
	}

	public void setFontFamily(String fontFamily) {
		this.fontFamily = fontFamily;
	}

	public List<LandingPageSectionResponse> getSections() {
		return sections;
	}

	public void setSections(List<LandingPageSectionResponse> sections) {
		this.sections = sections;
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
