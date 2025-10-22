import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterModule } from '@angular/router';
import { ApplicationService } from '../../../services/application.service';
import { AuthService } from '../../../services/auth.service';
import { CreateApplicationRequest } from '../../../models/application.model';

@Component({
  selector: 'app-application-create',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './application-create.component.html',
  styleUrls: ['./application-create.component.scss']
})
export class ApplicationCreateComponent {
  private applicationService = inject(ApplicationService);
  private authService = inject(AuthService);
  private router = inject(Router);

  loading = false;
  error: string | null = null;

  onSubmit(): void {
    const currentUser = this.authService.getCurrentUser();
    
    if (!currentUser) {
      this.error = 'Utilisateur non authentifié';
      return;
    }

    this.loading = true;
    this.error = null;

    const request: CreateApplicationRequest = {
      candidateId: currentUser.id
    };

    this.applicationService.createApplication(request).subscribe({
      next: (response) => {
        if (response.success && response.data) {
          this.router.navigate(['/applications', response.data.id]);
        } else {
          this.error = response.message || 'Erreur lors de la création';
        }
        this.loading = false;
      },
      error: (err) => {
        this.error = 'Erreur lors de la création de la candidature';
        this.loading = false;
      }
    });
  }
}

