import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router, RouterModule } from '@angular/router';

@Component({
  selector: 'app-reset-password',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  template: `
    <div class="d-flex justify-content-center align-items-center min-vh-100">
      <div class="col-md-4">
        <div class="card">
          <div class="card-body">
            <h3 class="card-title text-center mb-4">Reset Password</h3>
            <form (ngSubmit)="onSubmit()">
              <div class="mb-3">
                <input 
                  type="password" 
                  class="form-control" 
                  placeholder="New Password" 
                  [(ngModel)]="newPassword"
                  name="newPassword"
                  required>
              </div>
              <div class="mb-3">
                <input 
                  type="password" 
                  class="form-control" 
                  placeholder="Confirm Password" 
                  [(ngModel)]="confirmPassword"
                  name="confirmPassword"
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
                [disabled]="isLoading || !newPassword || !confirmPassword">
                <span *ngIf="isLoading" class="spinner-border spinner-border-sm me-2"></span>
                {{isLoading ? 'Resetting...' : 'Reset Password'}}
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
export class ResetPasswordComponent implements OnInit {
  newPassword = '';
  confirmPassword = '';
  isLoading = false;
  errorMessage = '';
  successMessage = '';
  token = '';

  constructor(
    private router: Router,
    private route: ActivatedRoute
  ) {}

  ngOnInit() {
    this.token = this.route.snapshot.queryParams['token'] || '';
    if (!this.token) {
      this.router.navigate(['/auth/forgot-password']);
    }
  }

  validatePasswords(): boolean {
    this.errorMessage = '';
    
    if (!this.newPassword) {
      this.errorMessage = 'New password is required';
      return false;
    }
    
    if (this.newPassword.length < 8) {
      this.errorMessage = 'Password must be at least 8 characters long';
      return false;
    }
    
    if (!/(?=.*[a-z])/.test(this.newPassword)) {
      this.errorMessage = 'Password must contain at least one lowercase letter';
      return false;
    }
    
    if (!/(?=.*[A-Z])/.test(this.newPassword)) {
      this.errorMessage = 'Password must contain at least one uppercase letter';
      return false;
    }
    
    if (!/(?=.*\d)/.test(this.newPassword)) {
      this.errorMessage = 'Password must contain at least one number';
      return false;
    }
    
    if (!/(?=.*[@$!%*?&])/.test(this.newPassword)) {
      this.errorMessage = 'Password must contain at least one special character (@$!%*?&)';
      return false;
    }
    
    if (!this.confirmPassword) {
      this.errorMessage = 'Please confirm your password';
      return false;
    }
    
    if (this.newPassword !== this.confirmPassword) {
      this.errorMessage = 'Passwords do not match';
      return false;
    }
    
    return true;
  }
  
  onSubmit() {
    if (this.validatePasswords()) {
      this.isLoading = true;
      this.errorMessage = '';
      this.successMessage = '';

      // Simulate password reset
      setTimeout(() => {
        this.isLoading = false;
        this.successMessage = 'Password reset successfully! Redirecting to login...';
        setTimeout(() => {
          this.router.navigate(['/auth/login']);
        }, 2000);
      }, 1000);
    }
  }
}