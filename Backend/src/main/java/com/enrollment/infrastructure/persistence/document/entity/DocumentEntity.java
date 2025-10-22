package com.enrollment.infrastructure.persistence.document.entity;

import com.enrollment.domain.document.model.DocumentType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

/**
 * Document JPA Entity
 */
@Entity
@Table(name = "documents",
       indexes = {
           @Index(name = "idx_document_application", columnList = "applicationId"),
           @Index(name = "idx_document_type", columnList = "type"),
           @Index(name = "idx_document_checksum", columnList = "checksum"),
           @Index(name = "idx_document_verified", columnList = "verified"),
           @Index(name = "idx_document_uploaded_at", columnList = "uploadedAt")
       })
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class DocumentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long applicationId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DocumentType type;

    @Column(nullable = false, length = 255)
    private String filename;

    @Column(nullable = false, length = 100)
    private String contentType;

    @Column(nullable = false)
    private Long size;

    @Column(nullable = false, length = 500)
    private String storageUrl;

    @Column(nullable = false, length = 64)
    private String checksum;

    @Column(columnDefinition = "TEXT")
    private String ocrText;

    @Column(nullable = false)
    @Builder.Default
    private Boolean verified = false;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime uploadedAt;
}

