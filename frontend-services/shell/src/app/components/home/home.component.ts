import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [CommonModule, RouterLink],
  template: `
    <div class="home-container">
      <h1>Welcome to RevHub</h1>
      <p class="subtitle">Connect, Share, and Engage with Your Community</p>
      
      <div class="features">
        <div class="feature-card">
          <h3>📝 Posts</h3>
          <p>Share your thoughts and updates</p>
        </div>
        <div class="feature-card">
          <h3>💬 Chat</h3>
          <p>Real-time messaging</p>
        </div>
        <div class="feature-card">
          <h3>👤 Profile</h3>
          <p>Manage your profile</p>
        </div>
        <div class="feature-card">
          <h3>🔔 Notifications</h3>
          <p>Stay updated</p>
        </div>
      </div>
    </div>
  `,
  styles: [`
    .home-container {
      text-align: center;
      padding: 40px 20px;
    }
    h1 {
      font-size: 2.5rem;
      color: #333;
      margin-bottom: 10px;
    }
    .subtitle {
      font-size: 1.2rem;
      color: #666;
      margin-bottom: 40px;
    }
    .features {
      display: grid;
      grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
      gap: 20px;
      margin-top: 40px;
    }
    .feature-card {
      background: #f5f5f5;
      padding: 30px;
      border-radius: 8px;
      transition: transform 0.2s;
    }
    .feature-card:hover {
      transform: translateY(-5px);
      box-shadow: 0 4px 12px rgba(0,0,0,0.1);
    }
    .feature-card h3 {
      font-size: 1.5rem;
      margin-bottom: 10px;
    }
  `]
})
export class HomeComponent {}