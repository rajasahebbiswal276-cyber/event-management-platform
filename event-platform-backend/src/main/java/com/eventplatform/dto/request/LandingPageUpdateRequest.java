
package com.eventplatform.dto.request;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;



public class LandingPageUpdateRequest {

	@Size(max = 50)
	private String templateName;

	@Size(max = 200)
	private String heroTitle;

	@Size(max = 500)
	private String heroSubtitle;

	private String heroDescription;

	@Size(max = 500)
	private String bannerImageUrl;

	@Pattern(regexp = "^#[0-9a-fA-F]{6}$")
	private String primaryColor;

	@Pattern(regexp = "^#[0-9a-fA-F]{6}$")
	private String secondaryColor;

	@Pattern(regexp = "^#[0-9a-fA-F]{6}$")
	private String backgroundColor;

	@Size(max = 100)
	private String fontFamily;

	public LandingPageUpdateRequest(@Size(max = 50) String templateName, @Size(max = 200) String heroTitle,
			@Size(max = 500) String heroSubtitle, String heroDescription, @Size(max = 500) String bannerImageUrl,
			@Pattern(regexp = "^#[0-9a-fA-F]{6}$") String primaryColor,
			@Pattern(regexp = "^#[0-9a-fA-F]{6}$") String secondaryColor,
			@Pattern(regexp = "^#[0-9a-fA-F]{6}$") String backgroundColor, @Size(max = 100) String fontFamily) {
		super();
		this.templateName = templateName;
		this.heroTitle = heroTitle;
		this.heroSubtitle = heroSubtitle;
		this.heroDescription = heroDescription;
		this.bannerImageUrl = bannerImageUrl;
		this.primaryColor = primaryColor;
		this.secondaryColor = secondaryColor;
		this.backgroundColor = backgroundColor;
		this.fontFamily = fontFamily;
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
	
	
}
