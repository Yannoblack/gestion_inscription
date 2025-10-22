import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Notification, SendNotificationRequest } from '../models/notification.model';
import { ApiResponse } from '../models/user.model';

@Injectable({
  providedIn: 'root'
})
export class NotificationService {
  private http = inject(HttpClient);
  private readonly API_URL = '/api/notifications';

  sendNotification(request: SendNotificationRequest): Observable<ApiResponse<Notification>> {
    return this.http.post<ApiResponse<Notification>>(`${this.API_URL}/envoyer`, request);
  }

  getNotification(id: number): Observable<ApiResponse<Notification>> {
    return this.http.get<ApiResponse<Notification>>(`${this.API_URL}/${id}`);
  }

  getUserNotifications(userId: number): Observable<ApiResponse<Notification[]>> {
    return this.http.get<ApiResponse<Notification[]>>(`${this.API_URL}/utilisateur/${userId}`);
  }
}

