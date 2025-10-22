package com.enrollment.api.rest.document.response;

import com.enrollment.domain.document.model.Document;
import com.enrollment.domain.document.model.DocumentType;

import java.time.LocalDateTime;

/**
 * Document Response DTO
 */
public class DocumentResponse {
    
    private Long id;
    private Long applicationId;
    private DocumentType type;
    private String filename;
    private String contentType;
    private Long size;
    private String storageUrl;
    private Boolean verified;
    private Boolean hasOcrText;
    private LocalDateTime uploadedAt;
    
    public static DocumentResponse from(Document document) {
        DocumentResponse response = new DocumentResponse();
        response.setId(document.getId());
        response.setApplicationId(document.getApplicationId());
        response.setType(document.getType());
        response.setFilename(document.getFilename());
        response.setContentType(document.getContentType());
        response.setSize(document.getSize());
        response.setStorageUrl(document.getStorageUrl());
        response.setVerified(document.getVerified());
        response.setHasOcrText(document.hasOcrText());
        response.setUploadedAt(document.getUploadedAt());
        return response;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getApplicationId() {
        return applicationId;
    }
    
    public void setApplicationId(Long applicationId) {
        this.applicationId = applicationId;
    }
    
    public DocumentType getType() {
        return type;
    }
    
    public void setType(DocumentType type) {
        this.type = type;
    }
    
    public String getFilename() {
        return filename;
    }
    
    public void setFilename(String filename) {
        this.filename = filename;
    }
    
    public String getContentType() {
        return contentType;
    }
    
    public void setContentType(String contentType) {
        this.contentType = contentType;
    }
    
    public Long getSize() {
        return size;
    }
    
    public void setSize(Long size) {
        this.size = size;
    }
    
    public String getStorageUrl() {
        return storageUrl;
    }
    
    public void setStorageUrl(String storageUrl) {
        this.storageUrl = storageUrl;
    }
    
    public Boolean getVerified() {
        return verified;
    }
    
    public void setVerified(Boolean verified) {
        this.verified = verified;
    }
    
    public Boolean getHasOcrText() {
        return hasOcrText;
    }
    
    public void setHasOcrText(Boolean hasOcrText) {
        this.hasOcrText = hasOcrText;
    }
    
    public LocalDateTime getUploadedAt() {
        return uploadedAt;
    }
    
    public void setUploadedAt(LocalDateTime uploadedAt) {
        this.uploadedAt = uploadedAt;
    }
}

