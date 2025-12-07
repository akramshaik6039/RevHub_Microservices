package com.revhub.userservice.event;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class UserEventProducer {
    
    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    public void publishUserRegistered(Long userId, String username, String email) {
        try {
            UserEvent event = new UserEvent("USER_REGISTERED", userId, username, email);
            String eventJson = objectMapper.writeValueAsString(event);
            kafkaTemplate.send("user-events", eventJson);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void publishUserUpdated(Long userId, String username) {
        try {
            UserEvent event = new UserEvent("USER_UPDATED", userId, username, null);
            String eventJson = objectMapper.writeValueAsString(event);
            kafkaTemplate.send("user-events", eventJson);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    static class UserEvent {
        public String eventType;
        public Long userId;
        public String username;
        public String email;
        public long timestamp = System.currentTimeMillis();
        
        public UserEvent(String eventType, Long userId, String username, String email) {
            this.eventType = eventType;
            this.userId = userId;
            this.username = username;
            this.email = email;
        }
    }
}