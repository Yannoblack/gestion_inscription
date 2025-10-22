package com.enrollment.application.document.usecase;

import com.enrollment.domain.document.exception.DocumentNotFoundException;
import com.enrollment.domain.document.model.Document;
import com.enrollment.domain.document.port.input.VerifyDocumentUseCase;
import com.enrollment.domain.document.port.output.DocumentRepository;
import com.enrollment.domain.document.port.output.FileStoragePort;
import com.enrollment.domain.document.port.output.OcrPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementation of Verify Document Use Case
 */
@Service
@Transactional
public class VerifyDocumentUseCaseImpl implements VerifyDocumentUseCase {
    
    private final DocumentRepository documentRepository;
    private final FileStoragePort fileStoragePort;
    private final OcrPort ocrPort;
    
    public VerifyDocumentUseCaseImpl(DocumentRepository documentRepository,
                                    FileStoragePort fileStoragePort,
                                    OcrPort ocrPort) {
        this.documentRepository = documentRepository;
        this.fileStoragePort = fileStoragePort;
        this.ocrPort = ocrPort;
    }
    
    @Override
    public Document execute(Long documentId) {
        Document document = documentRepository.findById(documentId)
                .orElseThrow(() -> new DocumentNotFoundException(documentId));
        
        // Check if document can be processed by OCR
        if (!document.canBeProcessedByOcr()) {
            throw new IllegalStateException("Document type not supported for OCR");
        }
        
        // Retrieve file content
        byte[] content = fileStoragePort.retrieve(document.getStorageUrl());
        
        // Extract text using OCR
        String ocrText = ocrPort.extractText(content, document.getContentType());
        
        // Update document with OCR text and mark as verified
        document.setOcrText(ocrText);
        
        return documentRepository.save(document);
    }
}

