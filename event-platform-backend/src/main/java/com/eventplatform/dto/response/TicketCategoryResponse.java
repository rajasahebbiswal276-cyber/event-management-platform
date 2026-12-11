
package com.eventplatform.dto.response;

import java.time.LocalDateTime;

public class TicketCategoryResponse {

	private Long id;

	private String name;

	private String description;

	private Integer totalQuantity;

	private Integer registeredCount;

	private Integer remainingQuantity;

	private LocalDateTime registrationStartDate;

	private LocalDateTime registrationEndDate;

	private Long eventId;

	private LocalDateTime createdAt;

	public TicketCategoryResponse(Long id, String name, String description, Integer totalQuantity,
			Integer registeredCount, Integer remainingQuantity, LocalDateTime registrationStartDate,
			LocalDateTime registrationEndDate, Long eventId, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.name = name;
		this.description = description;
		this.totalQuantity = totalQuantity;
		this.registeredCount = registeredCount;
		this.remainingQuantity = remainingQuantity;
		this.registrationStartDate = registrationStartDate;
		this.registrationEndDate = registrationEndDate;
		this.eventId = eventId;
		this.createdAt = createdAt;
	}

	public TicketCategoryResponse() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Integer getTotalQuantity() {
		return totalQuantity;
	}

	public void setTotalQuantity(Integer totalQuantity) {
		this.totalQuantity = totalQuantity;
	}

	public Integer getRegisteredCount() {
		return registeredCount;
	}

	public void setRegisteredCount(Integer registeredCount) {
		this.registeredCount = registeredCount;
	}

	public Integer getRemainingQuantity() {
		return remainingQuantity;
	}

	public void setRemainingQuantity(Integer remainingQuantity) {
		this.remainingQuantity = remainingQuantity;
	}

	public LocalDateTime getRegistrationStartDate() {
		return registrationStartDate;
	}

	public void setRegistrationStartDate(LocalDateTime registrationStartDate) {
		this.registrationStartDate = registrationStartDate;
	}

	public LocalDateTime getRegistrationEndDate() {
		return registrationEndDate;
	}

	public void setRegistrationEndDate(LocalDateTime registrationEndDate) {
		this.registrationEndDate = registrationEndDate;
	}

	public Long getEventId() {
		return eventId;
	}

	public void setEventId(Long eventId) {
		this.eventId = eventId;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

}
