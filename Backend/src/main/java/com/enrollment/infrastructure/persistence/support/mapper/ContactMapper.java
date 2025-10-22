package com.enrollment.infrastructure.persistence.support.mapper;

import com.enrollment.domain.support.model.Contact;
import com.enrollment.infrastructure.persistence.support.entity.ContactEntity;
import org.springframework.stereotype.Component;

/**
 * Mapper entre le domaine Contact et l'entité ContactEntity
 */
@Component
public class ContactMapper {
    
    /**
     * Convertir une entité en modèle de domaine
     */
    public Contact toDomain(ContactEntity entity) {
        if (entity == null) {
            return null;
        }
        
        return Contact.builder()
                .id(entity.getId())
                .name(entity.getName())
                .email(entity.getEmail())
                .phone(entity.getPhone())
                .subject(entity.getSubject())
                .message(entity.getMessage())
                .status(entity.getStatus())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
    
    /**
     * Convertir un modèle de domaine en entité
     */
    public ContactEntity toEntity(Contact contact) {
        if (contact == null) {
            return null;
        }
        
        return ContactEntity.builder()
                .id(contact.getId())
                .name(contact.getName())
                .email(contact.getEmail())
                .phone(contact.getPhone())
                .subject(contact.getSubject())
                .message(contact.getMessage())
                .status(contact.getStatus())
                .createdAt(contact.getCreatedAt())
                .updatedAt(contact.getUpdatedAt())
                .build();
    }
}
