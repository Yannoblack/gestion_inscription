import { Component, inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { NotificationService } from '../../../services/notification.service';
import { AuthService } from '../../../services/auth.service';
import { Notification } from '../../../models/notification.model';

@Component({
  selector: 'app-notification-list',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './notification-list.component.html',
  styleUrls: ['./notification-list.component.scss']
})
export class NotificationListComponent implements OnInit {
  private notificationService = inject(NotificationService);
  private authService = inject(AuthService);

  notifications: Notification[] = [];
  loading = false;
  error: string | null = null;

  ngOnInit(): void {
    this.loadNotifications();
  }

  loadNotifications(): void {
    const currentUser = this.authService.getCurrentUser();
    
    if (!currentUser) {
      this.error = 'Utilisateur non authentifié';
      return;
    }

    this.loading = true;
    this.error = null;

    this.notificationService.getUserNotifications(currentUser.id).subscribe({
      next: (response) => {
        if (response.success && response.data) {
          this.notifications = response.data;
        }
        this.loading = false;
      },
      error: (err) => {
        this.error = 'Erreur lors du chargement des notifications';
        this.loading = false;
      }
    });
  }

  getChannelIcon(channel: string): string {
    const icons: Record<string, string> = {
      'EMAIL': '📧',
      'SMS': '💬',
      'PUSH': '🔔'
    };
    return icons[channel] || '📄';
  }
}

