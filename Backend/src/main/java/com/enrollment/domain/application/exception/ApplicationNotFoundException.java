package com.enrollment.domain.application.exception;

import com.enrollment.domain.shared.exception.NotFoundException;

/**
 * Exception thrown when an application is not found
 */
public class ApplicationNotFoundException extends NotFoundException {
    
    public ApplicationNotFoundException(Long applicationId) {
        super("Application with ID '" + applicationId + "' not found");
    }
    
    public ApplicationNotFoundException(String message) {
        super(message);
    }
}

