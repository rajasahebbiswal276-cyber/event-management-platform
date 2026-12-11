package com.eventplatform.event;

public record RegistrationCancelledEvent(String toEmail, String participantName, String registrationCode,
		String eventTitle, String ticketCategoryName) {
}