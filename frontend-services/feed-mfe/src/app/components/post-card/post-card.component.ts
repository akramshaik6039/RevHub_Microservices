import { Component, Input, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../../environments/environment';

@Component({
  selector: 'app-post-card',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './post-card.component.html',
  styleUrls: ['./post-card.component.css']
})
export class PostCardComponent {
  private http = inject(HttpClient);
  
  @Input() post: any;

  toggleLike() {
    const userId = JSON.parse(localStorage.getItem('current_user') || '{}').id;
    
    this.http.post(`${environment.apiGateway}/api/social/like`, {
      userId,
      postId: this.post.id
    }).subscribe({
      next: () => {
        this.post.liked = !this.post.liked;
        this.post.likesCount += this.post.liked ? 1 : -1;
      }
    });
  }
}
