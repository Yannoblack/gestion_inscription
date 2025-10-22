package com.enrollment.infrastructure.persistence.application.mapper;

import com.enrollment.domain.application.model.CandidateProfile;
import com.enrollment.infrastructure.persistence.application.entity.CandidateProfileEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * Mapper between CandidateProfile domain model and CandidateProfileEntity
 */
@Mapper(componentModel = "spring")
public interface CandidateProfileEntityMapper {
    
    CandidateProfileEntityMapper INSTANCE = Mappers.getMapper(CandidateProfileEntityMapper.class);
    
    CandidateProfile toDomain(CandidateProfileEntity entity);
    
    CandidateProfileEntity toEntity(CandidateProfile domain);
}

