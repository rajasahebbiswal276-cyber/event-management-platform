
package com.eventplatform.dto.response;

import java.util.List;

public class DashboardResponse {

	private long totalEvents;
	private long publishedEvents;
	private long draftEvents;
	private long totalRegistrations;

	private List<EventResponse> upcomingEvents;
	private List<EventResponse> pastEvents;
	private List<RegistrationResponse> recentRegistrations;

	public DashboardResponse() {
	}

	public long getTotalEvents() {
		return totalEvents;
	}

	public void setTotalEvents(long totalEvents) {
		this.totalEvents = totalEvents;
	}

	public long getPublishedEvents() {
		return publishedEvents;
	}

	public void setPublishedEvents(long publishedEvents) {
		this.publishedEvents = publishedEvents;
	}

	public long getDraftEvents() {
		return draftEvents;
	}

	public void setDraftEvents(long draftEvents) {
		this.draftEvents = draftEvents;
	}

	public long getTotalRegistrations() {
		return totalRegistrations;
	}

	public void setTotalRegistrations(long totalRegistrations) {
		this.totalRegistrations = totalRegistrations;
	}

	public List<EventResponse> getUpcomingEvents() {
		return upcomingEvents;
	}

	public void setUpcomingEvents(List<EventResponse> upcomingEvents) {
		this.upcomingEvents = upcomingEvents;
	}

	public List<EventResponse> getPastEvents() {
		return pastEvents;
	}

	public void setPastEvents(List<EventResponse> pastEvents) {
		this.pastEvents = pastEvents;
	}

	public List<RegistrationResponse> getRecentRegistrations() {
		return recentRegistrations;
	}

	public void setRecentRegistrations(List<RegistrationResponse> recentRegistrations) {
		this.recentRegistrations = recentRegistrations;
	}
}
