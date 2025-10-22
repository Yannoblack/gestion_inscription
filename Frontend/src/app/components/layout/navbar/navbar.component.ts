import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterModule } from '@angular/router';
import { AuthService } from '../../../services/auth.service';

@Component({
  selector: 'app-navbar',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './navbar.component.html',
  styleUrls: ['./navbar.component.scss']
})
export class NavbarComponent {
  private authService = inject(AuthService);
  private router = inject(Router);

  currentUser$ = this.authService.currentUser$;

  logout(): void {
    // Déconnexion locale immédiate (même si le backend échoue)
    this.authService.clearAuthData();
    this.router.navigate(['/auth/login']);
    
    // Appel backend en arrière-plan (non bloquant)
    this.authService.logout().subscribe({
      next: () => {
        console.log('Déconnexion backend réussie');
      },
      error: (err) => {
        console.warn('Erreur déconnexion backend (ignorée car déjà déconnecté localement):', err);
      }
    });
  }
}

