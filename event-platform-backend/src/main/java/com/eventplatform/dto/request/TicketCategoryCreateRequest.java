
package com.eventplatform.dto.request;

import java.time.LocalDateTime;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class TicketCategoryCreateRequest {

	@NotBlank(message = "Ticket category name is required")
	@Size(max = 100, message = "Name cannot exceed 100 characters")
	private String name;

	@Size(max = 2000, message = "Description cannot exceed 2000 characters")
	private String description;

	@NotNull(message = "Total ticket quantity is required")
	@Min(value = 1, message = "At least one ticket must be available")
	private Integer totalQuantity;

	@NotNull(message = "Registration start date is required")
	@Future(message = "Registration start date must be in the future")
	private LocalDateTime registrationStartDate;

	@NotNull(message = "Registration end date is required")
	@Future(message = "Registration end date must be in the future")
	private LocalDateTime registrationEndDate;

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

}