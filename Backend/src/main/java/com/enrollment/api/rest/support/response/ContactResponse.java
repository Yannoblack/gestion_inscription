package com.enrollment.api.rest.support.response;

import com.enrollment.domain.support.model.Contact;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * Réponse pour un contact de support
 */
@Data
@Builder
public class ContactResponse {
    
    private Long id;
    private String name;
    private String email;
    private String phone;
    private String subject;
    private String message;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    /**
     * Créer une réponse à partir d'un modèle Contact
     */
    public static ContactResponse from(Contact contact) {
        return ContactResponse.builder()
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
