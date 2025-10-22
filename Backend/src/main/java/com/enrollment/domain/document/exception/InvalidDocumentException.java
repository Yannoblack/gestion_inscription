package com.enrollment.domain.document.exception;

import com.enrollment.domain.shared.exception.BadRequestException;

/**
 * Exception thrown when a document is invalid
 */
public class InvalidDocumentException extends BadRequestException {
    
    public InvalidDocumentException(String message) {
        super(message);
    }
    
    public InvalidDocumentException(String message, Throwable cause) {
        super(message, cause);
    }
}

