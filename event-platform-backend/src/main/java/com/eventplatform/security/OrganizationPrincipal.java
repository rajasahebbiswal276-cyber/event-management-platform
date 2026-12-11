
package com.eventplatform.security;

public class OrganizationPrincipal {

	private final Long organizationId;
	private final String email;

	public OrganizationPrincipal(Long organizationId, String email) {
		this.organizationId = organizationId;
		this.email = email;
	}

	public Long getOrganizationId() {
		return organizationId;
	}

	public String getEmail() {
		return email;
	}
}
