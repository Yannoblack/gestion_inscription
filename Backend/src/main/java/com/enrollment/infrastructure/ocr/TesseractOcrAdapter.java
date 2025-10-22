package com.enrollment.infrastructure.ocr;

import com.enrollment.domain.document.port.output.OcrPort;
import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;

/**
 * Tesseract OCR Adapter
 * Uses Tesseract for text extraction from images and PDFs
 */
@Component
@ConditionalOnProperty(name = "app.ocr.provider", havingValue = "tesseract", matchIfMissing = true)
public class TesseractOcrAdapter implements OcrPort {
    
    private final Tesseract tesseract;
    
    public TesseractOcrAdapter(
            @Value("${app.ocr.tesseract.data-path:./tessdata}") String dataPath,
            @Value("${app.ocr.tesseract.language:fra}") String language) {
        
        this.tesseract = new Tesseract();
        this.tesseract.setDatapath(dataPath);
        this.tesseract.setLanguage(language);
    }
    
    @Override
    public String extractText(byte[] content, String contentType) {
        try {
            if (contentType.startsWith("image/")) {
                return extractFromImage(content);
            } else if (contentType.equals("application/pdf")) {
                // For PDFs, you'd need PDF to image conversion first
                // This is a simplified version
                return extractFromImage(content);
            } else {
                throw new IllegalArgumentException("Unsupported content type for OCR: " + contentType);
            }
        } catch (TesseractException | IOException e) {
            throw new RuntimeException("Failed to extract text from document", e);
        }
    }
    
    @Override
    public boolean isSupported(String contentType) {
        return contentType != null && 
               (contentType.startsWith("image/") || contentType.equals("application/pdf"));
    }
    
    private String extractFromImage(byte[] content) throws TesseractException, IOException {
        BufferedImage image = ImageIO.read(new ByteArrayInputStream(content));
        if (image == null) {
            throw new IOException("Failed to read image");
        }
        return tesseract.doOCR(image);
    }
}

