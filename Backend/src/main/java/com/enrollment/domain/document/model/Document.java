package com.enrollment.domain.document.model;

import java.time.LocalDateTime;

/**
 * Document Domain Model
 * Pure business logic without infrastructure dependencies
 */
public class Document {
    
    private Long id;
    private Long applicationId;
    private DocumentType type;
    private String filename;
    private String contentType;
    private Long size;
    private String storageUrl;
    private String checksum;
    private String ocrText;
    private Boolean verified;
    private LocalDateTime uploadedAt;
    
    public Document() {
        this.verified = false;
    }
    
    // Business Logic Methods
    public boolean isVerified() {
        return verified != null && verified;
    }
    
    public void markAsVerified() {
        if (this.ocrText == null || this.ocrText.trim().isEmpty()) {
            throw new IllegalStateException("Cannot verify document without OCR text");
        }
        this.verified = true;
    }
    
    public void markAsUnverified() {
        this.verified = false;
    }
    
    public boolean hasOcrText() {
        return ocrText != null && !ocrText.trim().isEmpty();
    }
    
    public String getFileExtension() {
        if (filename != null && filename.contains(".")) {
            return filename.substring(filename.lastIndexOf(".") + 1).toLowerCase();
        }
        return "";
    }
    
    public boolean isImage() {
        return contentType != null && contentType.startsWith("image/");
    }
    
    public boolean isPdf() {
        return contentType != null && contentType.equals("application/pdf");
    }
    
    public boolean canBeProcessedByOcr() {
        return isImage() || isPdf();
    }
    
    public void setOcrText(String ocrText) {
        this.ocrText = ocrText;
        if (ocrText != null && !ocrText.trim().isEmpty()) {
            this.verified = true;
        }
    }
    
    public boolean isSizeValid(long maxSize) {
        return size != null && size <= maxSize;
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
    
    public String getChecksum() {
        return checksum;
    }
    
    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }
    
    public String getOcrText() {
        return ocrText;
    }
    
    public Boolean getVerified() {
        return verified;
    }
    
    public void setVerified(Boolean verified) {
        this.verified = verified;
    }
    
    public LocalDateTime getUploadedAt() {
        return uploadedAt;
    }
    
    public void setUploadedAt(LocalDateTime uploadedAt) {
        this.uploadedAt = uploadedAt;
    }
}

