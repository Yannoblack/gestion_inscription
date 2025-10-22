-- Additional indexes for performance optimization
-- Version: 3.0.0
-- Description: Add performance indexes and constraints

-- Add composite indexes for common queries
CREATE INDEX idx_applications_candidate_status ON applications(candidate_id, status);
CREATE INDEX idx_applications_status_priority ON applications(status, priority);
CREATE INDEX idx_applications_status_created_at ON applications(status, created_at);
CREATE INDEX idx_applications_status_submitted_at ON applications(status, submitted_at);

CREATE INDEX idx_documents_application_type ON documents(application_id, type);
CREATE INDEX idx_documents_type_verified ON documents(type, verified);
CREATE INDEX idx_documents_verified_uploaded_at ON documents(verified, uploaded_at);

CREATE INDEX idx_notifications_user_status ON notifications(user_id, status);
CREATE INDEX idx_notifications_type_channel ON notifications(type, channel);
CREATE INDEX idx_notifications_status_created_at ON notifications(status, created_at);

CREATE INDEX idx_audit_logs_user_action ON audit_logs(user_id, action);
CREATE INDEX idx_audit_logs_resource_type_id ON audit_logs(resource_type, resource_id);
CREATE INDEX idx_audit_logs_action_timestamp ON audit_logs(action, timestamp);

-- Add partial indexes for better performance
CREATE INDEX idx_applications_draft ON applications(candidate_id) WHERE status = 'DRAFT';
CREATE INDEX idx_applications_pending ON applications(candidate_id) WHERE status IN ('PREVALIDATED', 'IN_REVIEW');
CREATE INDEX idx_applications_completed ON applications(candidate_id) WHERE status IN ('APPROVED', 'REJECTED');

CREATE INDEX idx_documents_unverified ON documents(application_id) WHERE verified = false;
CREATE INDEX idx_documents_with_ocr ON documents(application_id) WHERE ocr_text IS NOT NULL AND ocr_text != '';

CREATE INDEX idx_notifications_pending ON notifications(user_id) WHERE status = 'PENDING';
CREATE INDEX idx_notifications_failed ON notifications(user_id) WHERE status = 'FAILED';

-- Add constraints for data integrity
ALTER TABLE users ADD CONSTRAINT chk_email_format CHECK (email ~* '^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$');
ALTER TABLE users ADD CONSTRAINT chk_phone_format CHECK (phone ~* '^\+?[1-9]\d{1,14}$');
ALTER TABLE users ADD CONSTRAINT chk_names_not_empty CHECK (first_name != '' AND last_name != '');

ALTER TABLE candidate_profiles ADD CONSTRAINT chk_birth_date_reasonable CHECK (birth_date >= '1900-01-01' AND birth_date <= CURRENT_DATE);
ALTER TABLE candidate_profiles ADD CONSTRAINT chk_gender_valid CHECK (gender IN ('MALE', 'FEMALE', 'OTHER'));

ALTER TABLE applications ADD CONSTRAINT chk_priority_range CHECK (priority >= 0 AND priority <= 10);
ALTER TABLE applications ADD CONSTRAINT chk_step_completed_range CHECK (step_completed >= 0 AND step_completed <= 10);
ALTER TABLE applications ADD CONSTRAINT chk_status_valid CHECK (status IN ('DRAFT', 'PREVALIDATED', 'IN_REVIEW', 'APPROVED', 'REJECTED'));

ALTER TABLE documents ADD CONSTRAINT chk_size_positive CHECK (size > 0);
ALTER TABLE documents ADD CONSTRAINT chk_type_valid CHECK (type IN ('DIPLOMA', 'ID_FRONT', 'ID_BACK', 'BIRTH_CERTIFICATE', 'PHOTO'));
ALTER TABLE documents ADD CONSTRAINT chk_checksum_format CHECK (checksum ~* '^[a-f0-9]{32,64}$');

ALTER TABLE notifications ADD CONSTRAINT chk_channel_valid CHECK (channel IN ('EMAIL', 'SMS', 'INAPP'));
ALTER TABLE notifications ADD CONSTRAINT chk_status_valid CHECK (status IN ('PENDING', 'SENT', 'FAILED'));

-- Add function to automatically update updated_at columns
CREATE OR REPLACE FUNCTION update_updated_at_column()
RETURNS TRIGGER AS $$
BEGIN
    NEW.updated_at = CURRENT_TIMESTAMP;
    RETURN NEW;
END;
$$ language 'plpgsql';

-- Create triggers for updated_at columns
CREATE TRIGGER update_users_updated_at BEFORE UPDATE ON users
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER update_candidate_profiles_updated_at BEFORE UPDATE ON candidate_profiles
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER update_applications_last_modified_at BEFORE UPDATE ON applications
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

-- Add function to generate unique application numbers
CREATE OR REPLACE FUNCTION generate_application_number()
RETURNS TEXT AS $$
DECLARE
    year_part TEXT;
    sequence_part TEXT;
    new_sequence BIGINT;
BEGIN
    year_part := TO_CHAR(CURRENT_DATE, 'YYYY');
    
    -- Get next sequence number for this year
    SELECT COALESCE(MAX(CAST(SUBSTRING(application_number FROM 'APP-' || year_part || '-(.*)') AS BIGINT)), 0) + 1
    INTO new_sequence
    FROM applications
    WHERE application_number LIKE 'APP-' || year_part || '-%';
    
    sequence_part := LPAD(new_sequence::TEXT, 6, '0');
    
    RETURN 'APP-' || year_part || '-' || sequence_part;
END;
$$ LANGUAGE plpgsql;

-- Add application_number column to applications table
ALTER TABLE applications ADD COLUMN application_number TEXT UNIQUE;

-- Update existing applications with generated numbers
UPDATE applications SET application_number = generate_application_number() WHERE application_number IS NULL;

-- Create index on application_number
CREATE INDEX idx_applications_number ON applications(application_number);

-- Add function to calculate application priority
CREATE OR REPLACE FUNCTION calculate_application_priority(
    p_candidate_id BIGINT,
    p_submitted_at TIMESTAMP
) RETURNS INTEGER AS $$
DECLARE
    base_priority INTEGER := 0;
    days_since_submission INTEGER;
BEGIN
    -- Base priority calculation
    IF p_submitted_at IS NOT NULL THEN
        days_since_submission := EXTRACT(DAYS FROM (CURRENT_TIMESTAMP - p_submitted_at));
        
        -- Increase priority based on days since submission
        IF days_since_submission > 30 THEN
            base_priority := 5;
        ELSIF days_since_submission > 14 THEN
            base_priority := 3;
        ELSIF days_since_submission > 7 THEN
            base_priority := 1;
        END IF;
    END IF;
    
    RETURN base_priority;
END;
$$ LANGUAGE plpgsql;

-- Add function to get application statistics by date range
CREATE OR REPLACE FUNCTION get_application_statistics_by_date_range(
    p_start_date DATE,
    p_end_date DATE
) RETURNS TABLE (
    total_applications BIGINT,
    draft_applications BIGINT,
    prevalidated_applications BIGINT,
    in_review_applications BIGINT,
    approved_applications BIGINT,
    rejected_applications BIGINT,
    completion_rate DECIMAL(5,2),
    average_processing_days DECIMAL(5,2)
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
        END as completion_rate,
        CASE 
            WHEN COUNT(*) FILTER (WHERE status IN ('APPROVED', 'REJECTED')) > 0 THEN
                AVG(EXTRACT(DAYS FROM (last_modified_at - created_at))) FILTER (WHERE status IN ('APPROVED', 'REJECTED'))
            ELSE 0
        END as average_processing_days
    FROM applications
    WHERE created_at::DATE BETWEEN p_start_date AND p_end_date;
END;
$$ LANGUAGE plpgsql;

-- Add function to get document statistics by type
CREATE OR REPLACE FUNCTION get_document_statistics_by_type()
RETURNS TABLE (
    document_type VARCHAR(50),
    total_documents BIGINT,
    verified_documents BIGINT,
    unverified_documents BIGINT,
    average_size DECIMAL(15,2),
    documents_with_ocr BIGINT
) AS $$
BEGIN
    RETURN QUERY
    SELECT 
        d.type as document_type,
        COUNT(*) as total_documents,
        COUNT(*) FILTER (WHERE d.verified = true) as verified_documents,
        COUNT(*) FILTER (WHERE d.verified = false) as unverified_documents,
        AVG(d.size) as average_size,
        COUNT(*) FILTER (WHERE d.ocr_text IS NOT NULL AND d.ocr_text != '') as documents_with_ocr
    FROM documents d
    GROUP BY d.type
    ORDER BY d.type;
END;
$$ LANGUAGE plpgsql;

-- Add function to get notification statistics by channel
CREATE OR REPLACE FUNCTION get_notification_statistics_by_channel()
RETURNS TABLE (
    channel VARCHAR(20),
    total_notifications BIGINT,
    sent_notifications BIGINT,
    failed_notifications BIGINT,
    pending_notifications BIGINT,
    success_rate DECIMAL(5,2)
) AS $$
BEGIN
    RETURN QUERY
    SELECT 
        n.channel,
        COUNT(*) as total_notifications,
        COUNT(*) FILTER (WHERE n.status = 'SENT') as sent_notifications,
        COUNT(*) FILTER (WHERE n.status = 'FAILED') as failed_notifications,
        COUNT(*) FILTER (WHERE n.status = 'PENDING') as pending_notifications,
        CASE 
            WHEN COUNT(*) > 0 THEN 
                (COUNT(*) FILTER (WHERE n.status = 'SENT')::DECIMAL / COUNT(*)::DECIMAL) * 100
            ELSE 0
        END as success_rate
    FROM notifications n
    GROUP BY n.channel
    ORDER BY n.channel;
END;
$$ LANGUAGE plpgsql;

-- Add function to clean up old audit logs
CREATE OR REPLACE FUNCTION cleanup_old_audit_logs(p_days_to_keep INTEGER DEFAULT 365)
RETURNS INTEGER AS $$
DECLARE
    deleted_count INTEGER;
BEGIN
    DELETE FROM audit_logs 
    WHERE timestamp < CURRENT_TIMESTAMP - INTERVAL '1 day' * p_days_to_keep;
    
    GET DIAGNOSTICS deleted_count = ROW_COUNT;
    
    RETURN deleted_count;
END;
$$ LANGUAGE plpgsql;

-- Add function to clean up old notifications
CREATE OR REPLACE FUNCTION cleanup_old_notifications(p_days_to_keep INTEGER DEFAULT 90)
RETURNS INTEGER AS $$
DECLARE
    deleted_count INTEGER;
BEGIN
    DELETE FROM notifications 
    WHERE created_at < CURRENT_TIMESTAMP - INTERVAL '1 day' * p_days_to_keep
    AND status IN ('SENT', 'FAILED');
    
    GET DIAGNOSTICS deleted_count = ROW_COUNT;
    
    RETURN deleted_count;
END;
$$ LANGUAGE plpgsql;

-- Add function to get system health metrics
CREATE OR REPLACE FUNCTION get_system_health_metrics()
RETURNS TABLE (
    metric_name TEXT,
    metric_value BIGINT,
    metric_description TEXT
) AS $$
BEGIN
    RETURN QUERY
    SELECT 
        'total_users'::TEXT as metric_name,
        COUNT(*)::BIGINT as metric_value,
        'Total number of users'::TEXT as metric_description
    FROM users
    UNION ALL
    SELECT 
        'active_users'::TEXT as metric_name,
        COUNT(*)::BIGINT as metric_value,
        'Number of active users'::TEXT as metric_description
    FROM users WHERE enabled = true
    UNION ALL
    SELECT 
        'total_applications'::TEXT as metric_name,
        COUNT(*)::BIGINT as metric_value,
        'Total number of applications'::TEXT as metric_description
    FROM applications
    UNION ALL
    SELECT 
        'pending_applications'::TEXT as metric_name,
        COUNT(*)::BIGINT as metric_value,
        'Number of pending applications'::TEXT as metric_description
    FROM applications WHERE status IN ('DRAFT', 'PREVALIDATED', 'IN_REVIEW')
    UNION ALL
    SELECT 
        'total_documents'::TEXT as metric_name,
        COUNT(*)::BIGINT as metric_value,
        'Total number of documents'::TEXT as metric_description
    FROM documents
    UNION ALL
    SELECT 
        'unverified_documents'::TEXT as metric_name,
        COUNT(*)::BIGINT as metric_value,
        'Number of unverified documents'::TEXT as metric_description
    FROM documents WHERE verified = false
    UNION ALL
    SELECT 
        'total_notifications'::TEXT as metric_name,
        COUNT(*)::BIGINT as metric_value,
        'Total number of notifications'::TEXT as metric_description
    FROM notifications
    UNION ALL
    SELECT 
        'pending_notifications'::TEXT as metric_name,
        COUNT(*)::BIGINT as metric_value,
        'Number of pending notifications'::TEXT as metric_description
    FROM notifications WHERE status = 'PENDING';
END;
$$ LANGUAGE plpgsql;
