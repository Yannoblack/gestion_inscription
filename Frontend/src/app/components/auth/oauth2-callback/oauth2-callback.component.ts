import { Component, inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, ActivatedRoute } from '@angular/router';
import { AuthService } from '../../../services/auth.service';

@Component({
  selector: 'app-oauth2-callback',
  standalone: true,
  imports: [CommonModule],
  template: `
    <div class="min-h-screen bg-gradient-to-br from-primary-50 to-blue-50 flex items-center justify-center">
      <div class="bg-white rounded-2xl shadow-2xl p-12 text-center max-w-md">
        <div *ngIf="loading" class="space-y-4">
          <div class="inline-block">
            <svg class="animate-spin h-16 w-16 text-primary-600" fill="none" viewBox="0 0 24 24">
              <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4"></circle>
              <path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z"></path>
            </svg>
          </div>
          <h2 class="text-2xl font-bold text-gray-900">Connexion en cours...</h2>
          <p class="text-gray-600">Veuillez patienter pendant que nous finalisons votre connexion</p>
        </div>

        <div *ngIf="error" class="space-y-4">
          <svg class="w-16 h-16 text-red-500 mx-auto" fill="currentColor" viewBox="0 0 20 20">
            <path fill-rule="evenodd" d="M10 18a8 8 0 100-16 8 8 0 000 16zM8.707 7.293a1 1 0 00-1.414 1.414L8.586 10l-1.293 1.293a1 1 0 101.414 1.414L10 11.414l1.293 1.293a1 1 0 001.414-1.414L11.414 10l1.293-1.293a1 1 0 00-1.414-1.414L10 8.586 8.707 7.293z" clip-rule="evenodd"/>
          </svg>
          <h2 class="text-2xl font-bold text-gray-900">Erreur de connexion</h2>
          <p class="text-gray-600">{{ error }}</p>
          <button (click)="goToLogin()" class="btn btn-primary mt-4">
            Retour à la connexion
          </button>
        </div>

        <div *ngIf="success" class="space-y-4">
          <svg class="w-16 h-16 text-green-500 mx-auto" fill="currentColor" viewBox="0 0 20 20">
            <path fill-rule="evenodd" d="M10 18a8 8 0 100-16 8 8 0 000 16zm3.707-9.293a1 1 0 00-1.414-1.414L9 10.586 7.707 9.293a1 1 0 00-1.414 1.414l2 2a1 1 0 001.414 0l4-4z" clip-rule="evenodd"/>
          </svg>
          <h2 class="text-2xl font-bold text-gray-900">Connexion réussie !</h2>
          <p class="text-gray-600">Redirection vers votre tableau de bord...</p>
        </div>
      </div>
    </div>
  `,
  styles: []
})
export class OAuth2CallbackComponent implements OnInit {
  private router = inject(Router);
  private route = inject(ActivatedRoute);
  private authService = inject(AuthService);

  loading = true;
  success = false;
  error: string | null = null;

  ngOnInit(): void {
    this.route.queryParams.subscribe(params => {
      const token = params['token'];
      const email = params['email'];
      const provider = params['provider'];

      if (token && email) {
        this.handleOAuth2Success(token, email, provider);
      } else {
        this.error = 'Paramètres OAuth2 manquants. Veuillez réessayer.';
        this.loading = false;
      }
    });
  }

  private handleOAuth2Success(token: string, email: string, provider: string): void {
    console.log(`OAuth2 Success: ${email} via ${provider}`);
    
    // Store token
    localStorage.setItem('token', token);
    localStorage.setItem('email', email);
    
    // Fetch user details
    this.authService.getCurrentUserFromBackend().subscribe({
      next: (response) => {
        if (response.success && response.data) {
          localStorage.setItem('currentUser', JSON.stringify(response.data));
          this.success = true;
          this.loading = false;
          
          // Redirect to dashboard after 1 second
          setTimeout(() => {
            this.router.navigate(['/dashboard']);
          }, 1000);
        } else {
          this.error = 'Impossible de récupérer les informations utilisateur';
          this.loading = false;
        }
      },
      error: (err) => {
        console.error('Error fetching user:', err);
        this.error = 'Erreur lors de la récupération des informations utilisateur';
        this.loading = false;
      }
    });
  }

  goToLogin(): void {
    this.router.navigate(['/auth/login']);
  }
}

