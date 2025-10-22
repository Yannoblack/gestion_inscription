export enum ApplicationStatus {
  DRAFT = 'DRAFT',
  PREVALIDATED = 'PREVALIDATED',
  IN_REVIEW = 'IN_REVIEW',
  APPROVED = 'APPROVED',
  REJECTED = 'REJECTED'
}

export interface Application {
  id: number;
  candidateId: number;
  status: ApplicationStatus;
  submittedAt?: string;
  updatedAt?: string;
  priority?: number;
  stepCompleted?: number;
  createdAt?: string;
}

export interface CreateApplicationRequest {
  candidateId: number;
}

export interface UpdateStatusRequest {
  status: ApplicationStatus;
  reason?: string;
}

