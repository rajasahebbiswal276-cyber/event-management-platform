
package com.eventplatform.dto.request;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class EventCreateRequest {

	@NotBlank(message = "Event title is required")
	@Size(max = 200, message = "Title cannot exceed 200 characters")
	private String title;

	private String description;

	@Size(max = 300, message = "Venue cannot exceed 300 characters")
	private String venue;

	@NotNull(message = "Event start date and time are required")
	@Future(message = "Event start date must be in the future")
	private LocalDateTime startDateTime;

	@NotNull(message = "Event end date and time are required")
	@Future(message = "Event end date must be in the future")
	private LocalDateTime endDateTime;

	@Size(max = 500, message = "Image URL cannot exceed 500 characters")
	private String coverImageUrl;

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getVenue() {
		return venue;
	}

	public void setVenue(String venue) {
		this.venue = venue;
	}

	public LocalDateTime getStartDateTime() {
		return startDateTime;
	}

	public void setStartDateTime(LocalDateTime startDateTime) {
		this.startDateTime = startDateTime;
	}

	public LocalDateTime getEndDateTime() {
		return endDateTime;
	}

	public void setEndDateTime(LocalDateTime endDateTime) {
		this.endDateTime = endDateTime;
	}

	public String getCoverImageUrl() {
		return coverImageUrl;
	}

	public void setCoverImageUrl(String coverImageUrl) {
		this.coverImageUrl = coverImageUrl;
	}

}
