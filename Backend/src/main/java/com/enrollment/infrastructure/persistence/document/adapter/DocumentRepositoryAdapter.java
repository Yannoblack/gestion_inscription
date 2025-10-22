package com.enrollment.infrastructure.persistence.document.adapter;

import com.enrollment.domain.document.model.Document;
import com.enrollment.domain.document.port.output.DocumentRepository;
import com.enrollment.infrastructure.persistence.document.entity.DocumentEntity;
import com.enrollment.infrastructure.persistence.document.mapper.DocumentEntityMapper;
import com.enrollment.infrastructure.persistence.document.repository.JpaDocumentRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Adapter implementing DocumentRepository port using JPA
 */
@Component
public class DocumentRepositoryAdapter implements DocumentRepository {
    
    private final JpaDocumentRepository jpaRepository;
    private final DocumentEntityMapper mapper;
    
    public DocumentRepositoryAdapter(JpaDocumentRepository jpaRepository,
                                    DocumentEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }
    
    @Override
    public Document save(Document document) {
        DocumentEntity entity = mapper.toEntity(document);
        DocumentEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }
    
    @Override
    public Optional<Document> findById(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }
    
    @Override
    public List<Document> findByApplicationId(Long applicationId) {
        return jpaRepository.findByApplicationId(applicationId)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
    
    @Override
    public Optional<Document> findByChecksum(String checksum) {
        return jpaRepository.findByChecksum(checksum)
                .map(mapper::toDomain);
    }
    
    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}

