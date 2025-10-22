package com.enrollment.domain.document.port.input;

import com.enrollment.domain.document.model.Document;

import java.util.List;

/**
 * Use Case: Get document(s)
 */
public interface GetDocumentUseCase {
    
    Document execute(Long documentId);
    
    List<Document> getByApplication(Long applicationId);
}

