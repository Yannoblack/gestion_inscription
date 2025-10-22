-- Initial database schema for enrollment backend
-- Version: 1.0.0
-- Description: Create initial tables and indexes

-- Create users table
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    phone VARCHAR(20),
    enabled BOOLEAN NOT NULL DEFAULT true,
    provider VARCHAR(50) DEFAULT 'LOCAL',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Create user_roles table
CREATE TABLE user_roles (
    user_id BIGINT NOT NULL,
    role VARCHAR(50) NOT NULL,
    PRIMARY KEY (user_id, role),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Create candidate_profiles table
CREATE TABLE candidate_profiles (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL UNIQUE,
    birth_date DATE,
    nationality VARCHAR(100),
    gender VARCHAR(20),
    address TEXT,
    emergency_contact TEXT,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Create applications table
CREATE TABLE applications (
    id BIGSERIAL PRIMARY KEY,
    candidate_id BIGINT NOT NULL,
    status VARCHAR(50) NOT NULL DEFAULT 'DRAFT',
    priority INTEGER NOT NULL DEFAULT 0,
    step_completed INTEGER NOT NULL DEFAULT 0,
    submitted_at TIMESTAMP,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_modified_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (candidate_id) REFERENCES candidate_profiles(id) ON DELETE CASCADE
);

-- Create documents table
CREATE TABLE documents (
    id BIGSERIAL PRIMARY KEY,
    application_id BIGINT NOT NULL,
    type VARCHAR(50) NOT NULL,
    filename VARCHAR(255) NOT NULL,
    content_type VARCHAR(100),
    size BIGINT,
    storage_url TEXT,
    checksum VARCHAR(64),
    ocr_text TEXT,
    verified BOOLEAN NOT NULL DEFAULT false,
    uploaded_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (application_id) REFERENCES applications(id) ON DELETE CASCADE
);

-- Create audit_logs table
CREATE TABLE audit_logs (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT,
    action VARCHAR(100) NOT NULL,
    resource_type VARCHAR(50),
    resource_id BIGINT,
    timestamp TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    details TEXT,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE SET NULL
);

-- Create notifications table
CREATE TABLE notifications (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    type VARCHAR(50) NOT NULL,
    channel VARCHAR(20) NOT NULL,
    payload TEXT,
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    sent_at TIMESTAMP,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Create indexes for performance
CREATE INDEX idx_users_email ON users(email);
CREATE INDEX idx_users_enabled ON users(enabled);
CREATE INDEX idx_users_provider ON users(provider);

CREATE INDEX idx_user_roles_user_id ON user_roles(user_id);
CREATE INDEX idx_user_roles_role ON user_roles(role);

CREATE INDEX idx_candidate_profiles_user_id ON candidate_profiles(user_id);
CREATE INDEX idx_candidate_profiles_nationality ON candidate_profiles(nationality);
CREATE INDEX idx_candidate_profiles_gender ON candidate_profiles(gender);

CREATE INDEX idx_applications_candidate_id ON applications(candidate_id);
CREATE INDEX idx_applications_status ON applications(status);
CREATE INDEX idx_applications_priority ON applications(priority);
CREATE INDEX idx_applications_submitted_at ON applications(submitted_at);
CREATE INDEX idx_applications_created_at ON applications(created_at);

CREATE INDEX idx_documents_application_id ON documents(application_id);
CREATE INDEX idx_documents_type ON documents(type);
CREATE INDEX idx_documents_checksum ON documents(checksum);
CREATE INDEX idx_documents_verified ON documents(verified);
CREATE INDEX idx_documents_uploaded_at ON documents(uploaded_at);

CREATE INDEX idx_audit_logs_user_id ON audit_logs(user_id);
CREATE INDEX idx_audit_logs_action ON audit_logs(action);
CREATE INDEX idx_audit_logs_resource_type ON audit_logs(resource_type);
CREATE INDEX idx_audit_logs_timestamp ON audit_logs(timestamp);

CREATE INDEX idx_notifications_user_id ON notifications(user_id);
CREATE INDEX idx_notifications_type ON notifications(type);
CREATE INDEX idx_notifications_channel ON notifications(channel);
CREATE INDEX idx_notifications_status ON notifications(status);
CREATE INDEX idx_notifications_created_at ON notifications(created_at);

-- Create triggers for updated_at columns
CREATE OR REPLACE FUNCTION update_updated_at_column()
RETURNS TRIGGER AS $$
BEGIN
    NEW.updated_at = CURRENT_TIMESTAMP;
    RETURN NEW;
END;
$$ language 'plpgsql';

CREATE TRIGGER update_users_updated_at BEFORE UPDATE ON users
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER update_candidate_profiles_updated_at BEFORE UPDATE ON candidate_profiles
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER update_applications_last_modified_at BEFORE UPDATE ON applications
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

-- Create function to generate application ID
CREATE OR REPLACE FUNCTION generate_application_id()
RETURNS TEXT AS $$
BEGIN
    RETURN 'APP-' || TO_CHAR(CURRENT_DATE, 'YYYY') || '-' || LPAD(nextval('application_id_seq')::TEXT, 6, '0');
END;
$$ LANGUAGE plpgsql;

-- Create sequence for application ID
CREATE SEQUENCE application_id_seq START 1;

-- Create view for application summary
CREATE VIEW application_summary AS
SELECT 
    a.id,
    a.status,
    a.priority,
    a.step_completed,
    a.submitted_at,
    a.created_at,
    a.last_modified_at,
    cp.id as candidate_id,
    u.id as user_id,
    u.email,
    u.first_name,
    u.last_name,
    u.phone,
    cp.birth_date,
    cp.nationality,
    cp.gender,
    cp.address
FROM applications a
JOIN candidate_profiles cp ON a.candidate_id = cp.id
JOIN users u ON cp.user_id = u.id;

-- Create view for document summary
CREATE VIEW document_summary AS
SELECT 
    d.id,
    d.type,
    d.filename,
    d.content_type,
    d.size,
    d.verified,
    d.uploaded_at,
    a.id as application_id,
    a.status as application_status,
    cp.id as candidate_id,
    u.id as user_id,
    u.email,
    u.first_name,
    u.last_name
FROM documents d
JOIN applications a ON d.application_id = a.id
JOIN candidate_profiles cp ON a.candidate_id = cp.id
JOIN users u ON cp.user_id = u.id;

-- Create view for notification summary
CREATE VIEW notification_summary AS
SELECT 
    n.id,
    n.type,
    n.channel,
    n.status,
    n.sent_at,
    n.created_at,
    u.id as user_id,
    u.email,
    u.first_name,
    u.last_name
FROM notifications n
JOIN users u ON n.user_id = u.id;

-- Create view for audit log summary
CREATE VIEW audit_log_summary AS
SELECT 
    al.id,
    al.action,
    al.resource_type,
    al.resource_id,
    al.timestamp,
    al.details,
    u.id as user_id,
    u.email,
    u.first_name,
    u.last_name
FROM audit_logs al
LEFT JOIN users u ON al.user_id = u.id;

-- Create function to get application statistics
CREATE OR REPLACE FUNCTION get_application_statistics()
RETURNS TABLE (
    total_applications BIGINT,
    draft_applications BIGINT,
    prevalidated_applications BIGINT,
    in_review_applications BIGINT,
    approved_applications BIGINT,
    rejected_applications BIGINT,
    completion_rate DECIMAL(5,2)
) AS $$
BEGIN
    RETURN QUERY
    SELECT 
        COUNT(*) as total_applications,
        COUNT(*) FILTER (WHERE status = 'DRAFT') as draft_applications,
        COUNT(*) FILTER (WHERE status = 'PREVALIDATED') as prevalidated_applications,
        COUNT(*) FILTER (WHERE status = 'IN_REVIEW') as in_review_applications,
        COUNT(*) FILTER (WHERE status = 'APPROVED') as approved_applications,
        COUNT(*) FILTER (WHERE status = 'REJECTED') as rejected_applications,
        CASE 
            WHEN COUNT(*) > 0 THEN 
                (COUNT(*) FILTER (WHERE status = 'APPROVED')::DECIMAL / COUNT(*)::DECIMAL) * 100
            ELSE 0
        END as completion_rate
    FROM applications;
END;
$$ LANGUAGE plpgsql;

-- Create function to get document statistics
CREATE OR REPLACE FUNCTION get_document_statistics()
RETURNS TABLE (
    total_documents BIGINT,
    verified_documents BIGINT,
    unverified_documents BIGINT,
    documents_with_ocr BIGINT,
    documents_without_ocr BIGINT,
    average_file_size DECIMAL(15,2)
) AS $$
BEGIN
    RETURN QUERY
    SELECT 
        COUNT(*) as total_documents,
        COUNT(*) FILTER (WHERE verified = true) as verified_documents,
        COUNT(*) FILTER (WHERE verified = false) as unverified_documents,
        COUNT(*) FILTER (WHERE ocr_text IS NOT NULL AND ocr_text != '') as documents_with_ocr,
        COUNT(*) FILTER (WHERE ocr_text IS NULL OR ocr_text = '') as documents_without_ocr,
        CASE 
            WHEN COUNT(*) > 0 THEN AVG(size)
            ELSE 0
        END as average_file_size
    FROM documents;
END;
$$ LANGUAGE plpgsql;

-- Create function to get notification statistics
CREATE OR REPLACE FUNCTION get_notification_statistics()
RETURNS TABLE (
    total_notifications BIGINT,
    pending_notifications BIGINT,
    sent_notifications BIGINT,
    failed_notifications BIGINT,
    success_rate DECIMAL(5,2)
) AS $$
BEGIN
    RETURN QUERY
    SELECT 
        COUNT(*) as total_notifications,
        COUNT(*) FILTER (WHERE status = 'PENDING') as pending_notifications,
        COUNT(*) FILTER (WHERE status = 'SENT') as sent_notifications,
        COUNT(*) FILTER (WHERE status = 'FAILED') as failed_notifications,
        CASE 
            WHEN COUNT(*) > 0 THEN 
                (COUNT(*) FILTER (WHERE status = 'SENT')::DECIMAL / COUNT(*)::DECIMAL) * 100
            ELSE 0
        END as success_rate
    FROM notifications;
END;
$$ LANGUAGE plpgsql;
