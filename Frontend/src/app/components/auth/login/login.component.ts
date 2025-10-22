import { Component, inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterModule, ActivatedRoute } from '@angular/router';
import { AuthService } from '../../../services/auth.service';
import { RecaptchaService } from '../../../services/recaptcha.service';
import { LoginRequest } from '../../../models/user.model';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.scss']
})
export class LoginComponent implements OnInit {
  private authService = inject(AuthService);
  private recaptchaService = inject(RecaptchaService);
  private router = inject(Router);
  private route = inject(ActivatedRoute);

  loginRequest: LoginRequest = {
    email: '',
    password: ''
  };

  loading = false;
  error: string | null = null;
  recaptchaToken: string | null = null;
  
  private readonly API_URL = 'http://localhost:8080';

  ngOnInit(): void {
    // Check for OAuth2 error in query params
    this.route.queryParams.subscribe(params => {
      if (params['error']) {
        this.error = this.getErrorMessage(params['error']);
      }
    });
  }

  onSubmit(): void {
    if (!this.loginRequest.email || !this.loginRequest.password) {
      this.error = 'Veuillez remplir tous les champs';
      return;
    }

    this.loading = true;
    this.error = null;

    // Execute reCAPTCHA first
    this.recaptchaService.execute('login').subscribe({
      next: (token) => {
        this.recaptchaToken = token;
        console.log('reCAPTCHA validation successful');
        
        // Proceed with login
        this.performLogin();
      },
      error: (err) => {
        console.error('reCAPTCHA error:', err);
        this.error = 'Erreur de vérification CAPTCHA. Veuillez réessayer.';
        this.loading = false;
      }
    });
  }

  private performLogin(): void {
    this.authService.login(this.loginRequest).subscribe({
      next: (response) => {
        if (response.success) {
          this.router.navigate(['/dashboard']);
        } else {
          this.error = response.message || 'Erreur de connexion';
        }
        this.loading = false;
      },
      error: (err) => {
        this.error = 'Identifiants invalides';
        this.loading = false;
      }
    });
  }

  getGoogleLoginUrl(): string {
    return `${this.API_URL}/oauth2/authorization/google`;
  }

  getMicrosoftLoginUrl(): string {
    return `${this.API_URL}/oauth2/authorization/microsoft`;
  }

  private getErrorMessage(errorCode: string): string {
    const errorMessages: { [key: string]: string } = {
      'oauth2_failed': 'Échec de l\'authentification OAuth2. Veuillez réessayer.',
      'oauth2_error': 'Une erreur s\'est produite lors de l\'authentification.',
      'access_denied': 'Accès refusé. Vous devez autoriser l\'accès pour continuer.',
      'server_error': 'Erreur serveur. Veuillez réessayer plus tard.'
    };
    return errorMessages[errorCode] || 'Une erreur s\'est produite lors de la connexion.';
  }
}

