import { Component, OnInit, inject, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { CreatePostComponent } from '../create-post/create-post.component';
import { PostCardComponent } from '../post-card/post-card.component';
import { environment } from '../../../environments/environment';

@Component({
  selector: 'app-feed',
  standalone: true,
  imports: [CommonModule, CreatePostComponent, PostCardComponent],
  templateUrl: './feed.component.html',
  styleUrls: ['./feed.component.css']
})
export class FeedComponent implements OnInit {
  private http = inject(HttpClient);
  
  posts = signal<any[]>([]);
  loading = signal(false);
  page = 0;
  size = 20;

  ngOnInit() {
    this.loadFeed();
  }

  loadFeed() {
    this.loading.set(true);
    const userId = JSON.parse(localStorage.getItem('current_user') || '{}').id;
    
    this.http.get<any[]>(`${environment.apiGateway}/api/feed/user/${userId}?page=${this.page}&size=${this.size}`)
      .subscribe({
        next: (data) => {
          this.posts.set([...this.posts(), ...data]);
          this.loading.set(false);
        },
        error: () => this.loading.set(false)
      });
  }

  onPostCreated(post: any) {
    this.posts.set([post, ...this.posts()]);
  }

  onScroll() {
    this.page++;
    this.loadFeed();
  }
}
