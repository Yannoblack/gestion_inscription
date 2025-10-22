-- Seed data for roles and default users
-- Version: 2.0.0
-- Description: Create default roles and admin user

-- Insert default roles
INSERT INTO user_roles (user_id, role) VALUES 
(1, 'ROLE_ADMIN'),
(1, 'ROLE_AGENT'),
(1, 'ROLE_CANDIDATE');

-- Create default admin user
INSERT INTO users (id, email, password, first_name, last_name, phone, enabled, provider, created_at, updated_at) VALUES 
(1, 'admin@enrollment.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDi', 'Admin', 'User', '+1234567890', true, 'LOCAL', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Create default agent user
INSERT INTO users (id, email, password, first_name, last_name, phone, enabled, provider, created_at, updated_at) VALUES 
(2, 'agent@enrollment.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDi', 'Agent', 'User', '+1234567891', true, 'LOCAL', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Assign roles to agent
INSERT INTO user_roles (user_id, role) VALUES 
(2, 'ROLE_AGENT'),
(2, 'ROLE_CANDIDATE');

-- Create test candidate users
INSERT INTO users (id, email, password, first_name, last_name, phone, enabled, provider, created_at, updated_at) VALUES 
(3, 'candidate1@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDi', 'John', 'Doe', '+1234567892', true, 'LOCAL', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(4, 'candidate2@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDi', 'Jane', 'Smith', '+1234567893', true, 'LOCAL', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(5, 'candidate3@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDi', 'Bob', 'Johnson', '+1234567894', true, 'LOCAL', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(6, 'candidate4@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDi', 'Alice', 'Brown', '+1234567895', true, 'LOCAL', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(7, 'candidate5@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDi', 'Charlie', 'Wilson', '+1234567896', true, 'LOCAL', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Assign candidate role to test users
INSERT INTO user_roles (user_id, role) VALUES 
(3, 'ROLE_CANDIDATE'),
(4, 'ROLE_CANDIDATE'),
(5, 'ROLE_CANDIDATE'),
(6, 'ROLE_CANDIDATE'),
(7, 'ROLE_CANDIDATE');

-- Create candidate profiles
INSERT INTO candidate_profiles (user_id, birth_date, nationality, gender, address, emergency_contact, created_at, updated_at) VALUES 
(3, '1995-03-15', 'French', 'MALE', '123 Main St, Paris, France', 'Jane Doe, +1234567890', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(4, '1998-07-22', 'American', 'FEMALE', '456 Oak Ave, New York, USA', 'John Smith, +1234567891', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(5, '1993-11-08', 'British', 'MALE', '789 Pine St, London, UK', 'Mary Johnson, +1234567892', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(6, '1996-01-14', 'German', 'FEMALE', '321 Elm St, Berlin, Germany', 'Tom Brown, +1234567893', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(7, '1994-09-30', 'Spanish', 'MALE', '654 Maple Ave, Madrid, Spain', 'Lisa Wilson, +1234567894', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Create test applications
INSERT INTO applications (candidate_id, status, priority, step_completed, submitted_at, created_at, last_modified_at) VALUES 
(1, 'DRAFT', 0, 0, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(2, 'PREVALIDATED', 1, 2, CURRENT_TIMESTAMP - INTERVAL '2 days', CURRENT_TIMESTAMP - INTERVAL '3 days', CURRENT_TIMESTAMP),
(3, 'IN_REVIEW', 2, 3, CURRENT_TIMESTAMP - INTERVAL '1 day', CURRENT_TIMESTAMP - INTERVAL '2 days', CURRENT_TIMESTAMP),
(4, 'APPROVED', 3, 4, CURRENT_TIMESTAMP - INTERVAL '5 days', CURRENT_TIMESTAMP - INTERVAL '6 days', CURRENT_TIMESTAMP),
(5, 'REJECTED', 0, 1, CURRENT_TIMESTAMP - INTERVAL '3 days', CURRENT_TIMESTAMP - INTERVAL '4 days', CURRENT_TIMESTAMP);

-- Create test documents
INSERT INTO documents (application_id, type, filename, content_type, size, storage_url, checksum, ocr_text, verified, uploaded_at) VALUES 
(1, 'DIPLOMA', 'diploma_john_doe.pdf', 'application/pdf', 1024000, 'https://storage.example.com/documents/diploma_john_doe.pdf', 'abc123def456', 'Bachelor of Computer Science', true, CURRENT_TIMESTAMP - INTERVAL '1 day'),
(1, 'ID_FRONT', 'id_front_john_doe.jpg', 'image/jpeg', 512000, 'https://storage.example.com/documents/id_front_john_doe.jpg', 'def456ghi789', 'John Doe\n123 Main St\nParis, France', true, CURRENT_TIMESTAMP - INTERVAL '1 day'),
(1, 'ID_BACK', 'id_back_john_doe.jpg', 'image/jpeg', 498000, 'https://storage.example.com/documents/id_back_john_doe.jpg', 'ghi789jkl012', 'Issued: 2020-01-15\nExpires: 2030-01-15', true, CURRENT_TIMESTAMP - INTERVAL '1 day'),
(1, 'BIRTH_CERTIFICATE', 'birth_cert_john_doe.pdf', 'application/pdf', 756000, 'https://storage.example.com/documents/birth_cert_john_doe.pdf', 'jkl012mno345', 'Birth Certificate\nJohn Doe\nBorn: 1995-03-15', true, CURRENT_TIMESTAMP - INTERVAL '1 day'),
(1, 'PHOTO', 'photo_john_doe.jpg', 'image/jpeg', 234000, 'https://storage.example.com/documents/photo_john_doe.jpg', 'mno345pqr678', '', false, CURRENT_TIMESTAMP - INTERVAL '1 day'),

(2, 'DIPLOMA', 'diploma_jane_smith.pdf', 'application/pdf', 1156000, 'https://storage.example.com/documents/diploma_jane_smith.pdf', 'pqr678stu901', 'Master of Business Administration', true, CURRENT_TIMESTAMP - INTERVAL '2 days'),
(2, 'ID_FRONT', 'id_front_jane_smith.jpg', 'image/jpeg', 523000, 'https://storage.example.com/documents/id_front_jane_smith.jpg', 'stu901vwx234', 'Jane Smith\n456 Oak Ave\nNew York, USA', true, CURRENT_TIMESTAMP - INTERVAL '2 days'),
(2, 'ID_BACK', 'id_back_jane_smith.jpg', 'image/jpeg', 501000, 'https://storage.example.com/documents/id_back_jane_smith.jpg', 'vwx234yza567', 'Issued: 2019-06-10\nExpires: 2029-06-10', true, CURRENT_TIMESTAMP - INTERVAL '2 days'),
(2, 'BIRTH_CERTIFICATE', 'birth_cert_jane_smith.pdf', 'application/pdf', 823000, 'https://storage.example.com/documents/birth_cert_jane_smith.pdf', 'yza567bcd890', 'Birth Certificate\nJane Smith\nBorn: 1998-07-22', true, CURRENT_TIMESTAMP - INTERVAL '2 days'),
(2, 'PHOTO', 'photo_jane_smith.jpg', 'image/jpeg', 267000, 'https://storage.example.com/documents/photo_jane_smith.jpg', 'bcd890efg123', '', false, CURRENT_TIMESTAMP - INTERVAL '2 days'),

(3, 'DIPLOMA', 'diploma_bob_johnson.pdf', 'application/pdf', 987000, 'https://storage.example.com/documents/diploma_bob_johnson.pdf', 'efg123hij456', 'Bachelor of Engineering', true, CURRENT_TIMESTAMP - INTERVAL '1 day'),
(3, 'ID_FRONT', 'id_front_bob_johnson.jpg', 'image/jpeg', 489000, 'https://storage.example.com/documents/id_front_bob_johnson.jpg', 'hij456klm789', 'Bob Johnson\n789 Pine St\nLondon, UK', true, CURRENT_TIMESTAMP - INTERVAL '1 day'),
(3, 'ID_BACK', 'id_back_bob_johnson.jpg', 'image/jpeg', 476000, 'https://storage.example.com/documents/id_back_bob_johnson.jpg', 'klm789nop012', 'Issued: 2021-03-20\nExpires: 2031-03-20', true, CURRENT_TIMESTAMP - INTERVAL '1 day'),
(3, 'BIRTH_CERTIFICATE', 'birth_cert_bob_johnson.pdf', 'application/pdf', 692000, 'https://storage.example.com/documents/birth_cert_bob_johnson.pdf', 'nop012qrs345', 'Birth Certificate\nBob Johnson\nBorn: 1993-11-08', true, CURRENT_TIMESTAMP - INTERVAL '1 day'),
(3, 'PHOTO', 'photo_bob_johnson.jpg', 'image/jpeg', 198000, 'https://storage.example.com/documents/photo_bob_johnson.jpg', 'qrs345tuv678', '', false, CURRENT_TIMESTAMP - INTERVAL '1 day'),

(4, 'DIPLOMA', 'diploma_alice_brown.pdf', 'application/pdf', 1345000, 'https://storage.example.com/documents/diploma_alice_brown.pdf', 'tuv678wxy901', 'Master of Science', true, CURRENT_TIMESTAMP - INTERVAL '5 days'),
(4, 'ID_FRONT', 'id_front_alice_brown.jpg', 'image/jpeg', 534000, 'https://storage.example.com/documents/id_front_alice_brown.jpg', 'wxy901zab234', 'Alice Brown\n321 Elm St\nBerlin, Germany', true, CURRENT_TIMESTAMP - INTERVAL '5 days'),
(4, 'ID_BACK', 'id_back_alice_brown.jpg', 'image/jpeg', 512000, 'https://storage.example.com/documents/id_back_alice_brown.jpg', 'zab234cde567', 'Issued: 2020-09-15\nExpires: 2030-09-15', true, CURRENT_TIMESTAMP - INTERVAL '5 days'),
(4, 'BIRTH_CERTIFICATE', 'birth_cert_alice_brown.pdf', 'application/pdf', 891000, 'https://storage.example.com/documents/birth_cert_alice_brown.pdf', 'cde567fgh890', 'Birth Certificate\nAlice Brown\nBorn: 1996-01-14', true, CURRENT_TIMESTAMP - INTERVAL '5 days'),
(4, 'PHOTO', 'photo_alice_brown.jpg', 'image/jpeg', 245000, 'https://storage.example.com/documents/photo_alice_brown.jpg', 'fgh890ijk123', '', false, CURRENT_TIMESTAMP - INTERVAL '5 days'),

(5, 'DIPLOMA', 'diploma_charlie_wilson.pdf', 'application/pdf', 1123000, 'https://storage.example.com/documents/diploma_charlie_wilson.pdf', 'ijk123lmn456', 'Bachelor of Arts', false, CURRENT_TIMESTAMP - INTERVAL '3 days'),
(5, 'ID_FRONT', 'id_front_charlie_wilson.jpg', 'image/jpeg', 467000, 'https://storage.example.com/documents/id_front_charlie_wilson.jpg', 'lmn456opq789', 'Charlie Wilson\n654 Maple Ave\nMadrid, Spain', false, CURRENT_TIMESTAMP - INTERVAL '3 days'),
(5, 'ID_BACK', 'id_back_charlie_wilson.jpg', 'image/jpeg', 453000, 'https://storage.example.com/documents/id_back_charlie_wilson.jpg', 'opq789rst012', 'Issued: 2022-01-10\nExpires: 2032-01-10', false, CURRENT_TIMESTAMP - INTERVAL '3 days'),
(5, 'BIRTH_CERTIFICATE', 'birth_cert_charlie_wilson.pdf', 'application/pdf', 734000, 'https://storage.example.com/documents/birth_cert_charlie_wilson.pdf', 'rst012uvw345', 'Birth Certificate\nCharlie Wilson\nBorn: 1994-09-30', false, CURRENT_TIMESTAMP - INTERVAL '3 days'),
(5, 'PHOTO', 'photo_charlie_wilson.jpg', 'image/jpeg', 189000, 'https://storage.example.com/documents/photo_charlie_wilson.jpg', 'uvw345xyz678', '', false, CURRENT_TIMESTAMP - INTERVAL '3 days');

-- Create test notifications
INSERT INTO notifications (user_id, type, channel, payload, status, sent_at, created_at) VALUES 
(3, 'WELCOME', 'EMAIL', '{"subject": "Welcome to Enrollment System", "message": "Welcome John! Your account has been created successfully."}', 'SENT', CURRENT_TIMESTAMP - INTERVAL '1 day', CURRENT_TIMESTAMP - INTERVAL '1 day'),
(3, 'APPLICATION_SUBMITTED', 'EMAIL', '{"subject": "Application Submitted", "message": "Your application has been submitted and is under review."}', 'SENT', CURRENT_TIMESTAMP - INTERVAL '1 day', CURRENT_TIMESTAMP - INTERVAL '1 day'),
(3, 'DOCUMENT_UPLOADED', 'INAPP', '{"title": "Document Uploaded", "message": "Your diploma has been uploaded successfully."}', 'SENT', CURRENT_TIMESTAMP - INTERVAL '1 day', CURRENT_TIMESTAMP - INTERVAL '1 day'),
(4, 'WELCOME', 'EMAIL', '{"subject": "Welcome to Enrollment System", "message": "Welcome Jane! Your account has been created successfully."}', 'SENT', CURRENT_TIMESTAMP - INTERVAL '2 days', CURRENT_TIMESTAMP - INTERVAL '2 days'),
(4, 'APPLICATION_APPROVED', 'EMAIL', '{"subject": "Application Approved", "message": "Congratulations! Your application has been approved."}', 'SENT', CURRENT_TIMESTAMP - INTERVAL '1 day', CURRENT_TIMESTAMP - INTERVAL '1 day'),
(4, 'DOCUMENT_VERIFIED', 'INAPP', '{"title": "Document Verified", "message": "Your ID document has been verified."}', 'SENT', CURRENT_TIMESTAMP - INTERVAL '1 day', CURRENT_TIMESTAMP - INTERVAL '1 day'),
(5, 'WELCOME', 'EMAIL', '{"subject": "Welcome to Enrollment System", "message": "Welcome Bob! Your account has been created successfully."}', 'SENT', CURRENT_TIMESTAMP - INTERVAL '1 day', CURRENT_TIMESTAMP - INTERVAL '1 day'),
(5, 'APPLICATION_IN_REVIEW', 'EMAIL', '{"subject": "Application Under Review", "message": "Your application is currently under review."}', 'SENT', CURRENT_TIMESTAMP - INTERVAL '1 day', CURRENT_TIMESTAMP - INTERVAL '1 day'),
(5, 'DOCUMENT_NEEDS_ATTENTION', 'INAPP', '{"title": "Document Needs Attention", "message": "Your birth certificate needs to be re-uploaded."}', 'PENDING', NULL, CURRENT_TIMESTAMP - INTERVAL '1 day'),
(6, 'WELCOME', 'EMAIL', '{"subject": "Welcome to Enrollment System", "message": "Welcome Alice! Your account has been created successfully."}', 'SENT', CURRENT_TIMESTAMP - INTERVAL '5 days', CURRENT_TIMESTAMP - INTERVAL '5 days'),
(6, 'APPLICATION_APPROVED', 'EMAIL', '{"subject": "Application Approved", "message": "Congratulations! Your application has been approved."}', 'SENT', CURRENT_TIMESTAMP - INTERVAL '1 day', CURRENT_TIMESTAMP - INTERVAL '1 day'),
(6, 'DOCUMENT_VERIFIED', 'INAPP', '{"title": "Document Verified", "message": "All your documents have been verified."}', 'SENT', CURRENT_TIMESTAMP - INTERVAL '1 day', CURRENT_TIMESTAMP - INTERVAL '1 day'),
(7, 'WELCOME', 'EMAIL', '{"subject": "Welcome to Enrollment System", "message": "Welcome Charlie! Your account has been created successfully."}', 'SENT', CURRENT_TIMESTAMP - INTERVAL '3 days', CURRENT_TIMESTAMP - INTERVAL '3 days'),
(7, 'APPLICATION_REJECTED', 'EMAIL', '{"subject": "Application Rejected", "message": "Your application has been rejected. Please review the requirements."}', 'SENT', CURRENT_TIMESTAMP - INTERVAL '1 day', CURRENT_TIMESTAMP - INTERVAL '1 day'),
(7, 'DOCUMENT_REJECTED', 'INAPP', '{"title": "Document Rejected", "message": "Your diploma document has been rejected. Please upload a clear copy."}', 'PENDING', NULL, CURRENT_TIMESTAMP - INTERVAL '1 day');

-- Create test audit logs
INSERT INTO audit_logs (user_id, action, resource_type, resource_id, timestamp, details) VALUES 
(1, 'LOGIN', 'AUTHENTICATION', NULL, CURRENT_TIMESTAMP - INTERVAL '1 hour', 'Admin user logged in from IP 192.168.1.100'),
(1, 'CREATE_USER', 'USER', 3, CURRENT_TIMESTAMP - INTERVAL '1 day', 'Created new user: candidate1@example.com'),
(1, 'ASSIGN_ROLE', 'USER', 3, CURRENT_TIMESTAMP - INTERVAL '1 day', 'Assigned role ROLE_CANDIDATE to user 3'),
(2, 'LOGIN', 'AUTHENTICATION', NULL, CURRENT_TIMESTAMP - INTERVAL '2 hours', 'Agent user logged in from IP 192.168.1.101'),
(2, 'REVIEW_APPLICATION', 'APPLICATION', 1, CURRENT_TIMESTAMP - INTERVAL '1 day', 'Reviewed application 1 and changed status to PREVALIDATED'),
(2, 'VERIFY_DOCUMENT', 'DOCUMENT', 1, CURRENT_TIMESTAMP - INTERVAL '1 day', 'Verified document 1 (DIPLOMA)'),
(3, 'LOGIN', 'AUTHENTICATION', NULL, CURRENT_TIMESTAMP - INTERVAL '3 hours', 'Candidate user logged in from IP 192.168.1.102'),
(3, 'SUBMIT_APPLICATION', 'APPLICATION', 1, CURRENT_TIMESTAMP - INTERVAL '1 day', 'Submitted application 1'),
(3, 'UPLOAD_DOCUMENT', 'DOCUMENT', 1, CURRENT_TIMESTAMP - INTERVAL '1 day', 'Uploaded document 1 (DIPLOMA)'),
(4, 'LOGIN', 'AUTHENTICATION', NULL, CURRENT_TIMESTAMP - INTERVAL '4 hours', 'Candidate user logged in from IP 192.168.1.103'),
(4, 'SUBMIT_APPLICATION', 'APPLICATION', 2, CURRENT_TIMESTAMP - INTERVAL '2 days', 'Submitted application 2'),
(4, 'UPLOAD_DOCUMENT', 'DOCUMENT', 6, CURRENT_TIMESTAMP - INTERVAL '2 days', 'Uploaded document 6 (DIPLOMA)'),
(5, 'LOGIN', 'AUTHENTICATION', NULL, CURRENT_TIMESTAMP - INTERVAL '5 hours', 'Candidate user logged in from IP 192.168.1.104'),
(5, 'SUBMIT_APPLICATION', 'APPLICATION', 3, CURRENT_TIMESTAMP - INTERVAL '1 day', 'Submitted application 3'),
(5, 'UPLOAD_DOCUMENT', 'DOCUMENT', 11, CURRENT_TIMESTAMP - INTERVAL '1 day', 'Uploaded document 11 (DIPLOMA)'),
(6, 'LOGIN', 'AUTHENTICATION', NULL, CURRENT_TIMESTAMP - INTERVAL '6 hours', 'Candidate user logged in from IP 192.168.1.105'),
(6, 'SUBMIT_APPLICATION', 'APPLICATION', 4, CURRENT_TIMESTAMP - INTERVAL '5 days', 'Submitted application 4'),
(6, 'UPLOAD_DOCUMENT', 'DOCUMENT', 16, CURRENT_TIMESTAMP - INTERVAL '5 days', 'Uploaded document 16 (DIPLOMA)'),
(7, 'LOGIN', 'AUTHENTICATION', NULL, CURRENT_TIMESTAMP - INTERVAL '7 hours', 'Candidate user logged in from IP 192.168.1.106'),
(7, 'SUBMIT_APPLICATION', 'APPLICATION', 5, CURRENT_TIMESTAMP - INTERVAL '3 days', 'Submitted application 5'),
(7, 'UPLOAD_DOCUMENT', 'DOCUMENT', 21, CURRENT_TIMESTAMP - INTERVAL '3 days', 'Uploaded document 21 (DIPLOMA)');

-- Update sequences to avoid conflicts
SELECT setval('users_id_seq', 7);
SELECT setval('candidate_profiles_id_seq', 5);
SELECT setval('applications_id_seq', 5);
SELECT setval('documents_id_seq', 25);
SELECT setval('audit_logs_id_seq', 18);
SELECT setval('notifications_id_seq', 15);
