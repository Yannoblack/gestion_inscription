import { Component, inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule, FormArray } from '@angular/forms';
import { Router, RouterModule } from '@angular/router';
import { ApplicationService } from '../../../services/application.service';
import { DocumentService } from '../../../services/document.service';
import { AuthService } from '../../../services/auth.service';
import { DocumentType } from '../../../models/document.model';

@Component({
  selector: 'app-application-form-stepper',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, RouterModule],
  templateUrl: './application-form-stepper.component.html',
  styleUrls: ['./application-form-stepper.component.scss']
})
export class ApplicationFormStepperComponent implements OnInit {
  private fb = inject(FormBuilder);
  private applicationService = inject(ApplicationService);
  private documentService = inject(DocumentService);
  private authService = inject(AuthService);
  private router = inject(Router);

  currentStep = 1;
  totalSteps = 5;
  loading = false;
  error: string | null = null;
  applicationId: number | null = null;

  // Forms for each step
  step1Form!: FormGroup;
  step2Form!: FormGroup;
  step3Form!: FormGroup;
  step4Form!: FormGroup;
  step5Form!: FormGroup;

  // Document previews
  documentPreviews: { [key: string]: string | ArrayBuffer | null } = {};

  // Nationalities list
  nationalities = [
    'Française', 'Algérienne', 'Marocaine', 'Tunisienne', 'Sénégalaise', 
    'Ivoirienne', 'Camerounaise', 'Congolaise', 'Gabonaise', 'Malienne',
    'Autre'
  ];

  // ID Types
  idTypes = [
    { value: 'CNI', label: 'Carte Nationale d\'Identité' },
    { value: 'PASSPORT', label: 'Passeport' },
    { value: 'BIRTH_CERTIFICATE', label: 'Acte de naissance' }
  ];

  ngOnInit(): void {
    this.initializeForms();
    this.setupAutoSave();
    this.loadSavedData();
  }

  initializeForms(): void {
    // Step 1: Informations Personnelles
    this.step1Form = this.fb.group({
      lastName: ['', [Validators.required, Validators.pattern(/^[a-zA-ZÀ-ÿ\s-]+$/)]],
      firstNames: this.fb.array([
        this.fb.control('', [Validators.required, Validators.pattern(/^[a-zA-ZÀ-ÿ\s-]+$/)])
      ]),
      gender: ['', Validators.required],
      birthDate: ['', [Validators.required, this.minimumAgeValidator(16)]],
      nationality: ['', Validators.required],
      idType: ['', Validators.required],
      idNumber: ['', Validators.required]
    });

    // Step 2: Documents Officiels
    this.step2Form = this.fb.group({
      baccalaureateFile: [null, Validators.required],
      higherDiplomas: this.fb.array([]),
      idCardFront: [null, Validators.required],
      idCardBack: [null, Validators.required],
      birthCertificate: [null, Validators.required],
      photo: [null, Validators.required]
    });

    // Step 3: Parcours Académique
    this.step3Form = this.fb.group({
      lastInstitution: ['', Validators.required],
      specialization: ['', Validators.required],
      studyPeriodStart: ['', Validators.required],
      studyPeriodEnd: ['', Validators.required],
      level: ['', Validators.required]
    });

    // Step 4: Coordonnées
    this.step4Form = this.fb.group({
      email: ['', [Validators.required, Validators.email]],
      emailConfirm: ['', [Validators.required, Validators.email]],
      phone: ['', [Validators.required, Validators.pattern(/^[\+]?[0-9]{8,15}$/)]],
      address: this.fb.group({
        street: ['', Validators.required],
        city: ['', Validators.required],
        postalCode: ['', Validators.required],
        country: ['', Validators.required]
      }),
      emergencyContact: this.fb.group({
        name: ['', Validators.required],
        relationship: ['', Validators.required],
        phone: ['', [Validators.required, Validators.pattern(/^[\+]?[0-9]{8,15}$/)]]
      })
    });

    // Step 5: Révision et Confirmation
    this.step5Form = this.fb.group({
      termsAccepted: [false, Validators.requiredTrue],
      dataProcessingAccepted: [false, Validators.requiredTrue]
    });
  }

  // Dynamic FirstNames Array
  get firstNamesArray(): FormArray {
    return this.step1Form.get('firstNames') as FormArray;
  }

  addFirstName(): void {
    if (this.firstNamesArray.length < 5) {
      this.firstNamesArray.push(
        this.fb.control('', [Validators.required, Validators.pattern(/^[a-zA-ZÀ-ÿ\s-]+$/)])
      );
    }
  }

  removeFirstName(index: number): void {
    if (this.firstNamesArray.length > 1) {
      this.firstNamesArray.removeAt(index);
    }
  }

  // Higher Diplomas Array
  get higherDiplomasArray(): FormArray {
    return this.step2Form.get('higherDiplomas') as FormArray;
  }

  addDiploma(): void {
    this.higherDiplomasArray.push(this.fb.control(null));
  }

  removeDiploma(index: number): void {
    this.higherDiplomasArray.removeAt(index);
  }

  // Age Validator
  minimumAgeValidator(minAge: number) {
    return (control: any) => {
      if (!control.value) return null;
      
      const birthDate = new Date(control.value);
      const today = new Date();
      const age = today.getFullYear() - birthDate.getFullYear();
      
      if (age < minAge) {
        return { minimumAge: { requiredAge: minAge, actualAge: age } };
      }
      
      return null;
    };
  }

  // File handling
  onFileSelect(event: Event, fieldName: string): void {
    const input = event.target as HTMLInputElement;
    if (input.files && input.files.length > 0) {
      const file = input.files[0];
      
      // Validate file size (5MB max)
      if (file.size > 5242880) {
        this.error = 'Le fichier ne doit pas dépasser 5 Mo';
        return;
      }

      // Validate file type
      const allowedTypes = ['application/pdf', 'image/jpeg', 'image/png', 'image/jpg'];
      if (!allowedTypes.includes(file.type)) {
        this.error = 'Format de fichier non autorisé. Utilisez PDF, JPG ou PNG';
        return;
      }

      // Set file in form
      this.step2Form.patchValue({ [fieldName]: file });

      // Generate preview
      const reader = new FileReader();
      reader.onload = (e) => {
        this.documentPreviews[fieldName] = e.target?.result || null;
      };
      reader.readAsDataURL(file);
    }
  }

  // Navigation
  nextStep(): void {
    if (this.validateCurrentStep()) {
      if (this.currentStep < this.totalSteps) {
        this.currentStep++;
        this.saveFormData();
      }
    }
  }

  previousStep(): void {
    if (this.currentStep > 1) {
      this.currentStep--;
    }
  }

  goToStep(step: number): void {
    if (step <= this.currentStep || this.isStepCompleted(step - 1)) {
      this.currentStep = step;
    }
  }

  validateCurrentStep(): boolean {
    let currentForm: FormGroup;

    switch (this.currentStep) {
      case 1: currentForm = this.step1Form; break;
      case 2: currentForm = this.step2Form; break;
      case 3: currentForm = this.step3Form; break;
      case 4: currentForm = this.step4Form; break;
      case 5: currentForm = this.step5Form; break;
      default: return false;
    }

    if (currentForm.invalid) {
      currentForm.markAllAsTouched();
      this.error = 'Veuillez remplir tous les champs obligatoires correctement';
      return false;
    }

    this.error = null;
    return true;
  }

  isStepCompleted(step: number): boolean {
    switch (step) {
      case 1: return this.step1Form.valid;
      case 2: return this.step2Form.valid;
      case 3: return this.step3Form.valid;
      case 4: return this.step4Form.valid;
      case 5: return this.step5Form.valid;
      default: return false;
    }
  }

  getStepStatus(step: number): string {
    if (step === this.currentStep) return 'active';
    if (this.isStepCompleted(step)) return 'completed';
    return 'inactive';
  }

  // Auto-save
  setupAutoSave(): void {
    // Save every 30 seconds
    setInterval(() => {
      this.saveFormData();
    }, 30000);
  }

  saveFormData(): void {
    const formData = {
      step1: this.step1Form.value,
      step3: this.step3Form.value,
      step4: this.step4Form.value,
      currentStep: this.currentStep
    };
    localStorage.setItem('applicationFormData', JSON.stringify(formData));
  }

  loadSavedData(): void {
    const savedData = localStorage.getItem('applicationFormData');
    if (savedData) {
      try {
        const data = JSON.parse(savedData);
        this.step1Form.patchValue(data.step1 || {});
        this.step3Form.patchValue(data.step3 || {});
        this.step4Form.patchValue(data.step4 || {});
        this.currentStep = data.currentStep || 1;
      } catch (e) {
        console.error('Error loading saved data:', e);
      }
    }
  }

  // Final submission
  async onSubmit(): Promise<void> {
    if (!this.validateCurrentStep()) {
      return;
    }

    this.loading = true;
    this.error = null;

    try {
      const currentUser = this.authService.getCurrentUser();
      if (!currentUser) {
        this.error = 'Utilisateur non authentifié';
        this.loading = false;
        return;
      }

      // Create application
      const applicationResponse = await this.applicationService.createApplication({
        candidateId: currentUser.id
      }).toPromise();

      if (applicationResponse?.success && applicationResponse.data) {
        this.applicationId = applicationResponse.data.id;

        // Upload documents
        await this.uploadDocuments();

        // Clear saved data
        localStorage.removeItem('applicationFormData');

        // Navigate to success page
        this.router.navigate(['/applications', this.applicationId]);
      } else {
        this.error = 'Erreur lors de la création de la candidature';
      }
    } catch (error) {
      console.error('Error submitting application:', error);
      this.error = 'Une erreur est survenue lors de la soumission';
    } finally {
      this.loading = false;
    }
  }

  private async uploadDocuments(): Promise<void> {
    if (!this.applicationId) return;

    const files = this.step2Form.value;
    const documentsToUpload: { file: File; type: DocumentType }[] = [
      { file: files.baccalaureateFile, type: DocumentType.DIPLOMA },
      { file: files.idCardFront, type: DocumentType.IDENTITY_CARD },
      { file: files.idCardBack, type: DocumentType.IDENTITY_CARD },
      { file: files.birthCertificate, type: DocumentType.BIRTH_CERTIFICATE },
      { file: files.photo, type: DocumentType.PHOTO },
      ...files.higherDiplomas.map((file: File, index: number) => ({
        file,
        type: DocumentType.DIPLOMA
      }))
    ];

    for (const doc of documentsToUpload) {
      if (doc.file) {
        try {
          await this.documentService.uploadDocument(this.applicationId, doc.type, doc.file).toPromise();
        } catch (error) {
          console.error(`Error uploading ${doc.type}:`, error);
        }
      }
    }
  }

  getProgressPercentage(): number {
    return Math.round((this.currentStep / this.totalSteps) * 100);
  }
}

