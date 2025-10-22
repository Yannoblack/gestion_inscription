package com.enrollment.domain.document.exception;

import com.enrollment.domain.shared.exception.BadRequestException;

/**
 * Exception thrown when a document is too large
 */
public class DocumentTooLargeException extends BadRequestException {
    
    public DocumentTooLargeException(long size, long maxSize) {
        super(String.format("Document size (%d bytes) exceeds maximum allowed size (%d bytes)", size, maxSize));
    }
    
    public DocumentTooLargeException(String message) {
        super(message);
    }
}

