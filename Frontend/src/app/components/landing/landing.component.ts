import { Component, OnInit, HostListener } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';

@Component({
  selector: 'app-landing',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './landing.component.html',
  styleUrls: ['./landing.component.scss']
})
export class LandingComponent implements OnInit {
  isScrolled = false;
  
  features = [
    {
      icon: '📝',
      title: 'Inscription Simplifiée',
      description: 'Formulaire intelligent en 5 étapes pour une inscription rapide et efficace'
    },
    {
      icon: '📄',
      title: 'Gestion de Documents',
      description: 'Upload sécurisé avec vérification OCR automatique et détection de doublons'
    },
    {
      icon: '🔔',
      title: 'Notifications Temps Réel',
      description: 'Restez informé à chaque étape via email, SMS et notifications in-app'
    },
    {
      icon: '🔒',
      title: 'Sécurité Renforcée',
      description: 'Authentification JWT, OAuth2 et chiffrement des données sensibles'
    },
    {
      icon: '📊',
      title: 'Tableau de Bord',
      description: 'Suivez l\'évolution de vos candidatures avec des statistiques détaillées'
    },
    {
      icon: '⚡',
      title: 'Pré-validation Rapide',
      description: 'Validation automatique en 2 minutes avec OCR et détection de fraude'
    }
  ];

  steps = [
    {
      number: '01',
      title: 'Créez votre compte',
      description: 'Inscription rapide avec email ou via Google/Microsoft',
      icon: '👤'
    },
    {
      number: '02',
      title: 'Remplissez le formulaire',
      description: 'Complétez les 5 étapes avec sauvegarde automatique',
      icon: '📝'
    },
    {
      number: '03',
      title: 'Uploadez vos documents',
      description: 'Téléversez vos documents avec aperçu instantané',
      icon: '📤'
    },
    {
      number: '04',
      title: 'Validation automatique',
      description: 'Vérification instantanée via OCR et IA',
      icon: '✅'
    }
  ];

  stats = [
    { value: '10,000+', label: 'Candidatures traitées' },
    { value: '95%', label: 'Taux de satisfaction' },
    { value: '2 min', label: 'Temps de pré-validation' },
    { value: '24/7', label: 'Support disponible' }
  ];

  testimonials = [
    {
      name: 'Marie Dupont',
      role: 'Étudiante',
      content: 'Interface intuitive et process ultra-rapide ! J\'ai soumis ma candidature en moins de 15 minutes.',
      avatar: '👩'
    },
    {
      name: 'Jean Martin',
      role: 'Candidat',
      content: 'La sauvegarde automatique m\'a sauvé la vie. Plus besoin de tout recommencer !',
      avatar: '👨'
    },
    {
      name: 'Sophie Bernard',
      role: 'Étudiante',
      content: 'Les notifications en temps réel sont géniales. Je suis toujours au courant de l\'avancement.',
      avatar: '👩'
    }
  ];

  ngOnInit(): void {
    // Scroll animations
    this.observeElements();
  }

  @HostListener('window:scroll', [])
  onWindowScroll() {
    this.isScrolled = window.pageYOffset > 50;
  }

  private observeElements(): void {
    if (typeof IntersectionObserver === 'undefined') return;

    const observer = new IntersectionObserver(
      (entries) => {
        entries.forEach((entry) => {
          if (entry.isIntersecting) {
            entry.target.classList.add('animate-in');
          }
        });
      },
      { threshold: 0.1 }
    );

    setTimeout(() => {
      document.querySelectorAll('.animate-on-scroll').forEach((el) => {
        observer.observe(el);
      });
    }, 100);
  }

  scrollToSection(sectionId: string): void {
    const element = document.getElementById(sectionId);
    if (element) {
      element.scrollIntoView({ behavior: 'smooth' });
    }
  }
}

