package com.enrollment.domain.document.port.output;

/**
 * OCR (Optical Character Recognition) Port (Output)
 * Interface to be implemented by OCR adapters (Tesseract, Google Vision, etc.)
 */
public interface OcrPort {
    
    /**
     * Extract text from image or PDF
     */
    String extractText(byte[] content, String contentType);
    
    /**
     * Check if OCR is supported for this content type
     */
    boolean isSupported(String contentType);
}

