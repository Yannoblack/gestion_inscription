package com.enrollment.infrastructure.persistence.document.mapper;

import com.enrollment.domain.document.model.Document;
import com.enrollment.infrastructure.persistence.document.entity.DocumentEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * Mapper between Document domain model and DocumentEntity
 */
@Mapper(componentModel = "spring")
public interface DocumentEntityMapper {
    
    DocumentEntityMapper INSTANCE = Mappers.getMapper(DocumentEntityMapper.class);
    
    Document toDomain(DocumentEntity entity);
    
    DocumentEntity toEntity(Document domain);
}

