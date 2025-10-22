package com.enrollment.infrastructure.persistence.application.mapper;

import com.enrollment.domain.application.model.Application;
import com.enrollment.infrastructure.persistence.application.entity.ApplicationEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * Mapper between Application domain model and ApplicationEntity
 */
@Mapper(componentModel = "spring")
public interface ApplicationEntityMapper {
    
    ApplicationEntityMapper INSTANCE = Mappers.getMapper(ApplicationEntityMapper.class);
    
    Application toDomain(ApplicationEntity entity);
    
    ApplicationEntity toEntity(Application domain);
}

