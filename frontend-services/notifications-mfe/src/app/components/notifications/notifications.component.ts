import { Component, OnInit, inject, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../../environments/environment';

@Component({
  selector: 'app-notifications',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './notifications.component.html',
  styleUrls: ['./notifications.component.css']
})
export class NotificationsComponent implements OnInit {
  private http = inject(HttpClient);
  
  notifications = signal<any[]>([]);
  loading = signal(true);
  currentUserId = JSON.parse(localStorage.getItem('current_user') || '{}').id;

  ngOnInit() {
    this.loadNotifications();
  }

  loadNotifications() {
    this.http.get<any[]>(`${environment.apiGateway}/api/notifications/user/${this.currentUserId}`)
      .subscribe({
        next: (data) => {
          this.notifications.set(data);
          this.loading.set(false);
        },
        error: () => this.loading.set(false)
      });
  }

  markAsRead(notificationId: string) {
    this.http.put(`${environment.apiGateway}/api/notifications/${notificationId}/read`, {})
      .subscribe(() => {
        const notifications = this.notifications().map(n => 
          n.id === notificationId ? {...n, isRead: true} : n
        );
        this.notifications.set(notifications);
      });
  }

  markAllAsRead() {
    this.http.put(`${environment.apiGateway}/api/notifications/user/${this.currentUserId}/read-all`, {})
      .subscribe(() => {
        const notifications = this.notifications().map(n => ({...n, isRead: true}));
        this.notifications.set(notifications);
      });
  }
}
