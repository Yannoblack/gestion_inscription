export enum DocumentType {
  IDENTITY_CARD = 'IDENTITY_CARD',
  PASSPORT = 'PASSPORT',
  BIRTH_CERTIFICATE = 'BIRTH_CERTIFICATE',
  DIPLOMA = 'DIPLOMA',
  TRANSCRIPT = 'TRANSCRIPT',
  PHOTO = 'PHOTO',
  OTHER = 'OTHER'
}

export interface Document {
  id: number;
  applicationId: number;
  type: DocumentType;
  fileName: string;
  fileUrl: string;
  fileSize: number;
  contentType: string;
  verified: boolean;
  uploadedAt: string;
}

export interface UploadDocumentRequest {
  applicationId: number;
  type: DocumentType;
  file: File;
}

