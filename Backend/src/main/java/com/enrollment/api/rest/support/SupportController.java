package com.enrollment.api.rest.support;

import com.enrollment.api.rest.common.ApiResponse;
import com.enrollment.api.rest.support.request.ContactRequest;
import com.enrollment.api.rest.support.response.ContactResponse;
import com.enrollment.api.rest.support.response.SupportInfoResponse;
import com.enrollment.domain.support.model.Contact;
import com.enrollment.domain.support.port.input.CreateContactUseCase;
import com.enrollment.infrastructure.config.SupportProperties;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Contrôleur REST du Support Technique
 */
@RestController
@RequestMapping("/api/support")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Support Technique", description = "Gestion du support technique et formulaire de contact")
public class SupportController {
    
    private final CreateContactUseCase createContactUseCase;
    private final SupportProperties supportProperties;
    
    @Operation(
        summary = "Obtenir les informations de support",
        description = "Récupère les informations de contact du support technique"
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Informations de support récupérées"),
    })
    @GetMapping("/info")
    public ResponseEntity<ApiResponse<SupportInfoResponse>> getSupportInfo() {
        log.info("Retrieving support information");
        
        SupportInfoResponse supportInfo = SupportInfoResponse.builder()
                .email(supportProperties.getEmail())
                .phone(supportProperties.getPhone())
                .message(supportProperties.getMessage())
                .build();
        
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success(supportInfo, "Informations de support récupérées"));
    }
    
    @Operation(
        summary = "Envoyer un message de contact",
        description = "Envoyer un message au support technique via le formulaire de contact"
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Message envoyé avec succès"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping("/contact")
    public ResponseEntity<ApiResponse<ContactResponse>> sendContactMessage(
            @Valid @RequestBody ContactRequest request) {
        log.info("Sending contact message from: {}", request.getEmail());
        
        try {
            CreateContactUseCase.CreateContactCommand command = 
                new CreateContactUseCase.CreateContactCommand(
                    request.getName(),
                    request.getEmail(),
                    request.getPhone(),
                    request.getSubject(),
                    request.getMessage()
                );
            
            Contact contact = createContactUseCase.execute(command);
            ContactResponse response = ContactResponse.from(contact);
            
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(ApiResponse.success(response, "Message envoyé avec succès. Nous vous répondrons dans les plus brefs délais."));
                    
        } catch (Exception e) {
            log.error("Error sending contact message: {}", e.getMessage(), e);
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error("Erreur lors de l'envoi du message: " + e.getMessage()));
        }
    }
}
