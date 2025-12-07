import { Component, OnInit } from '@angular/core';
import { RouterModule, Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [RouterModule, CommonModule, FormsModule],
  template: `
    <div class="d-flex justify-content-center align-items-center min-vh-100">
      <div class="col-md-4">
        <h1 class="text-center mb-4 revhub-title">{{displayText}}</h1>
        <div class="card" *ngIf="showForm">
          <div class="card-body">
            <h3 class="card-title text-center mb-4">Register</h3>
            <form (ngSubmit)="onSubmit()">
              <div class="mb-3">
                <input 
                  type="text" 
                  class="form-control" 
                  placeholder="Username" 
                  [(ngModel)]="registerData.username"
                  name="username"
                  required>
              </div>
              <div class="mb-3">
                <input 
                  type="email" 
                  class="form-control" 
                  placeholder="Email" 
                  [(ngModel)]="registerData.email"
                  name="email"
                  required>
              </div>
              <div class="mb-3">
                <input 
                  type="password" 
                  class="form-control" 
                  placeholder="Password" 
                  [(ngModel)]="registerData.password"
                  name="password"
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
                [disabled]="isLoading || !registerData.username || !registerData.email || !registerData.password">
                <span *ngIf="isLoading" class="spinner-border spinner-border-sm me-2"></span>
                {{isLoading ? 'Registering...' : 'Register'}}
              </button>
            </form>
            <div class="text-center mt-3">
              <a routerLink="/auth/login">Already have an account? Login</a>
            </div>
          </div>
        </div>
      </div>
    </div>
  `,
  styles: [`
    @import url('https://fonts.googleapis.com/css2?family=Momo+Signature&display=swap');

    .typing-cursor {
      animation: blink 1s infinite;
    }

    @keyframes blink {
      0%, 50% { opacity: 1; }
      51%, 100% { opacity: 0; }
    }

    .revhub-title {
      font-family: 'Momo Signature', cursive;
      font-size: 3rem;
    }
  `]
})
export class RegisterComponent implements OnInit {
  displayText = '';
  fullText = 'RevHub';
  showForm = false;
  
  registerData = {
    username: '',
    email: '',
    password: ''
  };
  
  isLoading = false;
  errorMessage = '';
  successMessage = '';
  
  constructor(private router: Router, private http: HttpClient) {}
  
  ngOnInit() {
    this.typeText();
  }
  
  typeText() {
    let i = 0;
    const interval = setInterval(() => {
      this.displayText = this.fullText.substring(0, i + 1);
      i++;
      if (i >= this.fullText.length) {
        clearInterval(interval);
        setTimeout(() => {
          this.showForm = true;
        }, 500);
      }
    }, 300);
  }
  
  validateForm(): boolean {
    this.errorMessage = '';
    
    // Username validation
    if (!this.registerData.username.trim()) {
      this.errorMessage = 'Username is required';
      return false;
    }
    
    if (this.registerData.username.length < 3 || this.registerData.username.length > 20) {
      this.errorMessage = 'Username must be between 3 and 20 characters';
      return false;
    }
    
    if (!/^[a-zA-Z0-9_]+$/.test(this.registerData.username)) {
      this.errorMessage = 'Username can only contain letters, numbers, and underscores';
      return false;
    }
    
    // Email validation
    if (!this.registerData.email.trim()) {
      this.errorMessage = 'Email is required';
      return false;
    }
    
    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    if (!emailRegex.test(this.registerData.email)) {
      this.errorMessage = 'Please enter a valid email address';
      return false;
    }
    
    // Password validation
    if (!this.registerData.password) {
      this.errorMessage = 'Password is required';
      return false;
    }
    
    if (this.registerData.password.length < 8) {
      this.errorMessage = 'Password must be at least 8 characters long';
      return false;
    }
    
    if (!/(?=.*[a-z])/.test(this.registerData.password)) {
      this.errorMessage = 'Password must contain at least one lowercase letter';
      return false;
    }
    
    if (!/(?=.*[A-Z])/.test(this.registerData.password)) {
      this.errorMessage = 'Password must contain at least one uppercase letter';
      return false;
    }
    
    if (!/(?=.*\d)/.test(this.registerData.password)) {
      this.errorMessage = 'Password must contain at least one number';
      return false;
    }
    
    if (!/(?=.*[@$!%*?&])/.test(this.registerData.password)) {
      this.errorMessage = 'Password must contain at least one special character (@$!%*?&)';
      return false;
    }
    
    return true;
  }
  
  handleRegistrationError(error: any) {
    const errorMsg = typeof error === 'string' ? error : error.message || 'Registration failed';
    if (errorMsg.includes('Username is already taken')) {
      this.errorMessage = 'This username is already taken. Please choose a different one.';
    } else if (errorMsg.includes('Email is already in use')) {
      this.errorMessage = 'This email is already registered. Please use a different email or try logging in.';
    } else {
      this.errorMessage = errorMsg;
    }
  }
  
  onSubmit() {
    if (this.validateForm()) {
      this.isLoading = true;
      this.errorMessage = '';
      
      // Call user-service directly to bypass CORS issues
      this.http.post('http://localhost:8088/api/users/register', this.registerData)
        .subscribe({
          next: (response: any) => {
            this.isLoading = false;
            this.successMessage = 'Registration successful! Please check your email for OTP verification.';
            setTimeout(() => {
              this.router.navigate(['/auth/verify-otp'], { 
                queryParams: { email: this.registerData.email } 
              });
            }, 1500);
          },
          error: (error) => {
            this.isLoading = false;
            this.handleRegistrationError(error.error || error.message || 'Registration failed. Please try again.');
          }
        });
    }
  }
}