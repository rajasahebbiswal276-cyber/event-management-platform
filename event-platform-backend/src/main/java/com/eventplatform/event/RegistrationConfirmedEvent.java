
package com.eventplatform.event;

import java.time.LocalDateTime;

public record RegistrationConfirmedEvent(String toEmail, String participantName, String registrationCode,
		String eventTitle, String ticketCategoryName, LocalDateTime eventDateTime, String venue) {
}
