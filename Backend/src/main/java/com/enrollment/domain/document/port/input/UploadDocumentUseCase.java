package com.enrollment.domain.document.port.input;

import com.enrollment.domain.document.model.Document;
import com.enrollment.domain.document.model.DocumentType;

/**
 * Use Case: Upload a document
 */
public interface UploadDocumentUseCase {
    
    Document execute(UploadDocumentCommand command);
    
    class UploadDocumentCommand {
        private final Long applicationId;
        private final DocumentType type;
        private final String filename;
        private final String contentType;
        private final Long size;
        private final byte[] content;
        
        public UploadDocumentCommand(Long applicationId, DocumentType type, String filename,
                                    String contentType, Long size, byte[] content) {
            this.applicationId = applicationId;
            this.type = type;
            this.filename = filename;
            this.contentType = contentType;
            this.size = size;
            this.content = content;
        }
        
        public Long getApplicationId() {
            return applicationId;
        }
        
        public DocumentType getType() {
            return type;
        }
        
        public String getFilename() {
            return filename;
        }
        
        public String getContentType() {
            return contentType;
        }
        
        public Long getSize() {
            return size;
        }
        
        public byte[] getContent() {
            return content;
        }
    }
}

