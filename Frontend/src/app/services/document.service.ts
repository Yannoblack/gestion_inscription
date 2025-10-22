import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Document, DocumentType } from '../models/document.model';
import { ApiResponse } from '../models/user.model';

@Injectable({
  providedIn: 'root'
})
export class DocumentService {
  private http = inject(HttpClient);
  private readonly API_URL = '/api/documents';

  uploadDocument(applicationId: number, type: DocumentType, file: File): Observable<ApiResponse<Document>> {
    const formData = new FormData();
    formData.append('file', file);
    formData.append('applicationId', applicationId.toString());
    formData.append('type', type);

    return this.http.post<ApiResponse<Document>>(`${this.API_URL}/televerser`, formData);
  }

  getDocument(id: number): Observable<ApiResponse<Document>> {
    return this.http.get<ApiResponse<Document>>(`${this.API_URL}/${id}`);
  }

  getDocumentsByApplication(applicationId: number): Observable<ApiResponse<Document[]>> {
    return this.http.get<ApiResponse<Document[]>>(`${this.API_URL}/candidature/${applicationId}`);
  }

  verifyDocument(id: number): Observable<ApiResponse<Document>> {
    return this.http.post<ApiResponse<Document>>(`${this.API_URL}/${id}/verifier`, {});
  }

  deleteDocument(id: number): Observable<ApiResponse<void>> {
    return this.http.delete<ApiResponse<void>>(`${this.API_URL}/${id}`);
  }
}

