package com.revhub.notification.controller;

import com.revhub.notification.entity.Notification;
import com.revhub.notification.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
@Slf4j
public class WebSocketNotificationController {

    private final SimpMessagingTemplate messagingTemplate;
    private final NotificationService notificationService;

    public void sendNotificationToUser(String username, Notification notification) {
        try {
            messagingTemplate.convertAndSendToUser(
                username,
                "/queue/notifications",
                notification
            );
            log.info("Real-time notification sent to user: {}", username);
        } catch (Exception e) {
            log.error("Error sending real-time notification to user: {}", username, e);
        }
    }

    public void sendNotificationCount(String username, long count) {
        try {
            messagingTemplate.convertAndSendToUser(
                username,
                "/queue/notification-count",
                count
            );
        } catch (Exception e) {
            log.error("Error sending notification count to user: {}", username, e);
        }
    }
}