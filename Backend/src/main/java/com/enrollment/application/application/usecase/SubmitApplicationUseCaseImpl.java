package com.enrollment.application.application.usecase;

import com.enrollment.domain.application.exception.ApplicationNotFoundException;
import com.enrollment.domain.application.model.Application;
import com.enrollment.domain.application.port.input.SubmitApplicationUseCase;
import com.enrollment.domain.application.port.output.ApplicationRepository;
import com.enrollment.domain.notification.model.NotificationChannel;
import com.enrollment.domain.notification.model.NotificationType;
import com.enrollment.domain.notification.port.input.SendNotificationUseCase;
import com.enrollment.infrastructure.security.CustomUserDetailsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementation of Submit Application Use Case
 */
@Service
@Transactional
@Slf4j
public class SubmitApplicationUseCaseImpl implements SubmitApplicationUseCase {
    
    private final ApplicationRepository applicationRepository;
    private final SendNotificationUseCase sendNotificationUseCase;
    
    public SubmitApplicationUseCaseImpl(ApplicationRepository applicationRepository,
                                      SendNotificationUseCase sendNotificationUseCase) {
        this.applicationRepository = applicationRepository;
        this.sendNotificationUseCase = sendNotificationUseCase;
    }
    
    @Override
    public Application execute(Long applicationId) {
        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new ApplicationNotFoundException(applicationId));
        
        // Vérifier si l'utilisateur actuel est un utilisateur de test
        boolean isTestUser = isCurrentUserTestUser();
        
        if (isTestUser) {
            log.info("Submitting application {} for test user (bypassing step validation)", applicationId);
            application.submitForTesting();
        } else {
            log.info("Submitting application {} with full validation", applicationId);
            application.submit();
        }
        
        Application savedApplication = applicationRepository.save(application);
        
        // Envoyer un email de réception automatique après soumission
        sendApplicationReceiptEmail(savedApplication);
        
        return savedApplication;
    }
    
    /**
     * Vérifie si l'utilisateur actuel est un utilisateur de test
     * (email se terminant par @test.com)
     */
    private boolean isCurrentUserTestUser() {
        try {
            Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            
            if (principal instanceof CustomUserDetailsService.CustomUserPrincipal) {
                CustomUserDetailsService.CustomUserPrincipal userPrincipal = 
                    (CustomUserDetailsService.CustomUserPrincipal) principal;
                String email = userPrincipal.getEmail();
                boolean isTest = email != null && email.endsWith("@test.com");
                
                log.debug("User email: {}, isTestUser: {}", email, isTest);
                return isTest;
            }
            
            return false;
        } catch (Exception e) {
            log.warn("Could not determine if user is test user: {}", e.getMessage());
            return false;
        }
    }
    
    /**
     * Envoie un email de réception automatique après soumission de candidature
     */
    private void sendApplicationReceiptEmail(Application application) {
        try {
            // Récupérer l'email de l'utilisateur actuel
            String userEmail = getCurrentUserEmail();
            if (userEmail == null) {
                log.warn("Cannot send receipt email: user email not found");
                return;
            }
            
            // Créer le contenu de l'email de réception
            String subject = "Confirmation de réception de votre candidature";
            String body = createReceiptEmailBody(application);
            
            // Envoyer la notification
            SendNotificationUseCase.SendNotificationCommand command = 
                new SendNotificationUseCase.SendNotificationCommand(
                    application.getCandidateId(), // Utiliser l'ID du candidat
                    NotificationType.APPLICATION_SUBMITTED,
                    NotificationChannel.EMAIL,
                    String.format("{\"to\":\"%s\",\"subject\":\"%s\",\"body\":\"%s\"}", 
                                userEmail, subject, body)
                );
            
            sendNotificationUseCase.execute(command);
            log.info("Receipt email sent successfully for application {}", application.getId());
            
        } catch (Exception e) {
            log.error("Failed to send receipt email for application {}: {}", 
                     application.getId(), e.getMessage(), e);
            // Ne pas faire échouer la soumission si l'email échoue
        }
    }
    
    /**
     * Récupère l'email de l'utilisateur actuel
     */
    private String getCurrentUserEmail() {
        try {
            Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            
            if (principal instanceof CustomUserDetailsService.CustomUserPrincipal) {
                CustomUserDetailsService.CustomUserPrincipal userPrincipal = 
                    (CustomUserDetailsService.CustomUserPrincipal) principal;
                return userPrincipal.getEmail();
            }
            
            return null;
        } catch (Exception e) {
            log.warn("Could not get current user email: {}", e.getMessage());
            return null;
        }
    }
    
    /**
     * Crée le contenu de l'email de réception
     */
    private String createReceiptEmailBody(Application application) {
        return String.format(
            "Bonjour,\n\n" +
            "Nous accusons réception de votre candidature n°%d.\n\n" +
            "Votre dossier a été soumis avec succès le %s.\n\n" +
            "Nous vous tiendrons informé(e) de l'avancement de votre candidature.\n\n" +
            "Cordialement,\n" +
            "L'équipe des inscriptions",
            application.getId(),
            java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy à HH:mm"))
        );
    }
}

