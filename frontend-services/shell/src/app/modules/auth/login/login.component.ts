import { Component, OnInit } from '@angular/core';
import { RouterModule, Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AuthService } from '../../../core/services/auth.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [RouterModule, CommonModule, FormsModule],
  template: `
    <div class="d-flex justify-content-center align-items-center min-vh-100">
      <div class="col-md-4">
        <h1 class="text-center mb-4 revhub-title">{{displayText}}</h1>
        <div class="card" *ngIf="showForm">
          <div class="card-body">
            <h3 class="card-title text-center mb-4">Login</h3>
            <form (ngSubmit)="onSubmit()">
              <div class="mb-3">
                <input 
                  type="text" 
                  class="form-control" 
                  placeholder="Username" 
                  [(ngModel)]="loginData.username"
                  name="username"
                  required>
              </div>
              <div class="mb-3">
                <input 
                  type="password" 
                  class="form-control" 
                  placeholder="Password" 
                  [(ngModel)]="loginData.password"
                  name="password"
                  required>
              </div>
              <div class="mb-3" *ngIf="errorMessage">
                <div class="alert alert-danger">{{errorMessage}}</div>
              </div>
              <button 
                type="submit" 
                class="btn btn-primary w-100" 
                [disabled]="isLoading || !loginData.username || !loginData.password">
                <span *ngIf="isLoading" class="spinner-border spinner-border-sm me-2"></span>
                {{isLoading ? 'Logging in...' : 'Login'}}
              </button>
            </form>
            <div class="text-center mt-3">
              <a routerLink="/auth/register">Don't have an account? Register</a><br>
              <a routerLink="/auth/forgot-password" class="mt-2 d-inline-block">Forgot Password?</a>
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
export class LoginComponent implements OnInit {
  displayText = '';
  fullText = 'RevHub';
  showForm = false;
  
  loginData = {
    username: '',
    password: ''
  };
  
  isLoading = false;
  errorMessage = '';
  
  constructor(
    private authService: AuthService,
    private router: Router
  ) {}
  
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
    
    if (!this.loginData.username.trim()) {
      this.errorMessage = 'Username is required';
      return false;
    }
    
    if (this.loginData.username.length < 3) {
      this.errorMessage = 'Username must be at least 3 characters long';
      return false;
    }
    
    if (!this.loginData.password) {
      this.errorMessage = 'Password is required';
      return false;
    }
    
    if (this.loginData.password.length < 6) {
      this.errorMessage = 'Password must be at least 6 characters long';
      return false;
    }
    
    return true;
  }
  
  onSubmit() {
    if (this.validateForm()) {
      this.isLoading = true;
      this.errorMessage = '';
      
      // Simulate login for now
      setTimeout(() => {
        // Mock JWT token
        const mockToken = 'eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkpvaG4gRG9lIiwiaWF0IjoxNTE2MjM5MDIyfQ.SflKxwRJSMeKKF2QT4fwpMeJf36POk6yJV_adQssw5c';
        localStorage.setItem('authToken', mockToken);
        localStorage.setItem('currentUser', this.loginData.username);
        this.isLoading = false;
        this.router.navigate(['/dashboard']);
      }, 1000);
    }
  }
}