package com.enrollment.infrastructure.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Application custom properties
 */
@Data
@Component
@ConfigurationProperties(prefix = "app")
public class AppProperties {
    
    private JwtProperties jwt = new JwtProperties();
    private OcrProperties ocr = new OcrProperties();
    private SmsProperties sms = new SmsProperties();
    private FileStorageProperties fileStorage = new FileStorageProperties();
    private CorsProperties cors = new CorsProperties();
    private UploadProperties upload = new UploadProperties();
    
    @Data
    public static class JwtProperties {
        private String secret;
        private Long expiration;
    }
    
    @Data
    public static class OcrProperties {
        private String provider;
        private TesseractProperties tesseract = new TesseractProperties();
        private GoogleVisionProperties googleVision = new GoogleVisionProperties();
        
        @Data
        public static class TesseractProperties {
            private String dataPath;
            private String language;
        }
        
        @Data
        public static class GoogleVisionProperties {
            private String credentialsPath;
            private String projectId;
        }
    }
    
    @Data
    public static class SmsProperties {
        private String provider;
        private TwilioProperties twilio = new TwilioProperties();
        
        @Data
        public static class TwilioProperties {
            private String accountSid;
            private String authToken;
            private String fromNumber;
        }
    }
    
    @Data
    public static class FileStorageProperties {
        private String type;
        private LocalProperties local = new LocalProperties();
        private S3Properties s3 = new S3Properties();
        
        @Data
        public static class LocalProperties {
            private String uploadDir;
            private Long maxFileSize;
        }
        
        @Data
        public static class S3Properties {
            private String bucketName;
            private String region;
            private String accessKey;
            private String secretKey;
            private String endpoint;
        }
    }
    
    @Data
    public static class CorsProperties {
        private String allowedOrigins;
        private String allowedMethods;
        private String allowedHeaders;
        private Boolean allowCredentials;
    }
    
    @Data
    public static class UploadProperties {
        private Long maxFileSize;
        private List<String> allowedTypes;
        private List<String> allowedExtensions;
    }
}

