package com.enrollment.domain.support.port.output;

import com.enrollment.domain.support.model.Contact;

import java.util.List;
import java.util.Optional;

/**
 * Repository pour la gestion des contacts de support
 */
public interface ContactRepository {
    
    /**
     * Sauvegarder un contact
     */
    Contact save(Contact contact);
    
    /**
     * Trouver un contact par ID
     */
    Optional<Contact> findById(Long id);
    
    /**
     * Récupérer tous les contacts
     */
    List<Contact> findAll();
    
    /**
     * Récupérer les contacts par statut
     */
    List<Contact> findByStatus(String status);
    
    /**
     * Supprimer un contact
     */
    void deleteById(Long id);
}
