package com.enrollment.infrastructure.persistence.support.repository;

import com.enrollment.infrastructure.persistence.support.entity.ContactEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository JPA pour les contacts de support
 */
@Repository
public interface ContactJpaRepository extends JpaRepository<ContactEntity, Long> {
    
    /**
     * Trouver les contacts par statut
     */
    List<ContactEntity> findByStatus(String status);
    
    /**
     * Trouver les contacts par email
     */
    List<ContactEntity> findByEmail(String email);
}
