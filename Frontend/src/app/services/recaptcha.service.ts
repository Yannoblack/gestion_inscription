import { Injectable } from '@angular/core';
import { Observable, from } from 'rxjs';

declare global {
  interface Window {
    grecaptcha: any;
  }
}

@Injectable({
  providedIn: 'root'
})
export class RecaptchaService {
  private readonly SITE_KEY = '6LeIxAcTAAAAAJcZVRqyHh71UMIEGNQ_MXjiZKhI'; // Test key from Google
  private scriptLoaded = false;

  constructor() {
    this.loadRecaptchaScript();
  }

  private loadRecaptchaScript(): void {
    if (this.scriptLoaded) return;

    const script = document.createElement('script');
    script.src = `https://www.google.com/recaptcha/api.js?render=${this.SITE_KEY}`;
    script.async = true;
    script.defer = true;
    document.head.appendChild(script);
    
    script.onload = () => {
      this.scriptLoaded = true;
      console.log('reCAPTCHA script loaded successfully');
    };
  }

  execute(action: string = 'login'): Observable<string> {
    return from(
      new Promise<string>((resolve, reject) => {
        if (!this.scriptLoaded || !window.grecaptcha) {
          console.warn('reCAPTCHA not loaded yet, retrying...');
          setTimeout(() => {
            this.execute(action).subscribe(resolve, reject);
          }, 500);
          return;
        }

        window.grecaptcha.ready(() => {
          window.grecaptcha
            .execute(this.SITE_KEY, { action })
            .then((token: string) => {
              console.log('reCAPTCHA token generated:', token.substring(0, 20) + '...');
              resolve(token);
            })
            .catch((error: any) => {
              console.error('reCAPTCHA error:', error);
              reject(error);
            });
        });
      })
    );
  }

  getSiteKey(): string {
    return this.SITE_KEY;
  }
}

