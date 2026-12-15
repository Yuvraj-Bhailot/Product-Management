package com.productmanagement.exception;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.productmanagement.util.ApiError;

@ControllerAdvice
public class ProductManagementExceptionHandler {

	@ExceptionHandler(BadRequestException.class)
	public ResponseEntity<ApiError> handleBadRequestException(BadRequestException exception) {
		List<String> details = new ArrayList<String>();
		details.add("Bad Request");
		return buildError(HttpStatus.BAD_REQUEST, exception.getMessage(), details);
	}

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiError> handleResourceNotFoundException(ResourceNotFoundException exception) {
		List<String> details = new ArrayList<String>();
		details.add("Resource Not Found");
		return buildError(HttpStatus.NOT_FOUND, exception.getMessage(), details);
	}

	@ExceptionHandler(InsufficientInventoryException.class)
	public ResponseEntity<ApiError> handleInsufficientInventoryException(InsufficientInventoryException exception) {
		return buildError(HttpStatus.CONFLICT, exception.getMessage(), exception.getDetails());
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiError> handleMethodArgumentNotValidException(MethodArgumentNotValidException exception) {
		List<String> details = new ArrayList<String>();
		exception.getBindingResult().getFieldErrors()
				.forEach(error -> details.add(error.getField() + " " + error.getDefaultMessage()));
		return buildError(HttpStatus.BAD_REQUEST, "Validation Failed", details);
	}

	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<ApiError> handleDataIntegrityViolationException(DataIntegrityViolationException exception) {
		List<String> details = new ArrayList<String>();
		details.add("A record with the same unique value may already exist");
		return buildError(HttpStatus.CONFLICT, "Duplicate Or Invalid Data", details);
	}

	private ResponseEntity<ApiError> buildError(HttpStatus status, String message, List<String> details) {
		ApiError error = new ApiError();
		error.setStatus(status);
		error.setMessage(message);
		error.setTimestamp(LocalDateTime.now());
		error.setDetails(details);
		return ResponseEntity.status(status).body(error);
	}

}
