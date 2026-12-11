
package com.eventplatform.dto.response;

import java.util.List;


public class EventStatisticsResponse {

	private Long eventId;
	private String eventTitle;

	private long totalRegistrations;
	private long confirmedRegistrations;
	private long cancelledRegistrations;

	private long totalTicketCapacity;
	private long registeredSeats;
	private long remainingSeats;

	private double registrationPercentage;

	private List<TicketCategoryStatisticsResponse> ticketCategories;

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

	public long getTotalRegistrations() {
		return totalRegistrations;
	}

	public void setTotalRegistrations(long totalRegistrations) {
		this.totalRegistrations = totalRegistrations;
	}

	public long getConfirmedRegistrations() {
		return confirmedRegistrations;
	}

	public void setConfirmedRegistrations(long confirmedRegistrations) {
		this.confirmedRegistrations = confirmedRegistrations;
	}

	public long getCancelledRegistrations() {
		return cancelledRegistrations;
	}

	public void setCancelledRegistrations(long cancelledRegistrations) {
		this.cancelledRegistrations = cancelledRegistrations;
	}

	public long getTotalTicketCapacity() {
		return totalTicketCapacity;
	}

	public void setTotalTicketCapacity(long totalTicketCapacity) {
		this.totalTicketCapacity = totalTicketCapacity;
	}

	public long getRegisteredSeats() {
		return registeredSeats;
	}

	public void setRegisteredSeats(long registeredSeats) {
		this.registeredSeats = registeredSeats;
	}

	public long getRemainingSeats() {
		return remainingSeats;
	}

	public void setRemainingSeats(long remainingSeats) {
		this.remainingSeats = remainingSeats;
	}

	public double getRegistrationPercentage() {
		return registrationPercentage;
	}

	public void setRegistrationPercentage(double registrationPercentage) {
		this.registrationPercentage = registrationPercentage;
	}

	public List<TicketCategoryStatisticsResponse> getTicketCategories() {
		return ticketCategories;
	}

	public void setTicketCategories(List<TicketCategoryStatisticsResponse> ticketCategories) {
		this.ticketCategories = ticketCategories;
	}
	
	
}
