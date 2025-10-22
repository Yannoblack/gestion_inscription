package com.enrollment.infrastructure.security;

import com.enrollment.domain.auth.model.Role;
import com.enrollment.domain.auth.model.User;
import com.enrollment.domain.auth.port.output.UserRepository;
import com.enrollment.infrastructure.security.jwt.JwtTokenProvider;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;
import org.springframework.web.util.UriComponentsBuilder;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Map;

/**
 * OAuth2 Authentication Success Handler
 * Handles successful OAuth2 authentication and generates JWT token
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class OAuth2AuthenticationSuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    private final JwtTokenProvider jwtTokenProvider;
    private final UserRepository userRepository;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                                        Authentication authentication) throws IOException, ServletException {
        
        if (authentication.getPrincipal() instanceof OAuth2User oauth2User) {
            try {
                // Extract user info from OAuth2 provider
                Map<String, Object> attributes = oauth2User.getAttributes();
                String email = (String) attributes.get("email");
                String name = (String) attributes.get("name");
                String provider = extractProvider(authentication);
                
                log.info("OAuth2 authentication successful for email: {} from provider: {}", email, provider);
                
                // Find or create user
                User user = userRepository.findByEmail(email)
                    .orElseGet(() -> createUserFromOAuth2(email, name, provider));
                
                // Update last update time
                user.setUpdatedAt(LocalDateTime.now());
                user = userRepository.save(user);
                
                // Generate JWT token
                String token = jwtTokenProvider.generateToken(user);
                
                // Redirect to frontend with token
                String targetUrl = UriComponentsBuilder.fromUriString("http://localhost:4200/auth/oauth2/callback")
                    .queryParam("token", token)
                    .queryParam("email", email)
                    .queryParam("provider", provider)
                    .build()
                    .toUriString();
                
                log.info("Redirecting to: {}", targetUrl);
                getRedirectStrategy().sendRedirect(request, response, targetUrl);
                
            } catch (Exception e) {
                log.error("Error processing OAuth2 authentication", e);
                response.sendRedirect("http://localhost:4200/auth/login?error=oauth2_error");
            }
        } else {
            super.onAuthenticationSuccess(request, response, authentication);
        }
    }

    private String extractProvider(Authentication authentication) {
        String authorizedClientRegistrationId = 
            (String) authentication.getPrincipal().getClass().getSimpleName();
        
        if (authorizedClientRegistrationId.toLowerCase().contains("google")) {
            return "google";
        } else if (authorizedClientRegistrationId.toLowerCase().contains("microsoft")) {
            return "microsoft";
        }
        return "unknown";
    }

    private User createUserFromOAuth2(String email, String name, String provider) {
        log.info("Creating new user from OAuth2: {} ({})", email, provider);
        
        User user = new User();
        user.setEmail(email);
        
        // Split name into first and last name
        if (name != null && name.contains(" ")) {
            String[] nameParts = name.split(" ", 2);
            user.setFirstName(nameParts[0]);
            user.setLastName(nameParts.length > 1 ? nameParts[1] : "");
        } else {
            user.setFirstName(name != null ? name : "");
            user.setLastName("");
        }
        
        // Set password as empty (OAuth2 users don't need password)
        user.setPassword(""); // Will be handled by BCrypt
        
        // Default role
        user.addRole(Role.ROLE_CANDIDATE);
        
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        
        return userRepository.save(user);
    }
}

