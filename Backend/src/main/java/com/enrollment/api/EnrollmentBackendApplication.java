package com.enrollment.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Enrollment Backend Application
 * Main Spring Boot Application - Nouvelle architecture hexagonale
 */
@SpringBootApplication
@EnableCaching
@EnableAsync
@EnableScheduling
@EnableJpaAuditing
@EnableJpaRepositories(basePackages = "com.enrollment.infrastructure.persistence")
@EntityScan(basePackages = "com.enrollment.infrastructure.persistence")
@ComponentScan(basePackages = {
    "com.enrollment.domain",
    "com.enrollment.application",
    "com.enrollment.infrastructure",
    "com.enrollment.api"
})
public class EnrollmentBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(EnrollmentBackendApplication.class, args);
    }
}

