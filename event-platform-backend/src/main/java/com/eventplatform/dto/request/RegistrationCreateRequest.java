
package com.eventplatform.dto.request;

import com.eventplatform.dto.request.RegistrationFieldValueRequest;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.util.List;
import jakarta.validation.Valid;

public class RegistrationCreateRequest {

	@NotBlank(message = "Participant name is required")
	@Size(max = 150, message = "Name cannot exceed 150 characters")
	private String participantName;

	@NotBlank(message = "Email address is required")
	@Email(message = "Please provide a valid email address")
	@Size(max = 150, message = "Email cannot exceed 150 characters")
	private String participantEmail;

	@Pattern(regexp = "^[0-9]{10,15}$", message = "Phone number must contain 10 to 15 digits")
	private String participantPhone;

	@NotNull(message = "Ticket category ID is required")
	private Long ticketCategoryId;

	@Valid
	private List<RegistrationFieldValueRequest> customFields;

	public String getParticipantName() {
		return participantName;
	}

	public void setParticipantName(String participantName) {
		this.participantName = participantName;
	}

	public String getParticipantEmail() {
		return participantEmail;
	}

	public void setParticipantEmail(String participantEmail) {
		this.participantEmail = participantEmail;
	}

	public String getParticipantPhone() {
		return participantPhone;
	}

	public void setParticipantPhone(String participantPhone) {
		this.participantPhone = participantPhone;
	}

	public Long getTicketCategoryId() {
		return ticketCategoryId;
	}

	public void setTicketCategoryId(Long ticketCategoryId) {
		this.ticketCategoryId = ticketCategoryId;
	}

	public List<RegistrationFieldValueRequest> getCustomFields() {
		return customFields;
	}

	public void setCustomFields(List<RegistrationFieldValueRequest> customFields) {
		this.customFields = customFields;
	}

}
