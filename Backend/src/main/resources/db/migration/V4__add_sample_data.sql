-- Additional sample data for testing and development
-- Version: 4.0.0
-- Description: Add more sample data for comprehensive testing

-- Create additional test users
INSERT INTO users (id, email, password, first_name, last_name, phone, enabled, provider, created_at, updated_at) VALUES 
(8, 'test1@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDi', 'Test', 'User1', '+1234567897', true, 'LOCAL', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(9, 'test2@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDi', 'Test', 'User2', '+1234567898', true, 'LOCAL', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(10, 'test3@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDi', 'Test', 'User3', '+1234567899', true, 'LOCAL', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(11, 'test4@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDi', 'Test', 'User4', '+1234567900', true, 'LOCAL', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(12, 'test5@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDi', 'Test', 'User5', '+1234567901', true, 'LOCAL', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Assign candidate role to test users
INSERT INTO user_roles (user_id, role) VALUES 
(8, 'ROLE_CANDIDATE'),
(9, 'ROLE_CANDIDATE'),
(10, 'ROLE_CANDIDATE'),
(11, 'ROLE_CANDIDATE'),
(12, 'ROLE_CANDIDATE');

-- Create candidate profiles for test users
INSERT INTO candidate_profiles (user_id, birth_date, nationality, gender, address, emergency_contact, created_at, updated_at) VALUES 
(8, '1997-05-20', 'Italian', 'MALE', 'Via Roma 123, Milan, Italy', 'Maria Rossi, +1234567890', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(9, '1999-12-03', 'Canadian', 'FEMALE', '123 Maple Street, Toronto, Canada', 'John Smith, +1234567891', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(10, '1996-08-15', 'Australian', 'MALE', '456 Kangaroo Lane, Sydney, Australia', 'Sarah Johnson, +1234567892', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(11, '1998-04-10', 'Japanese', 'FEMALE', '789 Sakura Street, Tokyo, Japan', 'Takeshi Yamamoto, +1234567893', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(12, '1995-11-25', 'Brazilian', 'MALE', '321 Copacabana Avenue, Rio de Janeiro, Brazil', 'Ana Silva, +1234567894', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Create additional test applications
INSERT INTO applications (candidate_id, status, priority, step_completed, submitted_at, created_at, last_modified_at) VALUES 
(6, 'DRAFT', 0, 0, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(7, 'PREVALIDATED', 1, 2, CURRENT_TIMESTAMP - INTERVAL '1 day', CURRENT_TIMESTAMP - INTERVAL '2 days', CURRENT_TIMESTAMP),
(8, 'IN_REVIEW', 2, 3, CURRENT_TIMESTAMP - INTERVAL '3 hours', CURRENT_TIMESTAMP - INTERVAL '1 day', CURRENT_TIMESTAMP),
(9, 'APPROVED', 3, 4, CURRENT_TIMESTAMP - INTERVAL '2 days', CURRENT_TIMESTAMP - INTERVAL '3 days', CURRENT_TIMESTAMP),
(10, 'REJECTED', 0, 1, CURRENT_TIMESTAMP - INTERVAL '1 day', CURRENT_TIMESTAMP - INTERVAL '2 days', CURRENT_TIMESTAMP);

-- Create additional test documents
INSERT INTO documents (application_id, type, filename, content_type, size, storage_url, checksum, ocr_text, verified, uploaded_at) VALUES 
(6, 'DIPLOMA', 'diploma_test1.pdf', 'application/pdf', 987000, 'https://storage.example.com/documents/diploma_test1.pdf', 'abc123def456', 'Master of Computer Science', true, CURRENT_TIMESTAMP - INTERVAL '1 day'),
(6, 'ID_FRONT', 'id_front_test1.jpg', 'image/jpeg', 456000, 'https://storage.example.com/documents/id_front_test1.jpg', 'def456ghi789', 'Test User1\nVia Roma 123\nMilan, Italy', true, CURRENT_TIMESTAMP - INTERVAL '1 day'),
(6, 'ID_BACK', 'id_back_test1.jpg', 'image/jpeg', 443000, 'https://storage.example.com/documents/id_back_test1.jpg', 'ghi789jkl012', 'Issued: 2021-05-15\nExpires: 2031-05-15', true, CURRENT_TIMESTAMP - INTERVAL '1 day'),
(6, 'BIRTH_CERTIFICATE', 'birth_cert_test1.pdf', 'application/pdf', 678000, 'https://storage.example.com/documents/birth_cert_test1.pdf', 'jkl012mno345', 'Birth Certificate\nTest User1\nBorn: 1997-05-20', true, CURRENT_TIMESTAMP - INTERVAL '1 day'),
(6, 'PHOTO', 'photo_test1.jpg', 'image/jpeg', 198000, 'https://storage.example.com/documents/photo_test1.jpg', 'mno345pqr678', '', false, CURRENT_TIMESTAMP - INTERVAL '1 day'),

(7, 'DIPLOMA', 'diploma_test2.pdf', 'application/pdf', 1123000, 'https://storage.example.com/documents/diploma_test2.pdf', 'pqr678stu901', 'Bachelor of Engineering', true, CURRENT_TIMESTAMP - INTERVAL '2 days'),
(7, 'ID_FRONT', 'id_front_test2.jpg', 'image/jpeg', 489000, 'https://storage.example.com/documents/id_front_test2.jpg', 'stu901vwx234', 'Test User2\n123 Maple Street\nToronto, Canada', true, CURRENT_TIMESTAMP - INTERVAL '2 days'),
(7, 'ID_BACK', 'id_back_test2.jpg', 'image/jpeg', 476000, 'https://storage.example.com/documents/id_back_test2.jpg', 'vwx234yza567', 'Issued: 2020-08-20\nExpires: 2030-08-20', true, CURRENT_TIMESTAMP - INTERVAL '2 days'),
(7, 'BIRTH_CERTIFICATE', 'birth_cert_test2.pdf', 'application/pdf', 723000, 'https://storage.example.com/documents/birth_cert_test2.pdf', 'yza567bcd890', 'Birth Certificate\nTest User2\nBorn: 1999-12-03', true, CURRENT_TIMESTAMP - INTERVAL '2 days'),
(7, 'PHOTO', 'photo_test2.jpg', 'image/jpeg', 223000, 'https://storage.example.com/documents/photo_test2.jpg', 'bcd890efg123', '', false, CURRENT_TIMESTAMP - INTERVAL '2 days'),

(8, 'DIPLOMA', 'diploma_test3.pdf', 'application/pdf', 1345000, 'https://storage.example.com/documents/diploma_test3.pdf', 'efg123hij456', 'Master of Business Administration', true, CURRENT_TIMESTAMP - INTERVAL '1 day'),
(8, 'ID_FRONT', 'id_front_test3.jpg', 'image/jpeg', 512000, 'https://storage.example.com/documents/id_front_test3.jpg', 'hij456klm789', 'Test User3\n456 Kangaroo Lane\nSydney, Australia', true, CURRENT_TIMESTAMP - INTERVAL '1 day'),
(8, 'ID_BACK', 'id_back_test3.jpg', 'image/jpeg', 498000, 'https://storage.example.com/documents/id_back_test3.jpg', 'klm789nop012', 'Issued: 2019-11-10\nExpires: 2029-11-10', true, CURRENT_TIMESTAMP - INTERVAL '1 day'),
(8, 'BIRTH_CERTIFICATE', 'birth_cert_test3.pdf', 'application/pdf', 856000, 'https://storage.example.com/documents/birth_cert_test3.pdf', 'nop012qrs345', 'Birth Certificate\nTest User3\nBorn: 1996-08-15', true, CURRENT_TIMESTAMP - INTERVAL '1 day'),
(8, 'PHOTO', 'photo_test3.jpg', 'image/jpeg', 189000, 'https://storage.example.com/documents/photo_test3.jpg', 'qrs345tuv678', '', false, CURRENT_TIMESTAMP - INTERVAL '1 day'),

(9, 'DIPLOMA', 'diploma_test4.pdf', 'application/pdf', 1456000, 'https://storage.example.com/documents/diploma_test4.pdf', 'tuv678wxy901', 'Master of Science', true, CURRENT_TIMESTAMP - INTERVAL '3 days'),
(9, 'ID_FRONT', 'id_front_test4.jpg', 'image/jpeg', 534000, 'https://storage.example.com/documents/id_front_test4.jpg', 'wxy901zab234', 'Test User4\n789 Sakura Street\nTokyo, Japan', true, CURRENT_TIMESTAMP - INTERVAL '3 days'),
(9, 'ID_BACK', 'id_back_test4.jpg', 'image/jpeg', 521000, 'https://storage.example.com/documents/id_back_test4.jpg', 'zab234cde567', 'Issued: 2022-02-14\nExpires: 2032-02-14', true, CURRENT_TIMESTAMP - INTERVAL '3 days'),
(9, 'BIRTH_CERTIFICATE', 'birth_cert_test4.pdf', 'application/pdf', 923000, 'https://storage.example.com/documents/birth_cert_test4.pdf', 'cde567fgh890', 'Birth Certificate\nTest User4\nBorn: 1998-04-10', true, CURRENT_TIMESTAMP - INTERVAL '3 days'),
(9, 'PHOTO', 'photo_test4.jpg', 'image/jpeg', 267000, 'https://storage.example.com/documents/photo_test4.jpg', 'fgh890ijk123', '', false, CURRENT_TIMESTAMP - INTERVAL '3 days'),

(10, 'DIPLOMA', 'diploma_test5.pdf', 'application/pdf', 1234000, 'https://storage.example.com/documents/diploma_test5.pdf', 'ijk123lmn456', 'Bachelor of Arts', false, CURRENT_TIMESTAMP - INTERVAL '2 days'),
(10, 'ID_FRONT', 'id_front_test5.jpg', 'image/jpeg', 467000, 'https://storage.example.com/documents/id_front_test5.jpg', 'lmn456opq789', 'Test User5\n321 Copacabana Avenue\nRio de Janeiro, Brazil', false, CURRENT_TIMESTAMP - INTERVAL '2 days'),
(10, 'ID_BACK', 'id_back_test5.jpg', 'image/jpeg', 453000, 'https://storage.example.com/documents/id_back_test5.jpg', 'opq789rst012', 'Issued: 2021-09-25\nExpires: 2031-09-25', false, CURRENT_TIMESTAMP - INTERVAL '2 days'),
(10, 'BIRTH_CERTIFICATE', 'birth_cert_test5.pdf', 'application/pdf', 734000, 'https://storage.example.com/documents/birth_cert_test5.pdf', 'rst012uvw345', 'Birth Certificate\nTest User5\nBorn: 1995-11-25', false, CURRENT_TIMESTAMP - INTERVAL '2 days'),
(10, 'PHOTO', 'photo_test5.jpg', 'image/jpeg', 189000, 'https://storage.example.com/documents/photo_test5.jpg', 'uvw345xyz678', '', false, CURRENT_TIMESTAMP - INTERVAL '2 days');

-- Create additional test notifications
INSERT INTO notifications (user_id, type, channel, payload, status, sent_at, created_at) VALUES 
(8, 'WELCOME', 'EMAIL', '{"subject": "Welcome to Enrollment System", "message": "Welcome Test User1! Your account has been created successfully."}', 'SENT', CURRENT_TIMESTAMP - INTERVAL '1 day', CURRENT_TIMESTAMP - INTERVAL '1 day'),
(8, 'APPLICATION_SUBMITTED', 'EMAIL', '{"subject": "Application Submitted", "message": "Your application has been submitted and is under review."}', 'SENT', CURRENT_TIMESTAMP - INTERVAL '1 day', CURRENT_TIMESTAMP - INTERVAL '1 day'),
(8, 'DOCUMENT_UPLOADED', 'INAPP', '{"title": "Document Uploaded", "message": "Your diploma has been uploaded successfully."}', 'SENT', CURRENT_TIMESTAMP - INTERVAL '1 day', CURRENT_TIMESTAMP - INTERVAL '1 day'),
(9, 'WELCOME', 'EMAIL', '{"subject": "Welcome to Enrollment System", "message": "Welcome Test User2! Your account has been created successfully."}', 'SENT', CURRENT_TIMESTAMP - INTERVAL '2 days', CURRENT_TIMESTAMP - INTERVAL '2 days'),
(9, 'APPLICATION_APPROVED', 'EMAIL', '{"subject": "Application Approved", "message": "Congratulations! Your application has been approved."}', 'SENT', CURRENT_TIMESTAMP - INTERVAL '1 day', CURRENT_TIMESTAMP - INTERVAL '1 day'),
(9, 'DOCUMENT_VERIFIED', 'INAPP', '{"title": "Document Verified", "message": "Your ID document has been verified."}', 'SENT', CURRENT_TIMESTAMP - INTERVAL '1 day', CURRENT_TIMESTAMP - INTERVAL '1 day'),
(10, 'WELCOME', 'EMAIL', '{"subject": "Welcome to Enrollment System", "message": "Welcome Test User3! Your account has been created successfully."}', 'SENT', CURRENT_TIMESTAMP - INTERVAL '1 day', CURRENT_TIMESTAMP - INTERVAL '1 day'),
(10, 'APPLICATION_IN_REVIEW', 'EMAIL', '{"subject": "Application Under Review", "message": "Your application is currently under review."}', 'SENT', CURRENT_TIMESTAMP - INTERVAL '1 day', CURRENT_TIMESTAMP - INTERVAL '1 day'),
(10, 'DOCUMENT_NEEDS_ATTENTION', 'INAPP', '{"title": "Document Needs Attention", "message": "Your birth certificate needs to be re-uploaded."}', 'PENDING', NULL, CURRENT_TIMESTAMP - INTERVAL '1 day'),
(11, 'WELCOME', 'EMAIL', '{"subject": "Welcome to Enrollment System", "message": "Welcome Test User4! Your account has been created successfully."}', 'SENT', CURRENT_TIMESTAMP - INTERVAL '3 days', CURRENT_TIMESTAMP - INTERVAL '3 days'),
(11, 'APPLICATION_APPROVED', 'EMAIL', '{"subject": "Application Approved", "message": "Congratulations! Your application has been approved."}', 'SENT', CURRENT_TIMESTAMP - INTERVAL '1 day', CURRENT_TIMESTAMP - INTERVAL '1 day'),
(11, 'DOCUMENT_VERIFIED', 'INAPP', '{"title": "Document Verified", "message": "All your documents have been verified."}', 'SENT', CURRENT_TIMESTAMP - INTERVAL '1 day', CURRENT_TIMESTAMP - INTERVAL '1 day'),
(12, 'WELCOME', 'EMAIL', '{"subject": "Welcome to Enrollment System", "message": "Welcome Test User5! Your account has been created successfully."}', 'SENT', CURRENT_TIMESTAMP - INTERVAL '2 days', CURRENT_TIMESTAMP - INTERVAL '2 days'),
(12, 'APPLICATION_REJECTED', 'EMAIL', '{"subject": "Application Rejected", "message": "Your application has been rejected. Please review the requirements."}', 'SENT', CURRENT_TIMESTAMP - INTERVAL '1 day', CURRENT_TIMESTAMP - INTERVAL '1 day'),
(12, 'DOCUMENT_REJECTED', 'INAPP', '{"title": "Document Rejected", "message": "Your diploma document has been rejected. Please upload a clear copy."}', 'PENDING', NULL, CURRENT_TIMESTAMP - INTERVAL '1 day');

-- Create additional test audit logs
INSERT INTO audit_logs (user_id, action, resource_type, resource_id, timestamp, details) VALUES 
(8, 'LOGIN', 'AUTHENTICATION', NULL, CURRENT_TIMESTAMP - INTERVAL '1 hour', 'Test user logged in from IP 192.168.1.107'),
(8, 'SUBMIT_APPLICATION', 'APPLICATION', 6, CURRENT_TIMESTAMP - INTERVAL '1 day', 'Submitted application 6'),
(8, 'UPLOAD_DOCUMENT', 'DOCUMENT', 26, CURRENT_TIMESTAMP - INTERVAL '1 day', 'Uploaded document 26 (DIPLOMA)'),
(9, 'LOGIN', 'AUTHENTICATION', NULL, CURRENT_TIMESTAMP - INTERVAL '2 hours', 'Test user logged in from IP 192.168.1.108'),
(9, 'SUBMIT_APPLICATION', 'APPLICATION', 7, CURRENT_TIMESTAMP - INTERVAL '2 days', 'Submitted application 7'),
(9, 'UPLOAD_DOCUMENT', 'DOCUMENT', 31, CURRENT_TIMESTAMP - INTERVAL '2 days', 'Uploaded document 31 (DIPLOMA)'),
(10, 'LOGIN', 'AUTHENTICATION', NULL, CURRENT_TIMESTAMP - INTERVAL '3 hours', 'Test user logged in from IP 192.168.1.109'),
(10, 'SUBMIT_APPLICATION', 'APPLICATION', 8, CURRENT_TIMESTAMP - INTERVAL '1 day', 'Submitted application 8'),
(10, 'UPLOAD_DOCUMENT', 'DOCUMENT', 36, CURRENT_TIMESTAMP - INTERVAL '1 day', 'Uploaded document 36 (DIPLOMA)'),
(11, 'LOGIN', 'AUTHENTICATION', NULL, CURRENT_TIMESTAMP - INTERVAL '4 hours', 'Test user logged in from IP 192.168.1.110'),
(11, 'SUBMIT_APPLICATION', 'APPLICATION', 9, CURRENT_TIMESTAMP - INTERVAL '3 days', 'Submitted application 9'),
(11, 'UPLOAD_DOCUMENT', 'DOCUMENT', 41, CURRENT_TIMESTAMP - INTERVAL '3 days', 'Uploaded document 41 (DIPLOMA)'),
(12, 'LOGIN', 'AUTHENTICATION', NULL, CURRENT_TIMESTAMP - INTERVAL '5 hours', 'Test user logged in from IP 192.168.1.111'),
(12, 'SUBMIT_APPLICATION', 'APPLICATION', 10, CURRENT_TIMESTAMP - INTERVAL '2 days', 'Submitted application 10'),
(12, 'UPLOAD_DOCUMENT', 'DOCUMENT', 46, CURRENT_TIMESTAMP - INTERVAL '2 days', 'Uploaded document 46 (DIPLOMA)');

-- Update sequences to avoid conflicts
SELECT setval('users_id_seq', 12);
SELECT setval('candidate_profiles_id_seq', 10);
SELECT setval('applications_id_seq', 10);
SELECT setval('documents_id_seq', 50);
SELECT setval('audit_logs_id_seq', 33);
SELECT setval('notifications_id_seq', 30);
