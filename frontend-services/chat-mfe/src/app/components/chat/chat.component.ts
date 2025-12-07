import { Component, OnInit, inject, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../../environments/environment';

@Component({
  selector: 'app-chat',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './chat.component.html',
  styleUrls: ['./chat.component.css']
})
export class ChatComponent implements OnInit {
  private http = inject(HttpClient);
  
  conversations = signal<any[]>([]);
  selectedConversation = signal<any>(null);
  messages = signal<any[]>([]);
  newMessage = '';
  currentUserId = JSON.parse(localStorage.getItem('current_user') || '{}').id;

  ngOnInit() {
    this.loadConversations();
  }

  loadConversations() {
    this.http.get<any[]>(`${environment.apiGateway}/api/chat/conversations/${this.currentUserId}`)
      .subscribe(conversations => this.conversations.set(conversations));
  }

  selectConversation(conversation: any) {
    this.selectedConversation.set(conversation);
    this.http.get<any[]>(`${environment.apiGateway}/api/chat/messages/${this.currentUserId}/${conversation.userId}`)
      .subscribe(messages => this.messages.set(messages));
  }

  sendMessage() {
    if (!this.newMessage.trim()) return;

    this.http.post(`${environment.apiGateway}/api/chat/send`, {
      senderId: this.currentUserId,
      receiverId: this.selectedConversation()?.userId,
      content: this.newMessage
    }).subscribe({
      next: (message) => {
        this.messages.set([...this.messages(), message]);
        this.newMessage = '';
      }
    });
  }
}
