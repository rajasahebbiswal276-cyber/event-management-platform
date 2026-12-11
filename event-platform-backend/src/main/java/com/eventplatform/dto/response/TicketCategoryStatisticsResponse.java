
package com.eventplatform.dto.response;

public class TicketCategoryStatisticsResponse {

	private Long ticketCategoryId;
	private String ticketCategoryName;

	private Integer totalQuantity;
	private Integer registeredCount;
	private Integer remainingQuantity;

	private double registrationPercentage;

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

	public double getRegistrationPercentage() {
		return registrationPercentage;
	}

	public void setRegistrationPercentage(double registrationPercentage) {
		this.registrationPercentage = registrationPercentage;
	}

}
