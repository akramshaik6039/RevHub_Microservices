import { Injectable } from '@angular/core';
import { BehaviorSubject, Observable } from 'rxjs';

declare var SockJS: any;
declare var Stomp: any;

@Injectable({
  providedIn: 'root'
})
export class WebSocketService {
  private stompClient: any;
  private messageSubject = new BehaviorSubject<any>(null);
  private notificationSubject = new BehaviorSubject<any>(null);
  private notificationCountSubject = new BehaviorSubject<number>(0);

  constructor() {}

  connect(username: string): void {
    // Connect to chat WebSocket
    const chatSocket = new SockJS('http://localhost:8080/ws');
    this.stompClient = Stomp.over(chatSocket);
    
    this.stompClient.connect({}, () => {
      // Subscribe to personal message queue
      this.stompClient.subscribe(`/user/${username}/queue/messages`, (message: any) => {
        this.messageSubject.next(JSON.parse(message.body));
      });

      // Subscribe to typing indicators
      this.stompClient.subscribe(`/user/${username}/queue/typing`, (message: any) => {
        console.log('Typing:', message.body);
      });
    });

    // Connect to notification WebSocket
    const notificationSocket = new SockJS('http://localhost:8080/ws-notifications');
    const notificationClient = Stomp.over(notificationSocket);
    
    notificationClient.connect({}, () => {
      // Subscribe to notifications
      notificationClient.subscribe(`/user/${username}/queue/notifications`, (notification: any) => {
        this.notificationSubject.next(JSON.parse(notification.body));
      });

      // Subscribe to notification count
      notificationClient.subscribe(`/user/${username}/queue/notification-count`, (count: any) => {
        this.notificationCountSubject.next(parseInt(count.body));
      });
    });
  }

  sendMessage(message: any): void {
    if (this.stompClient && this.stompClient.connected) {
      this.stompClient.send('/app/chat.send', {}, JSON.stringify(message));
    }
  }

  sendTyping(receiverUsername: string, senderUsername: string): void {
    if (this.stompClient && this.stompClient.connected) {
      this.stompClient.send('/app/chat.typing', {}, JSON.stringify({
        receiverUsername,
        senderUsername
      }));
    }
  }

  getMessages(): Observable<any> {
    return this.messageSubject.asObservable();
  }

  getNotifications(): Observable<any> {
    return this.notificationSubject.asObservable();
  }

  getNotificationCount(): Observable<number> {
    return this.notificationCountSubject.asObservable();
  }

  disconnect(): void {
    if (this.stompClient) {
      this.stompClient.disconnect();
    }
  }
}