package com.enrollment.infrastructure.persistence.support.repository;

import com.enrollment.domain.support.model.Contact;
import com.enrollment.domain.support.port.output.ContactRepository;
import com.enrollment.infrastructure.persistence.support.entity.ContactEntity;
import com.enrollment.infrastructure.persistence.support.mapper.ContactMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Implémentation du repository Contact
 */
@Component
@RequiredArgsConstructor
public class ContactRepositoryImpl implements ContactRepository {
    
    private final ContactJpaRepository jpaRepository;
    private final ContactMapper mapper;
    
    @Override
    public Contact save(Contact contact) {
        ContactEntity entity = mapper.toEntity(contact);
        ContactEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }
    
    @Override
    public Optional<Contact> findById(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }
    
    @Override
    public List<Contact> findAll() {
        return jpaRepository.findAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Contact> findByStatus(String status) {
        return jpaRepository.findByStatus(status)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
    
    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}
