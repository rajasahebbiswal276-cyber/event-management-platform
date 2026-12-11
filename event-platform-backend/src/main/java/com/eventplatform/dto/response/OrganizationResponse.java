package com.eventplatform.dto.response;

import java.time.LocalDateTime;

public class OrganizationResponse {
	private Long id;

	private String organizationName;

	private String email;

	private String phone;

	private String logoUrl;

	private String description;

	private LocalDateTime createdAt;

	public OrganizationResponse(Long id, String organizationName, String email, String phone, String logoUrl,
			String description, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.organizationName = organizationName;
		this.email = email;
		this.phone = phone;
		this.logoUrl = logoUrl;
		this.description = description;
		this.createdAt = createdAt;
	}

	public OrganizationResponse() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getOrganizationName() {
		return organizationName;
	}

	public void setOrganizationName(String organizationName) {
		this.organizationName = organizationName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getLogoUrl() {
		return logoUrl;
	}

	public void setLogoUrl(String logoUrl) {
		this.logoUrl = logoUrl;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

}
