package com.enrollment.application.document.usecase;

import com.enrollment.domain.document.exception.DocumentNotFoundException;
import com.enrollment.domain.document.model.Document;
import com.enrollment.domain.document.port.input.DeleteDocumentUseCase;
import com.enrollment.domain.document.port.output.DocumentRepository;
import com.enrollment.domain.document.port.output.FileStoragePort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementation of Delete Document Use Case
 */
@Service
@Transactional
public class DeleteDocumentUseCaseImpl implements DeleteDocumentUseCase {
    
    private final DocumentRepository documentRepository;
    private final FileStoragePort fileStoragePort;
    
    public DeleteDocumentUseCaseImpl(DocumentRepository documentRepository,
                                    FileStoragePort fileStoragePort) {
        this.documentRepository = documentRepository;
        this.fileStoragePort = fileStoragePort;
    }
    
    @Override
    public void execute(Long documentId) {
        Document document = documentRepository.findById(documentId)
                .orElseThrow(() -> new DocumentNotFoundException(documentId));
        
        // Delete from storage
        fileStoragePort.delete(document.getStorageUrl());
        
        // Delete from database
        documentRepository.deleteById(documentId);
    }
}

