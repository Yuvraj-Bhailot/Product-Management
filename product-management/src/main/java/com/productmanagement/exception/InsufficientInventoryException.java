package com.productmanagement.exception;

import java.util.List;

import lombok.Getter;

@Getter
public class InsufficientInventoryException extends RuntimeException{

	private final List<String> details;

	public InsufficientInventoryException(String message, List<String> details) {
		super(message);
		this.details = details;
	}
	
}
