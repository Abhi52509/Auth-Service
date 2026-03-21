package com.payflow.auth_service.exception;

import org.springframework.http.HttpStatus;

public class ResourceNotFoundException extends BaseException {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public ResourceNotFoundException(String message) {
        super(message, "NOT_FOUND", HttpStatus.NOT_FOUND);
    }
}
