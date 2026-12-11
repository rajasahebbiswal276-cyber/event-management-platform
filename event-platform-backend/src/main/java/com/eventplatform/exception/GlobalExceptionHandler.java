package com.eventplatform.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(EmailAlreadyExistsException.class)
	public ResponseEntity<Map<String, String>> handleEmailAlreadyExists(EmailAlreadyExistsException exception) {

		Map<String, String> response = new HashMap<>();

		response.put("error", "Email Already Exists");
		response.put("message", exception.getMessage());

		return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
	}

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<Map<String, String>> handleResourceNotFound(ResourceNotFoundException exception) {

		Map<String, String> response = new HashMap<>();

		response.put("error", "Resource Not Found");
		response.put("message", exception.getMessage());

		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleValidationErrors(MethodArgumentNotValidException exception) {

		Map<String, String> response = new HashMap<>();

		exception.getBindingResult().getFieldErrors()
				.forEach(error -> response.put(error.getField(), error.getDefaultMessage()));

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	}

	// Handle database constraint violations
	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<Map<String, String>> handleDatabaseError(DataIntegrityViolationException exception) {

		Map<String, String> response = new HashMap<>();

		response.put("error", "Database Constraint Violation");
		response.put("message", "The submitted data conflicts with an existing database record.");

		return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
	}

	@ExceptionHandler(InvalidCredentialsException.class)
	public ResponseEntity<Map<String, String>> handleInvalidCredentials(InvalidCredentialsException exception) {

		Map<String, String> response = new HashMap<>();

		response.put("error", "Unauthorized");
		response.put("message", exception.getMessage());

		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
	}

	@ExceptionHandler(InvalidEventDateException.class)
	public ResponseEntity<Map<String, String>> handleInvalidEventDate(InvalidEventDateException exception) {

		Map<String, String> response = new HashMap<>();

		response.put("error", "Invalid Event Date");
		response.put("message", exception.getMessage());

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	}

	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<Map<String, String>> handleIllegalArgumentException(IllegalArgumentException exception) {

		Map<String, String> response = new HashMap<>();
		response.put("message", exception.getMessage());

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	}

}
