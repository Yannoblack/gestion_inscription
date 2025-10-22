package com.enrollment.domain.document.port.output;

/**
 * File Storage Port (Output)
 * Interface to be implemented by storage adapters (S3, Local, etc.)
 */
public interface FileStoragePort {
    
    /**
     * Store a file and return its URL
     */
    String store(String filename, String contentType, byte[] content);
    
    /**
     * Retrieve file content
     */
    byte[] retrieve(String storageUrl);
    
    /**
     * Delete a file
     */
    void delete(String storageUrl);
    
    /**
     * Check if file exists
     */
    boolean exists(String storageUrl);
}

