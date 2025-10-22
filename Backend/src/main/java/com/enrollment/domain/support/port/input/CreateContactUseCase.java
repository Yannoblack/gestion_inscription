package com.enrollment.domain.support.port.input;

import com.enrollment.domain.support.model.Contact;

/**
 * Use Case pour créer un nouveau contact de support
 */
public interface CreateContactUseCase {
    
    /**
     * Commande pour créer un contact
     */
    record CreateContactCommand(
        String name,
        String email,
        String phone,
        String subject,
        String message
    ) {}
    
    /**
     * Exécuter la création d'un contact
     */
    Contact execute(CreateContactCommand command);
}
