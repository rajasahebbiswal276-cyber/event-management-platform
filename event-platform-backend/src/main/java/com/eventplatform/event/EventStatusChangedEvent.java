
package com.eventplatform.event;

public record EventStatusChangedEvent(String toEmail, String organizationName, String eventTitle, String eventSlug,
		String newStatus) {
}
