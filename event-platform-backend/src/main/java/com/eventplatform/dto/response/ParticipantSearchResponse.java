
package com.eventplatform.dto.response;

import java.util.List;

public class ParticipantSearchResponse {

	private Long eventId;
	private String eventTitle;
	private long totalParticipants;
	private List<RegistrationResponse> participants;

	public ParticipantSearchResponse() {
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

	public long getTotalParticipants() {
		return totalParticipants;
	}

	public void setTotalParticipants(long totalParticipants) {
		this.totalParticipants = totalParticipants;
	}

	public List<RegistrationResponse> getParticipants() {
		return participants;
	}

	public void setParticipants(List<RegistrationResponse> participants) {
		this.participants = participants;
	}
}
