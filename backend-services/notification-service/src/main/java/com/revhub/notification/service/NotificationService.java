package com.revhub.notification.service;

import com.revhub.notification.controller.WebSocketNotificationController;
import com.revhub.notification.entity.Notification;
import com.revhub.notification.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationService {
    
    @Autowired
    private NotificationRepository notificationRepository;
    
    @Autowired
    private WebSocketNotificationController webSocketController;

    public List<Notification> getUserNotifications(String userId) {
        return notificationRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    public List<Notification> getUnreadNotifications(String userId) {
        return notificationRepository.findByUserIdAndReadOrderByCreatedAtDesc(userId, false);
    }

    public long getUnreadCount(String userId) {
        return notificationRepository.countByUserIdAndRead(userId, false);
    }

    public void markAsRead(String notificationId) {
        notificationRepository.findById(notificationId).ifPresent(notification -> {
            notification.setRead(true);
            notificationRepository.save(notification);
            
            // Send updated count via WebSocket
            long unreadCount = getUnreadCount(notification.getUserId());
            webSocketController.sendNotificationCount(notification.getUserId(), unreadCount);
        });
    }
    
    public Notification createNotification(String userId, String type, String message, String relatedId) {
        Notification notification = new Notification();
        notification.setUserId(userId);
        notification.setType(type);
        notification.setMessage(message);
        notification.setRelatedId(relatedId);
        notification.setCreatedAt(LocalDateTime.now());
        notification.setRead(false);
        
        Notification saved = notificationRepository.save(notification);
        
        // Send real-time notification
        webSocketController.sendNotificationToUser(userId, saved);
        
        // Send updated count
        long unreadCount = getUnreadCount(userId);
        webSocketController.sendNotificationCount(userId, unreadCount);
        
        return saved;
    }

    public void markAllAsRead(String userId) {
        List<Notification> unreadNotifications = getUnreadNotifications(userId);
        unreadNotifications.forEach(notification -> notification.setRead(true));
        notificationRepository.saveAll(unreadNotifications);
    }

    @KafkaListener(topics = "user-events")
    public void handleUserEvents(String message) {
        try {
            // Parse user event and create notification
            if (message.contains("USER_REGISTERED")) {
                // Create welcome notification
                System.out.println("Creating welcome notification for new user");
            }
        } catch (Exception e) {
            System.err.println("Error processing user event: " + e.getMessage());
        }
    }

    @KafkaListener(topics = "post-events")
    public void handlePostEvents(String message) {
        try {
            if (message.contains("POST_CREATED")) {
                System.out.println("Post created, notifying followers");
            } else if (message.contains("COMMENT_ADDED")) {
                System.out.println("Comment added, notifying post author");
            }
        } catch (Exception e) {
            System.err.println("Error processing post event: " + e.getMessage());
        }
    }

    @KafkaListener(topics = "social-events")
    public void handleSocialEvents(String message) {
        try {
            if (message.contains("LIKE_ADDED")) {
                System.out.println("Like added, notifying post author");
            } else if (message.contains("FOLLOW_ADDED")) {
                System.out.println("New follower, notifying user");
            }
        } catch (Exception e) {
            System.err.println("Error processing social event: " + e.getMessage());
        }
    }
}