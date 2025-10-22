import { Component, inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router, RouterModule } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { ApplicationService } from '../../../services/application.service';
import { DocumentService } from '../../../services/document.service';
import { Application, ApplicationStatus, UpdateStatusRequest } from '../../../models/application.model';
import { Document, DocumentType } from '../../../models/document.model';

@Component({
  selector: 'app-application-detail',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './application-detail.component.html',
  styleUrls: ['./application-detail.component.scss']
})
export class ApplicationDetailComponent implements OnInit {
  private route = inject(ActivatedRoute);
  private router = inject(Router);
  private applicationService = inject(ApplicationService);
  private documentService = inject(DocumentService);

  application: Application | null = null;
  documents: Document[] = [];
  loading = false;
  error: string | null = null;
  success: string | null = null;

  // Document upload
  selectedFile: File | null = null;
  selectedDocumentType: DocumentType = DocumentType.IDENTITY_CARD;
  uploading = false;

  documentTypes = Object.values(DocumentType);

  ngOnInit(): void {
    const id = this.route.snapshot.paramMap.get('id');
    if (id) {
      this.loadApplication(+id);
      this.loadDocuments(+id);
    }
  }

  loadApplication(id: number): void {
    this.loading = true;
    this.error = null;

    this.applicationService.getApplication(id).subscribe({
      next: (response) => {
        if (response.success && response.data) {
          this.application = response.data;
        }
        this.loading = false;
      },
      error: (err) => {
        this.error = 'Erreur lors du chargement de la candidature';
        this.loading = false;
      }
    });
  }

  loadDocuments(applicationId: number): void {
    this.documentService.getDocumentsByApplication(applicationId).subscribe({
      next: (response) => {
        if (response.success && response.data) {
          this.documents = response.data;
        }
      },
      error: (err) => {
        console.error('Error loading documents:', err);
      }
    });
  }

  onFileSelected(event: any): void {
    const file = event.target.files[0];
    if (file) {
      this.selectedFile = file;
    }
  }

  uploadDocument(): void {
    if (!this.selectedFile || !this.application) {
      return;
    }

    this.uploading = true;
    this.error = null;
    this.success = null;

    this.documentService.uploadDocument(
      this.application.id,
      this.selectedDocumentType,
      this.selectedFile
    ).subscribe({
      next: (response) => {
        if (response.success) {
          this.success = 'Document téléversé avec succès';
          this.selectedFile = null;
          this.loadDocuments(this.application!.id);
        }
        this.uploading = false;
      },
      error: (err) => {
        this.error = 'Erreur lors du téléversement du document';
        this.uploading = false;
      }
    });
  }

  submitApplication(): void {
    if (!this.application) return;

    if (confirm('Êtes-vous sûr de vouloir soumettre cette candidature ?')) {
      this.applicationService.submitApplication(this.application.id).subscribe({
        next: (response) => {
          if (response.success && response.data) {
            this.application = response.data;
            this.success = 'Candidature soumise avec succès';
          }
        },
        error: (err) => {
          this.error = 'Erreur lors de la soumission';
        }
      });
    }
  }

  deleteDocument(documentId: number): void {
    if (confirm('Êtes-vous sûr de vouloir supprimer ce document ?')) {
      this.documentService.deleteDocument(documentId).subscribe({
        next: (response) => {
          if (response.success) {
            this.success = 'Document supprimé avec succès';
            this.loadDocuments(this.application!.id);
          }
        },
        error: (err) => {
          this.error = 'Erreur lors de la suppression du document';
        }
      });
    }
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

  getDocumentTypeLabel(type: DocumentType): string {
    const labels: Record<DocumentType, string> = {
      [DocumentType.IDENTITY_CARD]: 'Carte d\'identité',
      [DocumentType.PASSPORT]: 'Passeport',
      [DocumentType.BIRTH_CERTIFICATE]: 'Acte de naissance',
      [DocumentType.DIPLOMA]: 'Diplôme',
      [DocumentType.TRANSCRIPT]: 'Relevé de notes',
      [DocumentType.PHOTO]: 'Photo',
      [DocumentType.OTHER]: 'Autre'
    };
    return labels[type] || type;
  }
}

