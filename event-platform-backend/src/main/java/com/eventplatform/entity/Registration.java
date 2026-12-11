
package com.eventplatform.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "registrations")

public class Registration {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, unique = true, length = 50)
	private String registrationCode;

	@Column(nullable = false, length = 150)
	private String participantName;

	@Column(nullable = false, length = 150)
	private String participantEmail;

	@Column(length = 20)
	private String participantPhone;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20)
	private RegistrationStatus status = RegistrationStatus.CONFIRMED;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "event_id", nullable = false)
	private Event event;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ticket_category_id", nullable = false)
	private TicketCategory ticketCategory;

	@Column(nullable = false, updatable = false)
	private LocalDateTime registeredAt;

	@PrePersist
	protected void onCreate() {

		if (registrationCode == null) {
			registrationCode = "REG-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
		}

		registeredAt = LocalDateTime.now();
	}

	public Registration(Long id, String registrationCode, String participantName, String participantEmail,
			String participantPhone, RegistrationStatus status, Event event, TicketCategory ticketCategory,
			LocalDateTime registeredAt) {
		super();
		this.id = id;
		this.registrationCode = registrationCode;
		this.participantName = participantName;
		this.participantEmail = participantEmail;
		this.participantPhone = participantPhone;
		this.status = status;
		this.event = event;
		this.ticketCategory = ticketCategory;
		this.registeredAt = registeredAt;
	}

	public Registration() {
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

	public Event getEvent() {
		return event;
	}

	public void setEvent(Event event) {
		this.event = event;
	}

	public TicketCategory getTicketCategory() {
		return ticketCategory;
	}

	public void setTicketCategory(TicketCategory ticketCategory) {
		this.ticketCategory = ticketCategory;
	}

	public LocalDateTime getRegisteredAt() {
		return registeredAt;
	}

	public void setRegisteredAt(LocalDateTime registeredAt) {
		this.registeredAt = registeredAt;
	}

}
