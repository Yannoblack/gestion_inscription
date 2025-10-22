import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, BehaviorSubject, tap } from 'rxjs';
import { Router } from '@angular/router';
import { 
  LoginRequest, 
  RegisterRequest, 
  AuthResponse, 
  User, 
  ApiResponse 
} from '../models/user.model';

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private http = inject(HttpClient);
  private router = inject(Router);
  private readonly API_URL = '/api/authentification';
  
  private currentUserSubject = new BehaviorSubject<User | null>(null);
  public currentUser$ = this.currentUserSubject.asObservable();
  
  private tokenSubject = new BehaviorSubject<string | null>(null);
  public token$ = this.tokenSubject.asObservable();
  
  private tokenCheckInterval: any = null;

  constructor() {
    // Load user from localStorage on service initialization
    const storedUser = localStorage.getItem('currentUser');
    const storedToken = localStorage.getItem('token');
    
    if (storedUser) {
      this.currentUserSubject.next(JSON.parse(storedUser));
    }
    
    if (storedToken) {
      // Vérifier si le token est expiré
      if (this.isTokenExpired(storedToken)) {
        console.warn('Token expiré détecté au démarrage, déconnexion...');
        this.clearAuthData();
      } else {
        this.tokenSubject.next(storedToken);
        // Démarrer la vérification périodique du token
        this.startTokenExpirationCheck();
      }
    }
  }

  register(request: RegisterRequest): Observable<ApiResponse<AuthResponse>> {
    return this.http.post<ApiResponse<AuthResponse>>(`${this.API_URL}/inscription`, request);
  }

  login(request: LoginRequest): Observable<ApiResponse<AuthResponse>> {
    return this.http.post<ApiResponse<AuthResponse>>(`${this.API_URL}/connexion`, request)
      .pipe(
        tap(response => {
          if (response.success && response.data) {
            // Store user and token
            localStorage.setItem('currentUser', JSON.stringify(response.data.user));
            localStorage.setItem('token', response.data.token);
            
            this.currentUserSubject.next(response.data.user);
            this.tokenSubject.next(response.data.token);
            
            // Démarrer la vérification périodique du token
            this.startTokenExpirationCheck();
          }
        })
      );
  }

  logout(): Observable<ApiResponse<void>> {
    return this.http.post<ApiResponse<void>>(`${this.API_URL}/deconnexion`, {})
      .pipe(
        tap(() => {
          // Clear all auth data
          this.clearAuthData();
        })
      );
  }

  getProfile(): Observable<ApiResponse<User>> {
    return this.http.get<ApiResponse<User>>(`${this.API_URL}/profil`);
  }

  getCurrentUserFromBackend(): Observable<ApiResponse<User>> {
    return this.http.get<ApiResponse<User>>(`${this.API_URL}/profil`)
      .pipe(
        tap(response => {
          if (response.success && response.data) {
            localStorage.setItem('currentUser', JSON.stringify(response.data));
            this.currentUserSubject.next(response.data);
          }
        })
      );
  }

  getCurrentUser(): User | null {
    return this.currentUserSubject.value;
  }

  getToken(): string | null {
    return this.tokenSubject.value;
  }

  isAuthenticated(): boolean {
    const token = this.getToken();
    if (!token) return false;
    
    // Vérifier si le token est expiré
    if (this.isTokenExpired(token)) {
      console.warn('Token expiré détecté, déconnexion automatique...');
      this.clearAuthData();
      return false;
    }
    
    return true;
  }
  
  /**
   * Vérifie si le token JWT est expiré
   */
  isTokenExpired(token: string): boolean {
    try {
      const payload = JSON.parse(atob(token.split('.')[1]));
      const expirationDate = new Date(payload.exp * 1000);
      const now = new Date();
      
      // Ajouter une marge de 5 minutes
      const isExpired = expirationDate.getTime() - now.getTime() < 5 * 60 * 1000;
      
      if (isExpired) {
        console.log('Token expirera le:', expirationDate);
        console.log('Date actuelle:', now);
      }
      
      return isExpired;
    } catch (e) {
      console.error('Erreur lors de la vérification du token:', e);
      return true; // En cas d'erreur, considérer le token comme expiré
    }
  }
  
  /**
   * Démarre la vérification périodique de l'expiration du token
   */
  private startTokenExpirationCheck(): void {
    // Vérifier toutes les 5 minutes
    this.tokenCheckInterval = setInterval(() => {
      const token = this.getToken();
      if (token && this.isTokenExpired(token)) {
        console.warn('Token expiré détecté par vérification périodique, déconnexion...');
        this.clearAuthData();
        this.router.navigate(['/auth/login'], { 
          queryParams: { message: 'Session expirée, veuillez vous reconnecter' }
        });
      }
    }, 5 * 60 * 1000); // Toutes les 5 minutes
  }
  
  /**
   * Arrête la vérification périodique du token
   */
  private stopTokenExpirationCheck(): void {
    if (this.tokenCheckInterval) {
      clearInterval(this.tokenCheckInterval);
      this.tokenCheckInterval = null;
    }
  }
  
  /**
   * Nettoie toutes les données d'authentification
   */
  clearAuthData(): void {
    localStorage.removeItem('currentUser');
    localStorage.removeItem('token');
    this.currentUserSubject.next(null);
    this.tokenSubject.next(null);
    this.stopTokenExpirationCheck();
  }
  
  /**
   * Récupère le temps restant avant expiration du token
   */
  getTokenExpirationTime(): Date | null {
    const token = this.getToken();
    if (!token) return null;
    
    try {
      const payload = JSON.parse(atob(token.split('.')[1]));
      return new Date(payload.exp * 1000);
    } catch (e) {
      return null;
    }
  }
}

