package com.revhub.userservice.event;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserEvent {
    private String eventType;
    private Long userId;
    private String username;
    private String email;
    private LocalDateTime timestamp;
    
    public static UserEvent userRegistered(Long userId, String username, String email) {
        return new UserEvent("USER_REGISTERED", userId, username, email, LocalDateTime.now());
    }
    
    public static UserEvent userUpdated(Long userId, String username, String email) {
        return new UserEvent("USER_UPDATED", userId, username, email, LocalDateTime.now());
    }
}