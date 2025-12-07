import { Injectable } from '@angular/core';
import { BehaviorSubject, Observable } from 'rxjs';

export interface MfeEvent {
  type: string;
  data: any;
  source: string;
}

@Injectable({
  providedIn: 'root'
})
export class MfeCommunicationService {
  private eventSubject = new BehaviorSubject<MfeEvent | null>(null);
  private userSubject = new BehaviorSubject<any>(null);

  constructor() {
    // Listen for custom events from other MFEs
    window.addEventListener('mfe-event', (event: any) => {
      this.eventSubject.next(event.detail);
    });
  }

  // Emit event to other MFEs
  emitEvent(type: string, data: any, source: string): void {
    const event = new CustomEvent('mfe-event', {
      detail: { type, data, source }
    });
    window.dispatchEvent(event);
  }

  // Subscribe to events from other MFEs
  getEvents(): Observable<MfeEvent | null> {
    return this.eventSubject.asObservable();
  }

  // User state management across MFEs
  setUser(user: any): void {
    this.userSubject.next(user);
    localStorage.setItem('revhub-user', JSON.stringify(user));
    this.emitEvent('user-login', user, 'auth-mfe');
  }

  getUser(): Observable<any> {
    return this.userSubject.asObservable();
  }

  getCurrentUser(): any {
    const stored = localStorage.getItem('revhub-user');
    return stored ? JSON.parse(stored) : null;
  }

  logout(): void {
    this.userSubject.next(null);
    localStorage.removeItem('revhub-user');
    this.emitEvent('user-logout', null, 'auth-mfe');
  }

  // Navigation between MFEs
  navigateToMfe(mfe: string, path: string = ''): void {
    this.emitEvent('navigate', { mfe, path }, 'shell');
  }
}