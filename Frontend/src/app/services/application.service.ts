import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { 
  Application, 
  CreateApplicationRequest, 
  UpdateStatusRequest 
} from '../models/application.model';
import { ApiResponse } from '../models/user.model';

@Injectable({
  providedIn: 'root'
})
export class ApplicationService {
  private http = inject(HttpClient);
  private readonly API_URL = '/api/candidatures';

  createApplication(request: CreateApplicationRequest): Observable<ApiResponse<Application>> {
    return this.http.post<ApiResponse<Application>>(this.API_URL, request);
  }

  getApplication(id: number): Observable<ApiResponse<Application>> {
    return this.http.get<ApiResponse<Application>>(`${this.API_URL}/${id}`);
  }

  getAllApplications(): Observable<ApiResponse<Application[]>> {
    return this.http.get<ApiResponse<Application[]>>(this.API_URL);
  }

  submitApplication(id: number): Observable<ApiResponse<Application>> {
    return this.http.post<ApiResponse<Application>>(`${this.API_URL}/${id}/soumettre`, {});
  }

  updateApplicationStatus(id: number, request: UpdateStatusRequest): Observable<ApiResponse<Application>> {
    return this.http.put<ApiResponse<Application>>(`${this.API_URL}/${id}/statut`, request);
  }
}

