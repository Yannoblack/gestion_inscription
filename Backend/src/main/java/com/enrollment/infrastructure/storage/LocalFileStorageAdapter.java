package com.enrollment.infrastructure.storage;

import com.enrollment.domain.document.port.output.FileStoragePort;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

/**
 * Local File Storage Adapter
 * Stores files in the local filesystem
 */
@Component
@ConditionalOnProperty(name = "app.file-storage.type", havingValue = "local", matchIfMissing = true)
public class LocalFileStorageAdapter implements FileStoragePort {
    
    private final Path uploadDir;
    
    public LocalFileStorageAdapter(@Value("${app.file-storage.local.upload-dir:./uploads}") String uploadDirPath) {
        this.uploadDir = Paths.get(uploadDirPath).toAbsolutePath().normalize();
        try {
            Files.createDirectories(this.uploadDir);
        } catch (IOException e) {
            throw new RuntimeException("Could not create upload directory", e);
        }
    }
    
    @Override
    public String store(String filename, String contentType, byte[] content) {
        try {
            // Generate unique filename
            String extension = getFileExtension(filename);
            String uniqueFilename = UUID.randomUUID().toString() + extension;
            
            // Store file
            Path targetLocation = uploadDir.resolve(uniqueFilename);
            Files.write(targetLocation, content);
            
            return uniqueFilename;
        } catch (IOException e) {
            throw new RuntimeException("Failed to store file", e);
        }
    }
    
    @Override
    public byte[] retrieve(String storageUrl) {
        try {
            Path filePath = uploadDir.resolve(storageUrl).normalize();
            
            if (!filePath.startsWith(uploadDir)) {
                throw new RuntimeException("Invalid file path");
            }
            
            return Files.readAllBytes(filePath);
        } catch (IOException e) {
            throw new RuntimeException("Failed to retrieve file", e);
        }
    }
    
    @Override
    public void delete(String storageUrl) {
        try {
            Path filePath = uploadDir.resolve(storageUrl).normalize();
            
            if (!filePath.startsWith(uploadDir)) {
                throw new RuntimeException("Invalid file path");
            }
            
            Files.deleteIfExists(filePath);
        } catch (IOException e) {
            throw new RuntimeException("Failed to delete file", e);
        }
    }
    
    @Override
    public boolean exists(String storageUrl) {
        Path filePath = uploadDir.resolve(storageUrl).normalize();
        return Files.exists(filePath) && filePath.startsWith(uploadDir);
    }
    
    private String getFileExtension(String filename) {
        if (filename != null && filename.contains(".")) {
            return filename.substring(filename.lastIndexOf("."));
        }
        return "";
    }
}

