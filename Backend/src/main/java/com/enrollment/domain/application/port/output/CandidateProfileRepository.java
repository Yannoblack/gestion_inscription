package com.enrollment.domain.application.port.output;

import com.enrollment.domain.application.model.CandidateProfile;

import java.util.Optional;

/**
 * Candidate Profile Repository Port (Output)
 */
public interface CandidateProfileRepository {
    
    CandidateProfile save(CandidateProfile profile);
    
    Optional<CandidateProfile> findById(Long id);
    
    Optional<CandidateProfile> findByUserId(Long userId);
    
    void deleteById(Long id);
}

