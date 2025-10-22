package com.enrollment.infrastructure.persistence.application.adapter;

import com.enrollment.domain.application.model.CandidateProfile;
import com.enrollment.domain.application.port.output.CandidateProfileRepository;
import com.enrollment.infrastructure.persistence.application.entity.CandidateProfileEntity;
import com.enrollment.infrastructure.persistence.application.mapper.CandidateProfileEntityMapper;
import com.enrollment.infrastructure.persistence.application.repository.JpaCandidateProfileRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Adapter implementing CandidateProfileRepository port using JPA
 */
@Component
public class CandidateProfileRepositoryAdapter implements CandidateProfileRepository {
    
    private final JpaCandidateProfileRepository jpaRepository;
    private final CandidateProfileEntityMapper mapper;
    
    public CandidateProfileRepositoryAdapter(JpaCandidateProfileRepository jpaRepository,
                                            CandidateProfileEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }
    
    @Override
    public CandidateProfile save(CandidateProfile profile) {
        CandidateProfileEntity entity = mapper.toEntity(profile);
        CandidateProfileEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }
    
    @Override
    public Optional<CandidateProfile> findById(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }
    
    @Override
    public Optional<CandidateProfile> findByUserId(Long userId) {
        return jpaRepository.findByUserId(userId)
                .map(mapper::toDomain);
    }
    
    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}

