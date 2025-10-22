package com.enrollment.domain.document.port.input;

import com.enrollment.domain.document.model.Document;

/**
 * Use Case: Verify a document using OCR
 */
public interface VerifyDocumentUseCase {
    
    Document execute(Long documentId);
}

