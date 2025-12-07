import { Component, EventEmitter, Output, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../../environments/environment';

@Component({
  selector: 'app-create-post',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './create-post.component.html',
  styleUrls: ['./create-post.component.css']
})
export class CreatePostComponent {
  private http = inject(HttpClient);
  
  @Output() postCreated = new EventEmitter<any>();
  
  content = '';
  loading = false;

  createPost() {
    if (!this.content.trim()) return;

    this.loading = true;
    const userId = JSON.parse(localStorage.getItem('current_user') || '{}').id;

    this.http.post(`${environment.apiGateway}/api/posts`, {
      userId,
      content: this.content
    }).subscribe({
      next: (post) => {
        this.postCreated.emit(post);
        this.content = '';
        this.loading = false;
      },
      error: () => this.loading = false
    });
  }
}
