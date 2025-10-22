package com.enrollment.api.rest.notification;

import com.enrollment.api.rest.common.ApiResponse;
import com.enrollment.api.rest.notification.request.SendNotificationRequest;
import com.enrollment.api.rest.notification.response.NotificationResponse;
import com.enrollment.domain.notification.model.Notification;
import com.enrollment.domain.notification.port.input.*;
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
 * Contrôleur REST des Notifications
 */
@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Notifications", description = "Gestion des notifications (email, SMS, push)")
@SecurityRequirement(name = "Bearer Authentication")
public class NotificationController {
    
    private final SendNotificationUseCase sendNotificationUseCase;
    private final GetNotificationUseCase getNotificationUseCase;
    
    @Operation(
        summary = "Envoyer une notification",
        description = "Envoyer une notification à un utilisateur (email, SMS ou push)"
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Notification envoyée"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Erreur d'envoi")
    })
    @PostMapping("/envoyer")
    public ResponseEntity<ApiResponse<NotificationResponse>> sendNotification(
            @Valid @RequestBody SendNotificationRequest request) {
        log.info("Sending notification to user: {}", request.getUserId());
        
        try {
            SendNotificationUseCase.SendNotificationCommand command = 
                    new SendNotificationUseCase.SendNotificationCommand(
                            request.getUserId(),
                            request.getType(),
                            request.getChannel(),
                            request.getPayload()
                    );
            
            Notification notification = sendNotificationUseCase.execute(command);
            NotificationResponse response = NotificationResponse.from(notification);
            
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(ApiResponse.success(response, "Notification sent successfully"));
                    
        } catch (Exception e) {
            log.error("Error sending notification: {}", e.getMessage(), e);
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @Operation(
        summary = "Obtenir une notification",
        description = "Récupérer les détails d'une notification par son ID"
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Notification trouvée"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Notification non trouvée")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<NotificationResponse>> getNotification(@PathVariable Long id) {
        try {
            Notification notification = getNotificationUseCase.execute(id);
            NotificationResponse response = NotificationResponse.from(notification);
            
            return ResponseEntity.ok(ApiResponse.success(response));
            
        } catch (Exception e) {
            log.error("Error getting notification: {}", e.getMessage(), e);
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Notification not found"));
        }
    }
    
    @Operation(
        summary = "Obtenir les notifications d'un utilisateur",
        description = "Récupérer toutes les notifications d'un utilisateur spécifique"
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Notifications récupérées"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Erreur de récupération")
    })
    @GetMapping("/utilisateur/{userId}")
    public ResponseEntity<ApiResponse<List<NotificationResponse>>> getUserNotifications(
            @PathVariable Long userId) {
        try {
            List<Notification> notifications = getNotificationUseCase.getByUser(userId);
            List<NotificationResponse> responses = notifications.stream()
                    .map(NotificationResponse::from)
                    .collect(Collectors.toList());
            
            return ResponseEntity.ok(ApiResponse.success(responses));
            
        } catch (Exception e) {
            log.error("Error getting notifications: {}", e.getMessage(), e);
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error("Failed to get notifications"));
        }
    }
}

