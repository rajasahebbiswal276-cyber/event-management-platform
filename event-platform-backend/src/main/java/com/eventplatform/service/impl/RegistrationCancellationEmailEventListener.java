
package com.eventplatform.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import com.eventplatform.event.RegistrationCancelledEvent;
import com.eventplatform.service.RegistrationEmailService;

@Component

public class RegistrationCancellationEmailEventListener {

	private static final Logger log = LoggerFactory.getLogger(RegistrationCancellationEmailEventListener.class);

	private final RegistrationEmailService emailService;

	public RegistrationCancellationEmailEventListener(RegistrationEmailService emailService) {
		super();
		this.emailService = emailService;
	}

	@TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
	public void handleRegistrationCancelled(RegistrationCancelledEvent event) {

		try {
			emailService.sendCancellationEmail(event.toEmail(), event.participantName(), event.registrationCode(),
					event.eventTitle(), event.ticketCategoryName());

			log.info("Cancellation email sent to {}", event.toEmail());

		} catch (Exception exception) {

			log.error("Failed to send cancellation email to {}", event.toEmail(), exception);
		}
	}
}
