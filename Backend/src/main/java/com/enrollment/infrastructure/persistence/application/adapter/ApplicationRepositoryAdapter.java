package com.enrollment.infrastructure.persistence.application.adapter;

import com.enrollment.domain.application.model.Application;
import com.enrollment.domain.application.model.ApplicationStatus;
import com.enrollment.domain.application.port.output.ApplicationRepository;
import com.enrollment.infrastructure.persistence.application.entity.ApplicationEntity;
import com.enrollment.infrastructure.persistence.application.mapper.ApplicationEntityMapper;
import com.enrollment.infrastructure.persistence.application.repository.JpaApplicationRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Adapter implementing ApplicationRepository port using JPA
 */
@Component
public class ApplicationRepositoryAdapter implements ApplicationRepository {
    
    private final JpaApplicationRepository jpaRepository;
    private final ApplicationEntityMapper mapper;
    
    public ApplicationRepositoryAdapter(JpaApplicationRepository jpaRepository, 
                                       ApplicationEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }
    
    @Override
    public Application save(Application application) {
        ApplicationEntity entity = mapper.toEntity(application);
        ApplicationEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }
    
    @Override
    public Optional<Application> findById(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }
    
    @Override
    public List<Application> findByCandidateId(Long candidateId) {
        return jpaRepository.findByCandidateId(candidateId)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Application> findByStatus(ApplicationStatus status) {
        return jpaRepository.findByStatus(status)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Application> findAll() {
        return jpaRepository.findAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
    
    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}

