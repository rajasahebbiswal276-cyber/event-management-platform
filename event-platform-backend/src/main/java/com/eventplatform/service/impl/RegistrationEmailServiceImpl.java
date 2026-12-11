
package com.eventplatform.service.impl;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.eventplatform.service.RegistrationEmailService;

@Service

public class RegistrationEmailServiceImpl implements RegistrationEmailService {

	private JavaMailSender mailSender;

	@Override
	public void sendRegistrationConfirmation(String toEmail, String participantName, String registrationCode,
			String eventTitle, String ticketCategoryName, LocalDateTime eventDateTime, String venue) {

		SimpleMailMessage message = new SimpleMailMessage();

		String formattedDate = eventDateTime.format(DateTimeFormatter.ofPattern("dd MMMM yyyy, hh:mm a"));

		message.setTo(toEmail);
		message.setSubject("Event Registration Confirmed - " + eventTitle);

		message.setText("Hello " + participantName + ",\n\n"
				+ "Your event registration has been confirmed successfully!\n\n" + "Registration Details:\n"
				+ "--------------------------------\n" + "Registration Code: " + registrationCode + "\n" + "Event: "
				+ eventTitle + "\n" + "Ticket Category: " + ticketCategoryName + "\n" + "Event Date: " + formattedDate
				+ "\n" + "Venue: " + venue + "\n" + "--------------------------------\n\n"
				+ "Please keep your registration code for future reference.\n\n" + "Thank you for registering!\n"
				+ "ABC Events Team");

		mailSender.send(message);
	}

	public JavaMailSender getMailSender() {
		return mailSender;
	}

	public void setMailSender(JavaMailSender mailSender) {
		this.mailSender = mailSender;
	}

	public RegistrationEmailServiceImpl(JavaMailSender mailSender) {
		super();
		this.mailSender = mailSender;
	}

	@Override
	public void sendCancellationEmail(String toEmail, String participantName, String registrationCode,
			String eventTitle, String ticketCategoryName) {

		SimpleMailMessage message = new SimpleMailMessage();

		message.setTo(toEmail);

		message.setSubject("Registration Cancelled - " + eventTitle);

		message.setText(
				"Hello " + participantName + ",\n\n" + "Your event registration has been cancelled successfully.\n\n"
						+ "Registration Details:\n" + "--------------------------------\n" + "Registration Code: "
						+ registrationCode + "\n" + "Event: " + eventTitle + "\n" + "Ticket Category: "
						+ ticketCategoryName + "\n" + "--------------------------------\n\n"
						+ "If you have any questions, please contact the event organizer.\n\n" + "ABC Events Team");

		mailSender.send(message);
	}

	@Override
	public void sendEventStatusChangedEmail(String toEmail, String organizationName, String eventTitle,
			String eventSlug, String newStatus) {

		SimpleMailMessage message = new SimpleMailMessage();

		message.setTo(toEmail);

		message.setSubject("Event Status Updated - " + eventTitle);

		message.setText("Hello " + organizationName + ",\n\n" + "Your event status has been updated successfully.\n\n"
				+ "Event Details:\n" + "--------------------------------\n" + "Event Title: " + eventTitle + "\n"
				+ "Event Slug: " + eventSlug + "\n" + "New Status: " + newStatus + "\n"
				+ "--------------------------------\n\n" + "Thank you for using ABC Events Platform.\n\n"
				+ "ABC Events Team");

		mailSender.send(message);
	}

}
