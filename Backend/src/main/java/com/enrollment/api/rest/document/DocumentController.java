package com.enrollment.api.rest.document;

import com.enrollment.api.rest.common.ApiResponse;
import com.enrollment.api.rest.document.response.DocumentResponse;
import com.enrollment.domain.document.model.Document;
import com.enrollment.domain.document.model.DocumentType;
import com.enrollment.domain.document.port.input.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Contrôleur REST des Documents
 */
@RestController
@RequestMapping("/api/documents")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Documents", description = "Gestion des documents et pièces justificatives")
@SecurityRequirement(name = "Bearer Authentication")
public class DocumentController {
    
    private final UploadDocumentUseCase uploadDocumentUseCase;
    private final VerifyDocumentUseCase verifyDocumentUseCase;
    private final GetDocumentUseCase getDocumentUseCase;
    private final DeleteDocumentUseCase deleteDocumentUseCase;
    
    @Operation(
        summary = "Téléverser un document",
        description = "Téléverser un nouveau document pour une candidature"
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Document téléversé avec succès"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Erreur de téléversement")
    })
    @PostMapping("/televerser")
    public ResponseEntity<ApiResponse<DocumentResponse>> uploadDocument(
            @RequestParam("file") MultipartFile file,
            @RequestParam("applicationId") Long applicationId,
            @RequestParam("type") DocumentType type) {
        
        log.info("Uploading document for application: {}, type: {}", applicationId, type);
        
        try {
            UploadDocumentUseCase.UploadDocumentCommand command = 
                    new UploadDocumentUseCase.UploadDocumentCommand(
                            applicationId,
                            type,
                            file.getOriginalFilename(),
                            file.getContentType(),
                            file.getSize(),
                            file.getBytes()
                    );
            
            Document document = uploadDocumentUseCase.execute(command);
            DocumentResponse response = DocumentResponse.from(document);
            
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(ApiResponse.success(response, "Document uploaded successfully"));
                    
        } catch (IOException e) {
            log.error("Error reading file: {}", e.getMessage(), e);
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error("Failed to read file"));
        } catch (Exception e) {
            log.error("Error uploading document: {}", e.getMessage(), e);
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @Operation(
        summary = "Obtenir un document",
        description = "Récupérer les détails d'un document par son ID"
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Document trouvé"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Document non trouvé")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DocumentResponse>> getDocument(@PathVariable Long id) {
        try {
            Document document = getDocumentUseCase.execute(id);
            DocumentResponse response = DocumentResponse.from(document);
            
            return ResponseEntity.ok(ApiResponse.success(response));
            
        } catch (Exception e) {
            log.error("Error getting document: {}", e.getMessage(), e);
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Document not found"));
        }
    }
    
    @Operation(
        summary = "Obtenir les documents d'une candidature",
        description = "Récupérer tous les documents associés à une candidature"
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Documents récupérés"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Erreur de récupération")
    })
    @GetMapping("/candidature/{applicationId}")
    public ResponseEntity<ApiResponse<List<DocumentResponse>>> getDocumentsByApplication(
            @PathVariable Long applicationId) {
        try {
            List<Document> documents = getDocumentUseCase.getByApplication(applicationId);
            List<DocumentResponse> responses = documents.stream()
                    .map(DocumentResponse::from)
                    .collect(Collectors.toList());
            
            return ResponseEntity.ok(ApiResponse.success(responses));
            
        } catch (Exception e) {
            log.error("Error getting documents: {}", e.getMessage(), e);
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error("Failed to get documents"));
        }
    }
    
    @Operation(
        summary = "Vérifier un document",
        description = "Marquer un document comme vérifié"
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Document vérifié"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Erreur de vérification")
    })
    @PostMapping("/{id}/verifier")
    public ResponseEntity<ApiResponse<DocumentResponse>> verifyDocument(@PathVariable Long id) {
        try {
            Document document = verifyDocumentUseCase.execute(id);
            DocumentResponse response = DocumentResponse.from(document);
            
            return ResponseEntity.ok(ApiResponse.success(response, "Document verified successfully"));
            
        } catch (Exception e) {
            log.error("Error verifying document: {}", e.getMessage(), e);
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @Operation(
        summary = "Supprimer un document",
        description = "Supprimer définitivement un document"
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Document supprimé"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Erreur de suppression")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteDocument(@PathVariable Long id) {
        try {
            deleteDocumentUseCase.execute(id);
            
            return ResponseEntity.ok(ApiResponse.success(null, "Document deleted successfully"));
            
        } catch (Exception e) {
            log.error("Error deleting document: {}", e.getMessage(), e);
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
}

