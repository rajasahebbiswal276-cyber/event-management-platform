
package com.eventplatform.service;

import java.time.LocalDateTime;

public interface RegistrationEmailService {

	void sendRegistrationConfirmation(String toEmail, String participantName, String registrationCode,
			String eventTitle, String ticketCategoryName, LocalDateTime eventDateTime, String venue);

	void sendCancellationEmail(String toEmail, String participantName, String registrationCode, String eventTitle,
			String ticketCategoryName);

	void sendEventStatusChangedEmail(String toEmail, String organizationName, String eventTitle, String eventSlug,
			String newStatus);
}
