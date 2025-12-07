package com.revhub.chatservice.event;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ChatEvent {
    private String eventType;
    private String messageId;
    private String senderId;
    private String receiverId;
    private String content;
    private LocalDateTime timestamp;
    
    public static ChatEvent messageSent(String messageId, String senderId, String receiverId, String content) {
        return new ChatEvent("MESSAGE_SENT", messageId, senderId, receiverId, content, LocalDateTime.now());
    }
    
    public static ChatEvent messageRead(String messageId, String senderId, String receiverId) {
        return new ChatEvent("MESSAGE_READ", messageId, senderId, receiverId, null, LocalDateTime.now());
    }
}