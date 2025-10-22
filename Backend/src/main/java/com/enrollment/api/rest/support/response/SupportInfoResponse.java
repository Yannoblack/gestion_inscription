package com.enrollment.api.rest.support.response;

import lombok.Builder;
import lombok.Data;

/**
 * Réponse contenant les informations de support technique
 */
@Data
@Builder
public class SupportInfoResponse {
    
    private String email;
    private String phone;
    private String message;
    
    /**
     * Créer une réponse avec les informations de support par défaut
     */
    public static SupportInfoResponse defaultSupportInfo() {
        return SupportInfoResponse.builder()
                .email("pategouyannic@gmail.com")
                .phone("+237678453886")
                .message("Que faire si j'ai un problème technique ? Contactez le support technique via l'adresse email fournie ou utilisez le formulaire de contact sur le site.")
                .build();
    }
}
