package com.enrollment.application.application.usecase;

import com.enrollment.domain.application.exception.InvalidApplicationStateException;
import com.enrollment.domain.application.model.Application;
import com.enrollment.domain.application.model.CandidateProfile;
import com.enrollment.domain.application.port.input.CreateApplicationUseCase;
import com.enrollment.domain.application.port.output.ApplicationRepository;
import com.enrollment.domain.application.port.output.CandidateProfileRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * Implementation of Create Application Use Case
 */
@Service
@Transactional
@Slf4j
public class CreateApplicationUseCaseImpl implements CreateApplicationUseCase {
    
    private final ApplicationRepository applicationRepository;
    private final CandidateProfileRepository candidateProfileRepository;
    
    public CreateApplicationUseCaseImpl(ApplicationRepository applicationRepository,
                                       CandidateProfileRepository candidateProfileRepository) {
        this.applicationRepository = applicationRepository;
        this.candidateProfileRepository = candidateProfileRepository;
    }
    
    @Override
    public Application execute(CreateApplicationCommand command) {
        // Verify candidate profile exists
        CandidateProfile profile = candidateProfileRepository.findById(command.getCandidateId())
                .orElseThrow(() -> new InvalidApplicationStateException(
                        "Candidate profile not found with ID: " + command.getCandidateId()));
        
        // NOTE: On permet la création de candidature même avec un profil incomplet
        // L'utilisateur devra compléter son profil (étape 1) avant de pouvoir soumettre
        if (!profile.isComplete()) {
            log.warn("Creating application with incomplete profile for candidate ID: {}", command.getCandidateId());
        }
        
        // Pour réactiver la validation stricte du profil, décommenter :
        // if (!profile.isComplete()) {
        //     throw new InvalidApplicationStateException(
        //             "Candidate profile must be complete before creating an application");
        // }
        
        // Create application
        Application application = new Application();
        application.setCandidateId(command.getCandidateId());
        application.setCreatedAt(LocalDateTime.now());
        application.setLastModifiedAt(LocalDateTime.now());
        
        return applicationRepository.save(application);
    }
}

