package com.enrollment.domain.application.port.input;

import com.enrollment.domain.application.model.Application;

/**
 * Use Case: Submit an application
 */
public interface SubmitApplicationUseCase {
    
    Application execute(Long applicationId);
}

