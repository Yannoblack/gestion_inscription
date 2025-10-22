package com.enrollment.infrastructure.persistence.document.repository;

import com.enrollment.infrastructure.persistence.document.entity.DocumentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * JPA Repository for Document Entity
 */
@Repository
public interface JpaDocumentRepository extends JpaRepository<DocumentEntity, Long> {
    
    List<DocumentEntity> findByApplicationId(Long applicationId);
    
    Optional<DocumentEntity> findByChecksum(String checksum);
}

