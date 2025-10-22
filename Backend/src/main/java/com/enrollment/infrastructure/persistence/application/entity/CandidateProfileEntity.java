package com.enrollment.infrastructure.persistence.application.entity;

import com.enrollment.domain.shared.model.Gender;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Candidate Profile JPA Entity
 */
@Entity
@Table(name = "candidate_profiles",
       indexes = {
           @Index(name = "idx_candidate_nationality", columnList = "nationality"),
           @Index(name = "idx_candidate_birth_date", columnList = "birthDate")
       })
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class CandidateProfileEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = true)
    private LocalDate birthDate;

    @Column(nullable = true, length = 50)
    private String nationality;

    @Enumerated(EnumType.STRING)
    @Column(nullable = true)
    private Gender gender;

    @Column(nullable = true, length = 500)
    private String address;

    @Column(nullable = true, length = 200)
    private String emergencyContact;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(nullable = false)
    private LocalDateTime updatedAt;
}

