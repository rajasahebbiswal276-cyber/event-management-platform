
package com.eventplatform.dto.response;

import java.time.LocalDateTime;
import java.util.List;

public class PublicEventResponse {

	private Long id;

	private String title;

	private String slug;

	private String description;

	private String venue;

	private LocalDateTime startDateTime;

	private LocalDateTime endDateTime;

	private String coverImageUrl;

	private String organizationName;

	private List<TicketCategoryResponse> ticketCategories;

	public PublicEventResponse(Long id, String title, String slug, String description, String venue,
			LocalDateTime startDateTime, LocalDateTime endDateTime, String coverImageUrl, String organizationName,
			List<TicketCategoryResponse> ticketCategories) {
		super();
		this.id = id;
		this.title = title;
		this.slug = slug;
		this.description = description;
		this.venue = venue;
		this.startDateTime = startDateTime;
		this.endDateTime = endDateTime;
		this.coverImageUrl = coverImageUrl;
		this.organizationName = organizationName;
		this.ticketCategories = ticketCategories;
	}

	public PublicEventResponse() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getSlug() {
		return slug;
	}

	public void setSlug(String slug) {
		this.slug = slug;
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

	public String getOrganizationName() {
		return organizationName;
	}

	public void setOrganizationName(String organizationName) {
		this.organizationName = organizationName;
	}

	public List<TicketCategoryResponse> getTicketCategories() {
		return ticketCategories;
	}

	public void setTicketCategories(List<TicketCategoryResponse> ticketCategories) {
		this.ticketCategories = ticketCategories;
	}

}
