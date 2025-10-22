-- Migration pour créer la table des contacts de support
CREATE TABLE contacts (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    phone VARCHAR(20),
    subject VARCHAR(200) NOT NULL,
    message VARCHAR(1000) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Index pour optimiser les requêtes
CREATE INDEX idx_contacts_status ON contacts(status);
CREATE INDEX idx_contacts_email ON contacts(email);
CREATE INDEX idx_contacts_created_at ON contacts(created_at);

-- Commentaires sur la table
COMMENT ON TABLE contacts IS 'Table des contacts de support technique';
COMMENT ON COLUMN contacts.id IS 'Identifiant unique du contact';
COMMENT ON COLUMN contacts.name IS 'Nom du contact';
COMMENT ON COLUMN contacts.email IS 'Email du contact';
COMMENT ON COLUMN contacts.phone IS 'Numéro de téléphone du contact';
COMMENT ON COLUMN contacts.subject IS 'Sujet du message';
COMMENT ON COLUMN contacts.message IS 'Contenu du message';
COMMENT ON COLUMN contacts.status IS 'Statut du contact (PENDING, PROCESSED)';
COMMENT ON COLUMN contacts.created_at IS 'Date de création';
COMMENT ON COLUMN contacts.updated_at IS 'Date de dernière modification';
