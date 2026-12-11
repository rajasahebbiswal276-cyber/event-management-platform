package com.eventplatform.dto.response;

public class LoginResponse {
	private String token;

	private String tokenType;

	private Long organizationId;

	private String organizationName;

	private String email;

	public LoginResponse(String token, String tokenType, Long organizationId, String organizationName, String email) {
		super();
		this.token = token;
		this.tokenType = tokenType;
		this.organizationId = organizationId;
		this.organizationName = organizationName;
		this.email = email;
	}

	public LoginResponse() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public String getTokenType() {
		return tokenType;
	}

	public void setTokenType(String tokenType) {
		this.tokenType = tokenType;
	}

	public Long getOrganizationId() {
		return organizationId;
	}

	public void setOrganizationId(Long organizationId) {
		this.organizationId = organizationId;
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

}
