package com.enrollment.infrastructure.config;

import com.enrollment.domain.auth.model.User;
import com.enrollment.domain.auth.model.Role;
import com.enrollment.domain.auth.model.AuthProvider;
import com.enrollment.domain.auth.port.output.UserRepository;
import com.enrollment.domain.application.model.CandidateProfile;
import com.enrollment.domain.application.port.output.CandidateProfileRepository;
import com.enrollment.domain.shared.model.Gender;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

/**
 * Data loader for development environment
 * Creates default users for testing
 */
@Slf4j
@Component
@Profile({"dev", "postgres"})
@RequiredArgsConstructor
public class DataLoader implements ApplicationRunner {

    private final UserRepository userRepository;
    private final CandidateProfileRepository candidateProfileRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(ApplicationArguments args) {
        log.info("Loading test data for development environment...");

        // Create admin user
        User admin = null;
        if (userRepository.findByEmail("admin@test.com").isEmpty()) {
            admin = new User(
                    null,
                    "admin@test.com",
                    passwordEncoder.encode("password123"),
                    "Admin",
                    "User",
                    "+1234567890",
                    AuthProvider.LOCAL,
                    Set.of(Role.ROLE_ADMIN, Role.ROLE_AGENT, Role.ROLE_CANDIDATE),
                    true,
                    LocalDateTime.now(),
                    LocalDateTime.now()
            );
            admin = userRepository.save(admin);
            log.info("Created admin user: admin@test.com / password123");
            
            // Create candidate profile for admin
            CandidateProfile adminProfile = new CandidateProfile();
            adminProfile.setUserId(admin.getId());
            adminProfile.setBirthDate(LocalDate.of(1990, 1, 15));
            adminProfile.setNationality("French");
            adminProfile.setGender(Gender.MALE);
            adminProfile.setAddress("123 Admin Street, Paris, France");
            adminProfile.setEmergencyContact("Emergency Admin, +33612345678");
            adminProfile.setCreatedAt(LocalDateTime.now());
            adminProfile.setUpdatedAt(LocalDateTime.now());
            candidateProfileRepository.save(adminProfile);
            log.info("Created candidate profile for admin");
        }

        // Create agent user
        User agent = null;
        if (userRepository.findByEmail("agent@test.com").isEmpty()) {
            agent = new User(
                    null,
                    "agent@test.com",
                    passwordEncoder.encode("password123"),
                    "Agent",
                    "User",
                    "+1234567891",
                    AuthProvider.LOCAL,
                    Set.of(Role.ROLE_AGENT, Role.ROLE_CANDIDATE),
                    true,
                    LocalDateTime.now(),
                    LocalDateTime.now()
            );
            agent = userRepository.save(agent);
            log.info("Created agent user: agent@test.com / password123");
            
            // Create candidate profile for agent
            CandidateProfile agentProfile = new CandidateProfile();
            agentProfile.setUserId(agent.getId());
            agentProfile.setBirthDate(LocalDate.of(1992, 5, 20));
            agentProfile.setNationality("French");
            agentProfile.setGender(Gender.FEMALE);
            agentProfile.setAddress("456 Agent Avenue, Lyon, France");
            agentProfile.setEmergencyContact("Emergency Agent, +33612345679");
            agentProfile.setCreatedAt(LocalDateTime.now());
            agentProfile.setUpdatedAt(LocalDateTime.now());
            candidateProfileRepository.save(agentProfile);
            log.info("Created candidate profile for agent");
        }

        // Create candidate user
        User candidate = null;
        if (userRepository.findByEmail("candidate@test.com").isEmpty()) {
            candidate = new User(
                    null,
                    "candidate@test.com",
                    passwordEncoder.encode("password123"),
                    "Candidate",
                    "User",
                    "+1234567892",
                    AuthProvider.LOCAL,
                    Set.of(Role.ROLE_CANDIDATE),
                    true,
                    LocalDateTime.now(),
                    LocalDateTime.now()
            );
            candidate = userRepository.save(candidate);
            log.info("Created candidate user: candidate@test.com / password123");
            
            // Create candidate profile for candidate user
            CandidateProfile candidateProfile = new CandidateProfile();
            candidateProfile.setUserId(candidate.getId());
            candidateProfile.setBirthDate(LocalDate.of(1995, 8, 10));
            candidateProfile.setNationality("French");
            candidateProfile.setGender(Gender.OTHER);
            candidateProfile.setAddress("789 Candidate Blvd, Marseille, France");
            candidateProfile.setEmergencyContact("Emergency Contact, +33612345680");
            candidateProfile.setCreatedAt(LocalDateTime.now());
            candidateProfile.setUpdatedAt(LocalDateTime.now());
            candidateProfileRepository.save(candidateProfile);
            log.info("Created candidate profile for candidate");
        }

        log.info("Test data loaded successfully!");
        log.info("========================================");
        log.info("Test Users:");
        log.info("  Admin:     admin@test.com / password123");
        log.info("  Agent:     agent@test.com / password123");
        log.info("  Candidate: candidate@test.com / password123");
        log.info("========================================");
    }
}


