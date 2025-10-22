import { Routes } from '@angular/router';
import { authGuard } from './guards/auth.guard';

export const routes: Routes = [
  {
    path: '',
    loadComponent: () => import('./components/landing/landing.component').then(m => m.LandingComponent)
  },
  {
    path: 'home',
    loadComponent: () => import('./components/landing/landing.component').then(m => m.LandingComponent)
  },
  {
    path: 'auth/login',
    loadComponent: () => import('./components/auth/login/login.component').then(m => m.LoginComponent)
  },
  {
    path: 'auth/register',
    loadComponent: () => import('./components/auth/register/register.component').then(m => m.RegisterComponent)
  },
  {
    path: 'auth/oauth2/callback',
    loadComponent: () => import('./components/auth/oauth2-callback/oauth2-callback.component').then(m => m.OAuth2CallbackComponent)
  },
  {
    path: 'auth/profile',
    canActivate: [authGuard],
    loadComponent: () => import('./components/auth/profile/profile.component').then(m => m.ProfileComponent)
  },
  {
    path: 'dashboard',
    canActivate: [authGuard],
    loadComponent: () => import('./components/dashboard/dashboard.component').then(m => m.DashboardComponent)
  },
  {
    path: 'applications',
    canActivate: [authGuard],
    children: [
      {
        path: '',
        loadComponent: () => import('./components/applications/application-list/application-list.component').then(m => m.ApplicationListComponent)
      },
      {
        path: 'create',
        loadComponent: () => import('./components/applications/application-form-stepper/application-form-stepper.component').then(m => m.ApplicationFormStepperComponent)
      },
      {
        path: ':id',
        loadComponent: () => import('./components/applications/application-detail/application-detail.component').then(m => m.ApplicationDetailComponent)
      }
    ]
  },
  {
    path: 'notifications',
    canActivate: [authGuard],
    loadComponent: () => import('./components/notifications/notification-list/notification-list.component').then(m => m.NotificationListComponent)
  },
  {
    path: 'help/application-guide',
    canActivate: [authGuard],
    loadComponent: () => import('./components/help/application-guide/application-guide.component').then(m => m.ApplicationGuideComponent)
  },
  {
    path: '**',
    redirectTo: '/dashboard'
  }
];

