import { Component, OnInit, OnDestroy } from '@angular/core';

@Component({
  selector: 'app-chat',
  template: `
    <div class="container-fluid h-100">
      <div class="row h-100">
        <div class="col-md-4 border-end">
          <div class="p-3">
            <h5>Contacts</h5>
            <div class="list-group">
              <a *ngFor="let contact of contacts" 
                 class="list-group-item list-group-item-action"
                 [class.active]="selectedContact === contact"
                 (click)="selectContact(contact)">
                {{contact}}
              </a>
            </div>
          </div>
        </div>
        <div class="col-md-8">
          <div class="d-flex flex-column h-100">
            <div class="border-bottom p-3">
              <h6>{{selectedContact || 'Select a contact'}}</h6>
            </div>
            <div class="flex-grow-1 p-3 overflow-auto" #messagesContainer>
              <div *ngFor="let message of messages" class="mb-2">
                <div class="d-flex" [class.justify-content-end]="message.sender === currentUser">
                  <div class="card" [class.bg-primary]="message.sender === currentUser" [class.text-white]="message.sender === currentUser">
                    <div class="card-body p-2">
                      <small class="d-block">{{message.sender}}</small>
                      {{message.content}}
                      <small class="d-block text-muted">{{message.timestamp | date:'short'}}</small>
                    </div>
                  </div>
                </div>
              </div>
            </div>
            <div class="border-top p-3" *ngIf="selectedContact">
              <div class="input-group">
                <input type="text" class="form-control" 
                       [(ngModel)]="newMessage" 
                       (keyup.enter)="sendMessage()"
                       placeholder="Type a message...">
                <button class="btn btn-primary" (click)="sendMessage()">Send</button>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  `,
  styles: [`
    .container-fluid { height: 100vh; }
    .overflow-auto { max-height: 400px; }
  `]
})
export class ChatComponent implements OnInit, OnDestroy {
  contacts = ['john_doe', 'jane_smith', 'mike_wilson'];
  selectedContact: string | null = null;
  messages: any[] = [];
  newMessage = '';
  currentUser = 'current_user';

  ngOnInit() {
    // TODO: Initialize WebSocket connection
    // TODO: Load contacts and messages
  }

  ngOnDestroy() {
    // TODO: Disconnect WebSocket
  }

  selectContact(contact: string) {
    this.selectedContact = contact;
    this.loadMessages(contact);
  }

  loadMessages(contact: string) {
    // TODO: Load messages for selected contact
    this.messages = [
      { sender: contact, content: 'Hello!', timestamp: new Date() },
      { sender: this.currentUser, content: 'Hi there!', timestamp: new Date() }
    ];
  }

  sendMessage() {
    if (this.newMessage.trim() && this.selectedContact) {
      const message = {
        sender: this.currentUser,
        receiver: this.selectedContact,
        content: this.newMessage,
        timestamp: new Date()
      };
      
      this.messages.push(message);
      // TODO: Send via WebSocket
      this.newMessage = '';
    }
  }
}