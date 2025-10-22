package com.enrollment.api.rest.auth;

import com.enrollment.api.rest.auth.request.LoginRequest;
import com.enrollment.api.rest.auth.request.RegisterRequest;
import com.enrollment.api.rest.auth.response.AuthResponse;
import com.enrollment.api.rest.auth.response.UserResponse;
import com.enrollment.api.rest.common.ApiResponse;
import com.enrollment.application.auth.dto.UserDto;
import com.enrollment.application.auth.mapper.UserMapper;
import com.enrollment.domain.auth.model.User;
import com.enrollment.domain.auth.port.input.GetUserUseCase;
import com.enrollment.domain.auth.port.input.LoginUserUseCase;
import com.enrollment.domain.auth.port.input.RegisterUserUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

/**
 * Contrôleur REST d'Authentification
 * Couche API - Architecture Hexagonale
 */
@RestController
@RequestMapping("/api/authentification")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Authentification", description = "Gestion de l'authentification et des utilisateurs")
public class AuthController {
    
    private final RegisterUserUseCase registerUserUseCase;
    private final LoginUserUseCase loginUserUseCase;
    private final GetUserUseCase getUserUseCase;
    private final UserMapper userMapper;
    
    /**
     * Inscription d'un nouvel utilisateur
     */
    @Operation(
        summary = "Inscription d'un nouvel utilisateur",
        description = "Créer un nouveau compte utilisateur dans le système"
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Utilisateur créé avec succès"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping("/inscription")
    public ResponseEntity<ApiResponse<AuthResponse>> register(@Valid @RequestBody RegisterRequest request) {
        log.info("Registering new user with email: {}", request.getEmail());
        
        try {
            RegisterUserUseCase.RegisterUserCommand command = new RegisterUserUseCase.RegisterUserCommand(
                    request.getEmail(),
                    request.getPassword(),
                    request.getFirstName(),
                    request.getLastName(),
                    request.getPhone()
            );
            
            User user = registerUserUseCase.execute(command);
            UserDto userDto = userMapper.toDto(user);
            
            // For registration, we don't automatically generate a token
            // User needs to log in explicitly
            UserResponse userResponse = UserResponse.from(userDto);
            AuthResponse authResponse = new AuthResponse(userResponse, null, null);
            
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(ApiResponse.success(authResponse, "User registered successfully"));
            
        } catch (Exception e) {
            log.error("Error registering user: {}", e.getMessage(), e);
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    /**
     * Connexion d'un utilisateur
     */
    @Operation(
        summary = "Connexion d'un utilisateur",
        description = "Authentifier un utilisateur et obtenir un token JWT"
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Connexion réussie"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "Identifiants invalides")
    })
    @PostMapping("/connexion")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@Valid @RequestBody LoginRequest request) {
        log.info("Login attempt for email: {}", request.getEmail());
        
        try {
            LoginUserUseCase.LoginCommand command = new LoginUserUseCase.LoginCommand(
                    request.getEmail(),
                    request.getPassword()
            );
            
            LoginUserUseCase.AuthenticationResult result = loginUserUseCase.execute(command);
            
            UserDto userDto = userMapper.toDto(result.getUser());
            UserResponse userResponse = UserResponse.from(userDto);
            AuthResponse authResponse = new AuthResponse(
                    userResponse,
                    result.getToken(),
                    result.getExpiresIn()
            );
            
            return ResponseEntity.ok(ApiResponse.success(authResponse, "Login successful"));
            
        } catch (Exception e) {
            log.error("Login failed for email {}: {}", request.getEmail(), e.getMessage(), e);
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(ApiResponse.error("Invalid email or password"));
        }
    }
    
    /**
     * Obtenir le profil de l'utilisateur connecté
     */
    @Operation(
        summary = "Obtenir le profil utilisateur",
        description = "Récupérer les informations du profil de l'utilisateur actuellement connecté",
        security = @SecurityRequirement(name = "Bearer Authentication")
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Profil récupéré avec succès"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401", description = "Non authentifié")
    })
    @GetMapping("/profil")
    public ResponseEntity<ApiResponse<UserResponse>> getProfile(Authentication authentication) {
        try {
            if (authentication == null || !authentication.isAuthenticated()) {
                return ResponseEntity
                        .status(HttpStatus.UNAUTHORIZED)
                        .body(ApiResponse.error("User not authenticated"));
            }
            
            Long userId = extractUserIdFromAuthentication(authentication);
            User user = getUserUseCase.execute(userId);
            UserDto userDto = userMapper.toDto(user);
            UserResponse userResponse = UserResponse.from(userDto);
            
            return ResponseEntity.ok(ApiResponse.success(userResponse));
            
        } catch (Exception e) {
            log.error("Error getting user profile: {}", e.getMessage(), e);
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error("Failed to get profile"));
        }
    }
    
    /**
     * Déconnexion (suppression du token côté client, nettoyage du contexte côté serveur)
     */
    @Operation(
        summary = "Déconnexion",
        description = "Déconnecter l'utilisateur actuel",
        security = @SecurityRequirement(name = "Bearer Authentication")
    )
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Déconnexion réussie")
    })
    @PostMapping("/deconnexion")
    public ResponseEntity<ApiResponse<Void>> logout() {
        SecurityContextHolder.clearContext();
        return ResponseEntity.ok(ApiResponse.success(null, "Logout successful"));
    }
    
    /**
     * Extract user ID from authentication object
     */
    private Long extractUserIdFromAuthentication(Authentication authentication) {
        // This will be customized based on your security implementation
        // For now, returning a placeholder
        String principal = (String) authentication.getPrincipal();
        return Long.parseLong(principal);
    }
}

