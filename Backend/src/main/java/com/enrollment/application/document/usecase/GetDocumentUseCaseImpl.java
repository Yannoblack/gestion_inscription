package com.enrollment.application.document.usecase;

import com.enrollment.domain.document.exception.DocumentNotFoundException;
import com.enrollment.domain.document.model.Document;
import com.enrollment.domain.document.port.input.GetDocumentUseCase;
import com.enrollment.domain.document.port.output.DocumentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implementation of Get Document Use Case
 */
@Service
@Transactional(readOnly = true)
public class GetDocumentUseCaseImpl implements GetDocumentUseCase {
    
    private final DocumentRepository documentRepository;
    
    public GetDocumentUseCaseImpl(DocumentRepository documentRepository) {
        this.documentRepository = documentRepository;
    }
    
    @Override
    public Document execute(Long documentId) {
        return documentRepository.findById(documentId)
                .orElseThrow(() -> new DocumentNotFoundException(documentId));
    }
    
    @Override
    public List<Document> getByApplication(Long applicationId) {
        return documentRepository.findByApplicationId(applicationId);
    }
}

