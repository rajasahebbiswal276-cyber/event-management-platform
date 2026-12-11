package com.eventplatform.entity;



import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "event_landing_pages")

public class EventLandingPage {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	// One landing page belongs to one event
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "event_id", nullable = false, unique = true)
	private Event event;

	// Page template
	@Column(nullable = false, length = 50)
	private String templateName = "MODERN";

	// Hero section
	@Column(length = 200)
	private String heroTitle;

	@Column(length = 500)
	private String heroSubtitle;

	@Column(columnDefinition = "TEXT")
	private String heroDescription;

	@Column(length = 500)
	private String bannerImageUrl;

	// Page appearance
	@Column(length = 20)
	private String primaryColor = "#2563EB";

	@Column(length = 20)
	private String secondaryColor = "#1E293B";

	@Column(length = 20)
	private String backgroundColor = "#FFFFFF";

	@Column(length = 100)
	private String fontFamily = "Arial";

	@CreationTimestamp
	@Column(nullable = false, updatable = false)
	private LocalDateTime createdAt;

	@UpdateTimestamp
	@Column(nullable = false)
	private LocalDateTime updatedAt;

	public EventLandingPage(Long id, Event event, String templateName, String heroTitle, String heroSubtitle,
			String heroDescription, String bannerImageUrl, String primaryColor, String secondaryColor,
			String backgroundColor, String fontFamily, LocalDateTime createdAt, LocalDateTime updatedAt) {
		super();
		this.id = id;
		this.event = event;
		this.templateName = templateName;
		this.heroTitle = heroTitle;
		this.heroSubtitle = heroSubtitle;
		this.heroDescription = heroDescription;
		this.bannerImageUrl = bannerImageUrl;
		this.primaryColor = primaryColor;
		this.secondaryColor = secondaryColor;
		this.backgroundColor = backgroundColor;
		this.fontFamily = fontFamily;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}

	public EventLandingPage() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Event getEvent() {
		return event;
	}

	public void setEvent(Event event) {
		this.event = event;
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
