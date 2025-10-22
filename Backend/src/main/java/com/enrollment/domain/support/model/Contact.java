package com.enrollment.domain.support.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Modèle de Contact pour le support technique
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Contact {
    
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
     * Marquer le contact comme traité
     */
    public void markAsProcessed() {
        this.status = "PROCESSED";
        this.updatedAt = LocalDateTime.now();
    }
    
    /**
     * Marquer le contact comme en attente
     */
    public void markAsPending() {
        this.status = "PENDING";
        this.updatedAt = LocalDateTime.now();
    }
}
