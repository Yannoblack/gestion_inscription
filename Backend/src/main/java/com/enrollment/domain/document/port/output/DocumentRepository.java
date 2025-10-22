package com.enrollment.domain.document.port.output;

import com.enrollment.domain.document.model.Document;

import java.util.List;
import java.util.Optional;

/**
 * Document Repository Port (Output)
 */
public interface DocumentRepository {
    
    Document save(Document document);
    
    Optional<Document> findById(Long id);
    
    List<Document> findByApplicationId(Long applicationId);
    
    Optional<Document> findByChecksum(String checksum);
    
    void deleteById(Long id);
}

