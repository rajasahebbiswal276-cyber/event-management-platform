
package com.eventplatform.dto.response;

import java.time.LocalDateTime;

import com.eventplatform.entity.RegistrationStatus;

public class RegistrationResponse {

	private Long id;

	private String registrationCode;

	private String participantName;

	private String participantEmail;

	private String participantPhone;

	private RegistrationStatus status;

	private Long eventId;

	private String eventTitle;

	private Long ticketCategoryId;

	private String ticketCategoryName;

	private LocalDateTime registeredAt;

	public RegistrationResponse(Long id, String registrationCode, String participantName, String participantEmail,
			String participantPhone, RegistrationStatus status, Long eventId, String eventTitle, Long ticketCategoryId,
			String ticketCategoryName, LocalDateTime registeredAt) {
		super();
		this.id = id;
		this.registrationCode = registrationCode;
		this.participantName = participantName;
		this.participantEmail = participantEmail;
		this.participantPhone = participantPhone;
		this.status = status;
		this.eventId = eventId;
		this.eventTitle = eventTitle;
		this.ticketCategoryId = ticketCategoryId;
		this.ticketCategoryName = ticketCategoryName;
		this.registeredAt = registeredAt;
	}

	public RegistrationResponse() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getRegistrationCode() {
		return registrationCode;
	}

	public void setRegistrationCode(String registrationCode) {
		this.registrationCode = registrationCode;
	}

	public String getParticipantName() {
		return participantName;
	}

	public void setParticipantName(String participantName) {
		this.participantName = participantName;
	}

	public String getParticipantEmail() {
		return participantEmail;
	}

	public void setParticipantEmail(String participantEmail) {
		this.participantEmail = participantEmail;
	}

	public String getParticipantPhone() {
		return participantPhone;
	}

	public void setParticipantPhone(String participantPhone) {
		this.participantPhone = participantPhone;
	}

	public RegistrationStatus getStatus() {
		return status;
	}

	public void setStatus(RegistrationStatus status) {
		this.status = status;
	}

	public Long getEventId() {
		return eventId;
	}

	public void setEventId(Long eventId) {
		this.eventId = eventId;
	}

	public String getEventTitle() {
		return eventTitle;
	}

	public void setEventTitle(String eventTitle) {
		this.eventTitle = eventTitle;
	}

	public Long getTicketCategoryId() {
		return ticketCategoryId;
	}

	public void setTicketCategoryId(Long ticketCategoryId) {
		this.ticketCategoryId = ticketCategoryId;
	}

	public String getTicketCategoryName() {
		return ticketCategoryName;
	}

	public void setTicketCategoryName(String ticketCategoryName) {
		this.ticketCategoryName = ticketCategoryName;
	}

	public LocalDateTime getRegisteredAt() {
		return registeredAt;
	}

	public void setRegisteredAt(LocalDateTime registeredAt) {
		this.registeredAt = registeredAt;
	}

}
