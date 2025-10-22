package com.enrollment.domain.document.port.input;

/**
 * Use Case: Delete a document
 */
public interface DeleteDocumentUseCase {
    
    void execute(Long documentId);
}

