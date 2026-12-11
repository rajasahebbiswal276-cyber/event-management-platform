
package com.eventplatform.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import com.eventplatform.event.EventStatusChangedEvent;
import com.eventplatform.service.RegistrationEmailService;

@Component
public class EventStatusEmailEventListener {

	private static final Logger log = LoggerFactory.getLogger(EventStatusEmailEventListener.class);

	private final RegistrationEmailService emailService;

	public EventStatusEmailEventListener(RegistrationEmailService emailService) {
		this.emailService = emailService;
	}

	@TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
	public void handleEventStatusChanged(EventStatusChangedEvent event) {

		try {
			emailService.sendEventStatusChangedEmail(event.toEmail(), event.organizationName(), event.eventTitle(),
					event.eventSlug(), event.newStatus());

			log.info("Event status email sent to {}", event.toEmail());

		} catch (Exception exception) {
			log.error("Failed to send event status email to {}", event.toEmail(), exception);
		}
	}
}
