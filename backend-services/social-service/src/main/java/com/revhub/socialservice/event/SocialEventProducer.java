package com.revhub.socialservice.event;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class SocialEventProducer {
    
    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    public void publishLikeAdded(Long postId, Long userId) {
        try {
            SocialEvent event = new SocialEvent("LIKE_ADDED", postId, userId);
            String eventJson = objectMapper.writeValueAsString(event);
            kafkaTemplate.send("social-events", eventJson);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void publishFollowAdded(Long followerId, Long followingId) {
        try {
            SocialEvent event = new SocialEvent("FOLLOW_ADDED", followerId, followingId);
            String eventJson = objectMapper.writeValueAsString(event);
            kafkaTemplate.send("social-events", eventJson);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    static class SocialEvent {
        public String eventType;
        public Long entityId;
        public Long userId;
        public long timestamp = System.currentTimeMillis();
        
        public SocialEvent(String eventType, Long entityId, Long userId) {
            this.eventType = eventType;
            this.entityId = entityId;
            this.userId = userId;
        }
    }
}