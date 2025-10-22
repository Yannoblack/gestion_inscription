package com.enrollment.api.rest.application;

import com.enrollment.api.rest.application.request.CreateApplicationRequest;
import com.enrollment.api.rest.application.request.UpdateStatusRequest;
import com.enrollment.api.rest.application.response.ApplicationResponse;
import com.enrollment.api.rest.common.ApiResponse;
import com.enrollment.domain.application.model.Application;
import com.enrollment.domain.application.port.input.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Contrôleur REST des Candidatures
 */
@RestController
@RequestMapping("/api/candidatures")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Candidatures", description = "Gestion des candidatures et dossiers d'inscription")
@SecurityRequirement(name = "Bearer Authentication")
public class ApplicationController {
    
    private final CreateApplicationUseCase createApplicationUseCase;
    private final SubmitApplicationUseCase submitApplicationUseCase;
    private final UpdateApplicationStatusUseCase updateApplicationStatusUseCase;
    private final GetApplicationUseCase getApplicationUseCase;
    
    @Operation(
        summary = "Créer une nouvelle candidature",
        description = "Créer une nouvelle candidature pour un candidat"
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Candidature créée avec succès"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping
    public ResponseEntity<ApiResponse<ApplicationResponse>> createApplication(
            @Valid @RequestBody CreateApplicationRequest request) {
        log.info("Creating application for candidate: {}", request.getCandidateId());
        
        try {
            CreateApplicationUseCase.CreateApplicationCommand command =
                    new CreateApplicationUseCase.CreateApplicationCommand(request.getCandidateId());
            
            Application application = createApplicationUseCase.execute(command);
            ApplicationResponse response = ApplicationResponse.from(application);
            
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(ApiResponse.success(response, "Application created successfully"));
                    
        } catch (Exception e) {
            log.error("Error creating application: {}", e.getMessage(), e);
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @Operation(
        summary = "Obtenir une candidature",
        description = "Récupérer les détails d'une candidature par son ID"
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Candidature trouvée"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Candidature non trouvée")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ApplicationResponse>> getApplication(@PathVariable Long id) {
        try {
            Application application = getApplicationUseCase.execute(id);
            ApplicationResponse response = ApplicationResponse.from(application);
            
            return ResponseEntity.ok(ApiResponse.success(response));
            
        } catch (Exception e) {
            log.error("Error getting application: {}", e.getMessage(), e);
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Application not found"));
        }
    }
    
    @Operation(
        summary = "Lister toutes les candidatures",
        description = "Obtenir la liste de toutes les candidatures"
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Liste récupérée avec succès")
    })
    @GetMapping
    public ResponseEntity<ApiResponse<List<ApplicationResponse>>> getAllApplications() {
        try {
            List<Application> applications = getApplicationUseCase.getAll();
            List<ApplicationResponse> responses = applications.stream()
                    .map(ApplicationResponse::from)
                    .collect(Collectors.toList());
            
            return ResponseEntity.ok(ApiResponse.success(responses));
            
        } catch (Exception e) {
            log.error("Error getting applications: {}", e.getMessage(), e);
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error("Failed to get applications"));
        }
    }
    
    @Operation(
        summary = "Soumettre une candidature",
        description = "Soumettre une candidature pour validation"
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Candidature soumise avec succès"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Impossible de soumettre")
    })
    @PostMapping("/{id}/soumettre")
    public ResponseEntity<ApiResponse<ApplicationResponse>> submitApplication(@PathVariable Long id) {
        try {
            Application application = submitApplicationUseCase.execute(id);
            ApplicationResponse response = ApplicationResponse.from(application);
            
            return ResponseEntity.ok(ApiResponse.success(response, "Application submitted successfully"));
            
        } catch (Exception e) {
            log.error("Error submitting application: {}", e.getMessage(), e);
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @Operation(
        summary = "Modifier le statut d'une candidature",
        description = "Mettre à jour le statut d'une candidature (approuvée, rejetée, en révision, etc.)"
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Statut mis à jour"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Statut invalide")
    })
    @PutMapping("/{id}/statut")
    public ResponseEntity<ApiResponse<ApplicationResponse>> updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody UpdateStatusRequest request) {
        try {
            UpdateApplicationStatusUseCase.UpdateStatusCommand command =
                    new UpdateApplicationStatusUseCase.UpdateStatusCommand(
                            id,
                            request.getStatus(),
                            request.getReason()
                    );
            
            Application application = updateApplicationStatusUseCase.execute(command);
            ApplicationResponse response = ApplicationResponse.from(application);
            
            return ResponseEntity.ok(ApiResponse.success(response, "Application status updated"));
            
        } catch (Exception e) {
            log.error("Error updating application status: {}", e.getMessage(), e);
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
}

