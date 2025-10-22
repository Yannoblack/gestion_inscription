package com.enrollment.application.document.usecase;

import com.enrollment.domain.document.exception.DocumentTooLargeException;
import com.enrollment.domain.document.exception.InvalidDocumentException;
import com.enrollment.domain.document.model.Document;
import com.enrollment.domain.document.port.input.UploadDocumentUseCase;
import com.enrollment.domain.document.port.output.DocumentRepository;
import com.enrollment.domain.document.port.output.FileStoragePort;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.MessageDigest;
import java.time.LocalDateTime;
import java.util.HexFormat;

/**
 * Implementation of Upload Document Use Case
 */
@Service
@Transactional
public class UploadDocumentUseCaseImpl implements UploadDocumentUseCase {
    
    private final DocumentRepository documentRepository;
    private final FileStoragePort fileStoragePort;
    private final long maxFileSize;
    
    public UploadDocumentUseCaseImpl(DocumentRepository documentRepository,
                                    FileStoragePort fileStoragePort,
                                    @Value("${app.upload.max-file-size:5242880}") long maxFileSize) {
        this.documentRepository = documentRepository;
        this.fileStoragePort = fileStoragePort;
        this.maxFileSize = maxFileSize;
    }
    
    @Override
    public Document execute(UploadDocumentCommand command) {
        // Validate file size
        if (!isValidSize(command.getSize())) {
            throw new DocumentTooLargeException(command.getSize(), maxFileSize);
        }
        
        // Validate content type
        if (!isValidContentType(command.getContentType())) {
            throw new InvalidDocumentException("Invalid content type: " + command.getContentType());
        }
        
        // Calculate checksum
        String checksum = calculateChecksum(command.getContent());
        
        // Check for duplicate
        if (documentRepository.findByChecksum(checksum).isPresent()) {
            throw new InvalidDocumentException("Document already exists (duplicate detected)");
        }
        
        // Store file
        String storageUrl = fileStoragePort.store(
                command.getFilename(),
                command.getContentType(),
                command.getContent()
        );
        
        // Create document
        Document document = new Document();
        document.setApplicationId(command.getApplicationId());
        document.setType(command.getType());
        document.setFilename(command.getFilename());
        document.setContentType(command.getContentType());
        document.setSize(command.getSize());
        document.setStorageUrl(storageUrl);
        document.setChecksum(checksum);
        document.setUploadedAt(LocalDateTime.now());
        
        return documentRepository.save(document);
    }
    
    private boolean isValidSize(Long size) {
        return size != null && size > 0 && size <= maxFileSize;
    }
    
    private boolean isValidContentType(String contentType) {
        return contentType != null && (
                contentType.equals("application/pdf") ||
                contentType.startsWith("image/")
        );
    }
    
    private String calculateChecksum(byte[] content) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(content);
            return HexFormat.of().formatHex(hash);
        } catch (Exception e) {
            throw new RuntimeException("Failed to calculate checksum", e);
        }
    }
}

