import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterModule } from '@angular/router';
import { AuthService } from '../../../services/auth.service';
import { RegisterRequest } from '../../../models/user.model';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './register.component.html',
  styleUrls: ['./register.component.scss']
})
export class RegisterComponent {
  private authService = inject(AuthService);
  private router = inject(Router);

  registerRequest: RegisterRequest = {
    email: '',
    password: '',
    firstName: '',
    lastName: '',
    phone: ''
  };

  confirmPassword = '';
  loading = false;
  error: string | null = null;
  success: string | null = null;

  onSubmit(): void {
    this.error = null;
    this.success = null;

    // Validation
    if (!this.registerRequest.email || !this.registerRequest.password || 
        !this.registerRequest.firstName || !this.registerRequest.lastName) {
      this.error = 'Veuillez remplir tous les champs obligatoires';
      return;
    }

    if (this.registerRequest.password !== this.confirmPassword) {
      this.error = 'Les mots de passe ne correspondent pas';
      return;
    }

    if (this.registerRequest.password.length < 8) {
      this.error = 'Le mot de passe doit contenir au moins 8 caractères';
      return;
    }

    this.loading = true;

    this.authService.register(this.registerRequest).subscribe({
      next: (response) => {
        if (response.success) {
          this.success = 'Inscription réussie ! Redirection vers la connexion...';
          setTimeout(() => {
            this.router.navigate(['/auth/login']);
          }, 2000);
        } else {
          this.error = response.message || 'Erreur lors de l\'inscription';
        }
        this.loading = false;
      },
      error: (err) => {
        this.error = err.error?.message || 'Erreur lors de l\'inscription';
        this.loading = false;
      }
    });
  }
}

