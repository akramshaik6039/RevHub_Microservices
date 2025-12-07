import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-user-profile',
  standalone: true,
  imports: [CommonModule],
  template: `
    <div class="container mt-4">
      <div class="row">
        <div class="col-md-8 mx-auto">
          <div class="card">
            <div class="card-body text-center">
              <h3>User Profile</h3>
              <p>Profile component will be loaded here</p>
            </div>
          </div>
        </div>
      </div>
    </div>
  `
})
export class UserProfileComponent {}