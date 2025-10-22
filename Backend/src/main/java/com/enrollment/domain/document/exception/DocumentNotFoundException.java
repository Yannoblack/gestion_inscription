package com.enrollment.domain.document.exception;

import com.enrollment.domain.shared.exception.NotFoundException;

/**
 * Exception thrown when a document is not found
 */
public class DocumentNotFoundException extends NotFoundException {
    
    public DocumentNotFoundException(Long documentId) {
        super("Document with ID '" + documentId + "' not found");
    }
    
    public DocumentNotFoundException(String message) {
        super(message);
    }
}

