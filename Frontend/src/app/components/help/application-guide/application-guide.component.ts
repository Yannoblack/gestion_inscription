import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';

@Component({
  selector: 'app-application-guide',
  standalone: true,
  imports: [CommonModule],
  template: `
    <div class="min-h-screen bg-gradient-to-br from-blue-50 to-indigo-100">
      <div class="container py-8">
        <!-- Header -->
        <div class="text-center mb-8">
          <h1 class="text-4xl font-bold text-gray-900 mb-4">
            📚 Guide d'utilisation - Candidature
          </h1>
          <p class="text-xl text-gray-600">
            Apprenez à compléter votre candidature étape par étape
          </p>
        </div>

        <!-- Progress Steps -->
        <div class="mb-8">
          <div class="flex items-center justify-center space-x-4">
            <div *ngFor="let step of steps; let i = index" class="flex items-center">
              <div class="flex items-center justify-center w-10 h-10 rounded-full border-2 border-primary-600 bg-primary-600 text-white font-bold">
                {{ i + 1 }}
              </div>
              <div class="ml-3">
                <p class="font-semibold text-gray-900">{{ step.title }}</p>
                <p class="text-sm text-gray-500">{{ step.description }}</p>
              </div>
              <div *ngIf="i < steps.length - 1" class="w-8 h-0.5 bg-gray-300 mx-4"></div>
            </div>
          </div>
        </div>

        <!-- Detailed Steps -->
        <div class="grid grid-cols-1 lg:grid-cols-2 gap-8">
          <div *ngFor="let step of steps; let i = index" class="card">
            <div class="flex items-start space-x-4">
              <div class="flex-shrink-0">
                <div class="w-12 h-12 bg-primary-100 rounded-lg flex items-center justify-center">
                  <span class="text-2xl">{{ step.icon }}</span>
                </div>
              </div>
              <div class="flex-1">
                <h3 class="text-xl font-semibold text-gray-900 mb-2">
                  Étape {{ i + 1 }}: {{ step.title }}
                </h3>
                <p class="text-gray-600 mb-4">{{ step.description }}</p>
                
                <div class="space-y-3">
                  <div *ngFor="let action of step.actions" class="flex items-start space-x-3">
                    <div class="w-2 h-2 bg-primary-600 rounded-full mt-2 flex-shrink-0"></div>
                    <p class="text-sm text-gray-700">{{ action }}</p>
                  </div>
                </div>

                <div *ngIf="step.tips && step.tips.length > 0" class="mt-4 p-4 bg-yellow-50 rounded-lg">
                  <h4 class="font-semibold text-yellow-800 mb-2">💡 Conseils :</h4>
                  <ul class="space-y-1">
                    <li *ngFor="let tip of step.tips" class="text-sm text-yellow-700">
                      • {{ tip }}
                    </li>
                  </ul>
                </div>

                <div *ngIf="step.warnings && step.warnings.length > 0" class="mt-4 p-4 bg-red-50 rounded-lg">
                  <h4 class="font-semibold text-red-800 mb-2">⚠️ Attention :</h4>
                  <ul class="space-y-1">
                    <li *ngFor="let warning of step.warnings" class="text-sm text-red-700">
                      • {{ warning }}
                    </li>
                  </ul>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- Quick Actions -->
        <div class="mt-12 text-center">
          <div class="bg-white rounded-2xl shadow-lg p-8">
            <h2 class="text-2xl font-bold text-gray-900 mb-4">🚀 Prêt à commencer ?</h2>
            <p class="text-gray-600 mb-6">
              Maintenant que vous connaissez le processus, créez votre première candidature
            </p>
            <div class="flex flex-col sm:flex-row gap-4 justify-center">
              <button (click)="startApplication()" class="btn btn-primary btn-lg">
                <svg class="w-5 h-5 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 4v16m8-8H4"/>
                </svg>
                Créer une candidature
              </button>
              <button (click)="goToDashboard()" class="btn btn-secondary btn-lg">
                <svg class="w-5 h-5 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 7v10a2 2 0 002 2h14a2 2 0 002-2V9a2 2 0 00-2-2H5a2 2 0 00-2-2z"/>
                </svg>
                Retour au tableau de bord
              </button>
            </div>
          </div>
        </div>

        <!-- FAQ Section -->
        <div class="mt-12">
          <h2 class="text-3xl font-bold text-gray-900 text-center mb-8">❓ Questions fréquentes</h2>
          <div class="grid grid-cols-1 md:grid-cols-2 gap-6">
            <div *ngFor="let faq of faqs" class="card">
              <h3 class="text-lg font-semibold text-gray-900 mb-2">{{ faq.question }}</h3>
              <p class="text-gray-600">{{ faq.answer }}</p>
            </div>
          </div>
        </div>
      </div>
    </div>
  `,
  styles: []
})
export class ApplicationGuideComponent {
  private router = inject(Router);

  steps = [
    {
      icon: '📝',
      title: 'Informations personnelles',
      description: 'Renseignez vos données personnelles et de contact',
      actions: [
        'Remplissez votre nom complet',
        'Indiquez votre adresse email',
        'Ajoutez votre numéro de téléphone',
        'Sélectionnez votre date de naissance',
        'Choisissez votre nationalité'
      ],
      tips: [
        'Vérifiez l\'orthographe de votre nom',
        'Utilisez une adresse email valide et accessible',
        'Le numéro de téléphone doit être actif'
      ],
      warnings: [
        'Ces informations ne pourront plus être modifiées après soumission'
      ]
    },
    {
      icon: '📄',
      title: 'Documents requis',
      description: 'Téléchargez tous les documents nécessaires',
      actions: [
        'Photo d\'identité récente',
        'Pièce d\'identité (carte d\'identité ou passeport)',
        'Acte de naissance',
        'Diplômes et relevés de notes',
        'Autres documents justificatifs'
      ],
      tips: [
        'Scannez les documents en haute qualité',
        'Formats acceptés : PDF, JPG, PNG',
        'Taille maximale : 5MB par fichier',
        'Assurez-vous que les documents sont lisibles'
      ],
      warnings: [
        'Documents manquants = candidature incomplète',
        'Documents illisibles seront rejetés'
      ]
    },
    {
      icon: '✍️',
      title: 'Rédaction de la candidature',
      description: 'Rédigez votre lettre de motivation et complétez le formulaire',
      actions: [
        'Rédigez une lettre de motivation personnalisée',
        'Décrivez votre parcours académique',
        'Expliquez vos motivations',
        'Mentionnez vos projets professionnels',
        'Relisez et corrigez votre texte'
      ],
      tips: [
        'Soyez authentique et personnel',
        'Respectez la limite de caractères',
        'Utilisez un langage professionnel',
        'Faites relire par une personne de confiance'
      ],
      warnings: [
        'Le plagiat est strictement interdit',
        'Respectez les délais de soumission'
      ]
    },
    {
      icon: '🔍',
      title: 'Vérification et soumission',
      description: 'Vérifiez tous les éléments avant de soumettre votre candidature',
      actions: [
        'Relisez toutes les informations saisies',
        'Vérifiez que tous les documents sont téléchargés',
        'Contrôlez l\'orthographe et la grammaire',
        'Sauvegardez une copie de votre candidature',
        'Soumettez votre candidature'
      ],
      tips: [
        'Prenez votre temps pour la vérification',
        'Demandez à quelqu\'un de relire si possible',
        'Gardez une copie de tous vos documents'
      ],
      warnings: [
        'Une fois soumise, la candidature ne peut plus être modifiée',
        'Assurez-vous d\'être satisfait avant de soumettre'
      ]
    }
  ];

  faqs = [
    {
      question: 'Combien de temps ai-je pour compléter ma candidature ?',
      answer: 'Vous avez jusqu\'à la date limite de candidature indiquée. Il est recommandé de soumettre au moins 48h avant la fermeture.'
    },
    {
      question: 'Puis-je modifier ma candidature après soumission ?',
      answer: 'Non, une fois soumise, votre candidature ne peut plus être modifiée. Vérifiez bien tous les éléments avant de soumettre.'
    },
    {
      question: 'Quels formats de fichiers sont acceptés ?',
      answer: 'Nous acceptons les formats PDF, JPG et PNG. La taille maximale est de 5MB par fichier.'
    },
    {
      question: 'Comment savoir si ma candidature a été reçue ?',
      answer: 'Vous recevrez un email de confirmation immédiatement après soumission. Vous pouvez aussi consulter le statut dans votre tableau de bord.'
    },
    {
      question: 'Que faire si j\'ai un problème technique ?',
      answer: 'Contactez le support technique via l\'adresse email fournie ou utilisez le formulaire de contact sur le site.'
    },
    {
      question: 'Puis-je sauvegarder ma candidature en cours ?',
      answer: 'Oui, vous pouvez sauvegarder votre candidature à tout moment et la reprendre plus tard. Seule la soumission finale est définitive.'
    }
  ];

  startApplication(): void {
    this.router.navigate(['/applications/create']);
  }

  goToDashboard(): void {
    this.router.navigate(['/dashboard']);
  }
}
