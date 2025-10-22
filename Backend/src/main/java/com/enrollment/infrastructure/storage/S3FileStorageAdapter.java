package com.enrollment.infrastructure.storage;

import com.enrollment.domain.document.port.output.FileStoragePort;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.*;

import java.net.URI;
import java.util.UUID;

/**
 * S3 File Storage Adapter
 * Stores files in Amazon S3 or compatible services (MinIO)
 */
@Component
@ConditionalOnProperty(name = "app.file-storage.type", havingValue = "s3")
public class S3FileStorageAdapter implements FileStoragePort {
    
    private final S3Client s3Client;
    private final String bucketName;
    
    public S3FileStorageAdapter(
            @Value("${app.file-storage.s3.bucket-name}") String bucketName,
            @Value("${app.file-storage.s3.region}") String region,
            @Value("${app.file-storage.s3.access-key}") String accessKey,
            @Value("${app.file-storage.s3.secret-key}") String secretKey,
            @Value("${app.file-storage.s3.endpoint:}") String endpoint) {
        
        this.bucketName = bucketName;
        
        var clientBuilder = S3Client.builder()
                .region(Region.of(region))
                .credentialsProvider(StaticCredentialsProvider.create(
                        AwsBasicCredentials.create(accessKey, secretKey)));
        
        // Support for MinIO or other S3-compatible services
        if (endpoint != null && !endpoint.isEmpty()) {
            clientBuilder.endpointOverride(URI.create(endpoint));
        }
        
        this.s3Client = clientBuilder.build();
    }
    
    @Override
    public String store(String filename, String contentType, byte[] content) {
        try {
            String key = UUID.randomUUID().toString() + "/" + filename;
            
            PutObjectRequest putRequest = PutObjectRequest.builder()
                    .bucket(bucketName)
                    .key(key)
                    .contentType(contentType)
                    .build();
            
            s3Client.putObject(putRequest, RequestBody.fromBytes(content));
            
            return key;
        } catch (Exception e) {
            throw new RuntimeException("Failed to store file in S3", e);
        }
    }
    
    @Override
    public byte[] retrieve(String storageUrl) {
        try {
            GetObjectRequest getRequest = GetObjectRequest.builder()
                    .bucket(bucketName)
                    .key(storageUrl)
                    .build();
            
            return s3Client.getObjectAsBytes(getRequest).asByteArray();
        } catch (Exception e) {
            throw new RuntimeException("Failed to retrieve file from S3", e);
        }
    }
    
    @Override
    public void delete(String storageUrl) {
        try {
            DeleteObjectRequest deleteRequest = DeleteObjectRequest.builder()
                    .bucket(bucketName)
                    .key(storageUrl)
                    .build();
            
            s3Client.deleteObject(deleteRequest);
        } catch (Exception e) {
            throw new RuntimeException("Failed to delete file from S3", e);
        }
    }
    
    @Override
    public boolean exists(String storageUrl) {
        try {
            HeadObjectRequest headRequest = HeadObjectRequest.builder()
                    .bucket(bucketName)
                    .key(storageUrl)
                    .build();
            
            s3Client.headObject(headRequest);
            return true;
        } catch (NoSuchKeyException e) {
            return false;
        } catch (Exception e) {
            throw new RuntimeException("Failed to check file existence in S3", e);
        }
    }
}

