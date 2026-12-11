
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
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "landing_page_sections", uniqueConstraints = {
		@UniqueConstraint(name = "uk_landing_page_section_order", columnNames = { "landing_page_id",
				"display_order" }) })

public class LandingPageSection {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	// Landing page to which this section belongs
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "landing_page_id", nullable = false)
	private EventLandingPage landingPage;

	// Section name: ABOUT, SCHEDULE, SPEAKERS, etc.
	@Column(nullable = false, length = 50)
	private String sectionType;

	@Column(nullable = false, length = 150)
	private String sectionTitle;

	// Section content
	@Column(columnDefinition = "TEXT")
	private String content;

	// Optional image
	@Column(length = 500)
	private String imageUrl;

	// Controls whether section is visible publicly
	@Column(nullable = false)
	private Boolean enabled = true;

	// Controls section position
	@Column(name = "display_order", nullable = false)
	private Integer displayOrder = 0;

	@CreationTimestamp
	@Column(nullable = false, updatable = false)
	private LocalDateTime createdAt;

	@UpdateTimestamp
	@Column(nullable = false)
	private LocalDateTime updatedAt;

	public LandingPageSection(Long id, EventLandingPage landingPage, String sectionType, String sectionTitle,
			String content, String imageUrl, Boolean enabled, Integer displayOrder, LocalDateTime createdAt,
			LocalDateTime updatedAt) {
		super();
		this.id = id;
		this.landingPage = landingPage;
		this.sectionType = sectionType;
		this.sectionTitle = sectionTitle;
		this.content = content;
		this.imageUrl = imageUrl;
		this.enabled = enabled;
		this.displayOrder = displayOrder;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}

	public LandingPageSection() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public EventLandingPage getLandingPage() {
		return landingPage;
	}

	public void setLandingPage(EventLandingPage landingPage) {
		this.landingPage = landingPage;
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
