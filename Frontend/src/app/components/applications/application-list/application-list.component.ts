import { Component, inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { ApplicationService } from '../../../services/application.service';
import { Application, ApplicationStatus } from '../../../models/application.model';

@Component({
  selector: 'app-application-list',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './application-list.component.html',
  styleUrls: ['./application-list.component.scss']
})
export class ApplicationListComponent implements OnInit {
  private applicationService = inject(ApplicationService);

  applications: Application[] = [];
  loading = false;
  error: string | null = null;

  ngOnInit(): void {
    this.loadApplications();
  }

  loadApplications(): void {
    this.loading = true;
    this.error = null;

    this.applicationService.getAllApplications().subscribe({
      next: (response) => {
        if (response.success && response.data) {
          this.applications = response.data;
        }
        this.loading = false;
      },
      error: (err) => {
        this.error = 'Erreur lors du chargement des candidatures';
        this.loading = false;
      }
    });
  }

  getStatusClass(status: ApplicationStatus): string {
    const statusMap: Record<ApplicationStatus, string> = {
      [ApplicationStatus.DRAFT]: 'badge-secondary',
      [ApplicationStatus.PREVALIDATED]: 'badge-info',
      [ApplicationStatus.IN_REVIEW]: 'badge-warning',
      [ApplicationStatus.APPROVED]: 'badge-success',
      [ApplicationStatus.REJECTED]: 'badge-danger'
    };
    return statusMap[status] || 'badge-secondary';
  }

  getStatusLabel(status: ApplicationStatus): string {
    const statusLabels: Record<ApplicationStatus, string> = {
      [ApplicationStatus.DRAFT]: 'Brouillon',
      [ApplicationStatus.PREVALIDATED]: 'Pré-validée',
      [ApplicationStatus.IN_REVIEW]: 'En révision',
      [ApplicationStatus.APPROVED]: 'Approuvée',
      [ApplicationStatus.REJECTED]: 'Rejetée'
    };
    return statusLabels[status] || status;
  }
}

