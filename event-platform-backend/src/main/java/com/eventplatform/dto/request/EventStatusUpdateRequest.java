
package com.eventplatform.dto.request;

import com.eventplatform.entity.EventStatus;

import jakarta.validation.constraints.NotNull;
public class EventStatusUpdateRequest {

    @NotNull(message = "Event status is required")
    private EventStatus status;

	public EventStatus getStatus() {
		return status;
	}

	public void setStatus(EventStatus status) {
		this.status = status;
	}
    
    
}

