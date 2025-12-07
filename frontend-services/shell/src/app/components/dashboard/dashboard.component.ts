import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterModule, Router } from '@angular/router';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.css']
})
export class DashboardComponent implements OnInit {
  activeTab = 'feed';
  posts: any[] = [];
  currentUser: any = null;
  profileName = '';
  newPostContent = '';
  isLoading = false;
  searchQuery = '';

  constructor(private router: Router) {}

  ngOnInit() {
    // Mock data for UI demonstration
    this.currentUser = { username: 'demo_user', email: 'demo@revhub.com' };
    this.profileName = this.currentUser.username;
    this.loadFeeds();
  }

  loadFeeds() {
    this.isLoading = true;
    // Mock posts for demonstration
    setTimeout(() => {
      this.posts = [
        {
          id: 1,
          username: 'john_doe',
          content: 'Welcome to RevHub! This is a sample post.',
          timestamp: new Date(),
          likesCount: 5,
          isLiked: false
        },
        {
          id: 2,
          username: 'jane_smith',
          content: 'Loving the new microservices architecture!',
          timestamp: new Date(),
          likesCount: 12,
          isLiked: true
        }
      ];
      this.isLoading = false;
    }, 1000);
  }

  setActiveTab(tab: string) {
    this.activeTab = tab;
    if (tab === 'feed') {
      this.loadFeeds();
    }
  }

  createPost() {
    if (this.newPostContent.trim()) {
      const newPost = {
        id: this.posts.length + 1,
        username: this.currentUser.username,
        content: this.newPostContent,
        timestamp: new Date(),
        likesCount: 0,
        isLiked: false
      };
      this.posts.unshift(newPost);
      this.newPostContent = '';
      this.setActiveTab('feed');
    }
  }

  likePost(post: any) {
    post.isLiked = !post.isLiked;
    post.likesCount += post.isLiked ? 1 : -1;
  }

  logout() {
    localStorage.removeItem('authToken');
    localStorage.removeItem('currentUser');
    this.router.navigate(['/auth/login']);
  }
}
