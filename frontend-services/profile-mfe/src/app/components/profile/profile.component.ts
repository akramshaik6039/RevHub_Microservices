import { Component, OnInit, inject, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute } from '@angular/router';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../../environments/environment';

@Component({
  selector: 'app-profile',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './profile.component.html',
  styleUrls: ['./profile.component.css']
})
export class ProfileComponent implements OnInit {
  private http = inject(HttpClient);
  private route = inject(ActivatedRoute);
  
  user = signal<any>(null);
  posts = signal<any[]>([]);
  loading = signal(true);

  ngOnInit() {
    const username = this.route.snapshot.paramMap.get('username') || 
                     JSON.parse(localStorage.getItem('current_user') || '{}').username;
    
    this.http.get(`${environment.apiGateway}/api/users/username/${username}`)
      .subscribe({
        next: (user) => {
          this.user.set(user);
          this.loadUserPosts();
        },
        error: () => this.loading.set(false)
      });
  }

  loadUserPosts() {
    this.http.get<any[]>(`${environment.apiGateway}/api/posts/user/${this.user()?.id}`)
      .subscribe({
        next: (posts) => {
          this.posts.set(posts);
          this.loading.set(false);
        },
        error: () => this.loading.set(false)
      });
  }

  toggleFollow() {
    const currentUserId = JSON.parse(localStorage.getItem('current_user') || '{}').id;
    
    this.http.post(`${environment.apiGateway}/api/social/follow`, {
      followerId: currentUserId,
      followingId: this.user()?.id
    }).subscribe({
      next: () => {
        const user = this.user();
        user.isFollowing = !user.isFollowing;
        user.followersCount += user.isFollowing ? 1 : -1;
        this.user.set({...user});
      }
    });
  }
}
