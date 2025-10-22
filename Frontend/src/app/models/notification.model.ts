export enum NotificationType {
  APPLICATION_SUBMITTED = 'APPLICATION_SUBMITTED',
  APPLICATION_APPROVED = 'APPLICATION_APPROVED',
  APPLICATION_REJECTED = 'APPLICATION_REJECTED',
  DOCUMENT_VERIFIED = 'DOCUMENT_VERIFIED',
  GENERAL = 'GENERAL'
}

export enum NotificationChannel {
  EMAIL = 'EMAIL',
  SMS = 'SMS',
  PUSH = 'PUSH'
}

export interface Notification {
  id: number;
  userId: number;
  type: NotificationType;
  channel: NotificationChannel;
  payload: any;
  sent: boolean;
  sentAt?: string;
  createdAt: string;
}

export interface SendNotificationRequest {
  userId: number;
  type: NotificationType;
  channel: NotificationChannel;
  payload: any;
}

