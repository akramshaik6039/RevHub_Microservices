import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterModule } from '@angular/router';

@Component({
  selector: 'app-forgot-password',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  template: `
    <div class="d-flex justify-content-center align-items-center min-vh-100">
      <div class="col-md-4">
        <div class="card">
          <div class="card-body">
            <h3 class="card-title text-center mb-4">Reset Password</h3>
            <p class="text-center text-muted mb-4">
              Enter your email address and we'll send you a link to reset your password.
            </p>
            <form (ngSubmit)="onSubmit()">
              <div class="mb-3">
                <input 
                  type="email" 
                  class="form-control" 
                  placeholder="Enter your email" 
                  [(ngModel)]="email"
                  name="email"
                  required>
              </div>
              <div class="mb-3" *ngIf="errorMessage">
                <div class="alert alert-danger">{{errorMessage}}</div>
              </div>
              <div class="mb-3" *ngIf="successMessage">
                <div class="alert alert-success">{{successMessage}}</div>
              </div>
              <button 
                type="submit" 
                class="btn btn-primary w-100" 
                [disabled]="isLoading || !email">
                <span *ngIf="isLoading" class="spinner-border spinner-border-sm me-2"></span>
                {{isLoading ? 'Sending...' : 'Send Reset Link'}}
              </button>
            </form>
            <div class="text-center mt-3">
              <a routerLink="/auth/login">Back to Login</a>
            </div>
          </div>
        </div>
      </div>
    </div>
  `
})
export class ForgotPasswordComponent {
  email = '';
  isLoading = false;
  errorMessage = '';
  successMessage = '';

  constructor(private router: Router) {}

  validateEmail(): boolean {
    this.errorMessage = '';
    
    if (!this.email.trim()) {
      this.errorMessage = 'Email is required';
      return false;
    }
    
    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    if (!emailRegex.test(this.email)) {
      this.errorMessage = 'Please enter a valid email address';
      return false;
    }
    
    return true;
  }
  
  onSubmit() {
    if (this.validateEmail()) {
      this.isLoading = true;
      this.errorMessage = '';
      this.successMessage = '';

      // Simulate sending reset email
      setTimeout(() => {
        this.isLoading = false;
        this.successMessage = 'Password reset link sent to your email!';
      }, 1000);
    }
  }
}