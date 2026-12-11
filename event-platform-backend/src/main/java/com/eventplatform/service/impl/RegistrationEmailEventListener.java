
package com.eventplatform.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import com.eventplatform.event.RegistrationConfirmedEvent;
import com.eventplatform.service.RegistrationEmailService;

@Component

public class RegistrationEmailEventListener {

	private static final Logger log = LoggerFactory.getLogger(RegistrationEmailEventListener.class);

	private final RegistrationEmailService emailService;

	public RegistrationEmailEventListener(RegistrationEmailService emailService) {
		super();
		this.emailService = emailService;
	}

	@TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
	public void handleRegistrationConfirmed(RegistrationConfirmedEvent event) {

		try {
			emailService.sendRegistrationConfirmation(event.toEmail(), event.participantName(),
					event.registrationCode(), event.eventTitle(), event.ticketCategoryName(), event.eventDateTime(),
					event.venue());

			log.info("Registration confirmation email sent to {}", event.toEmail());

		} catch (Exception exception) {

			log.error("Failed to send registration confirmation email to {}", event.toEmail(), exception);
		}
	}
}
