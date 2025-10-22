package com.enrollment.application.support.usecase;

import com.enrollment.domain.support.model.Contact;
import com.enrollment.domain.support.port.input.CreateContactUseCase;
import com.enrollment.domain.support.port.output.ContactRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * Implémentation du Use Case de création de contact
 */
@Service
@Transactional
@Slf4j
public class CreateContactUseCaseImpl implements CreateContactUseCase {
    
    private final ContactRepository contactRepository;
    
    public CreateContactUseCaseImpl(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }
    
    @Override
    public Contact execute(CreateContactCommand command) {
        log.info("Creating new contact from: {}", command.email());
        
        // Créer le contact
        Contact contact = Contact.builder()
                .name(command.name())
                .email(command.email())
                .phone(command.phone())
                .subject(command.subject())
                .message(command.message())
                .status("PENDING")
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
        
        // Sauvegarder
        Contact savedContact = contactRepository.save(contact);
        
        log.info("Contact created successfully with ID: {}", savedContact.getId());
        
        return savedContact;
    }
}
