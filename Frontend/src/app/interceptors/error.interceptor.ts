import { HttpInterceptorFn } from '@angular/common/http';
import { inject } from '@angular/core';
import { Router } from '@angular/router';
import { catchError, throwError } from 'rxjs';
import { AuthService } from '../services/auth.service';

export const errorInterceptor: HttpInterceptorFn = (req, next) => {
  const router = inject(Router);
  const authService = inject(AuthService);

  return next(req).pipe(
    catchError(err => {
      // Gérer les erreurs d'authentification (401) et d'autorisation (403)
      if (err.status === 401 || err.status === 403) {
        // Auto logout if 401/403 response returned from api
        console.warn(`Erreur ${err.status} détectée, déconnexion automatique...`);
        authService.clearAuthData();
        router.navigate(['/auth/login'], {
          queryParams: { 
            message: err.status === 401 
              ? 'Session expirée, veuillez vous reconnecter' 
              : 'Accès refusé, veuillez vous reconnecter'
          }
        });
      }

      const error = err.error?.message || err.statusText;
      console.error('HTTP Error:', error);
      return throwError(() => err);
    })
  );
};

