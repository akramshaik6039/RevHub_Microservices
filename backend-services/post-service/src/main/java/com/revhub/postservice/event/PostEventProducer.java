package com.revhub.postservice.event;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class PostEventProducer {
    
    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    public void publishPostCreated(Long postId, Long authorId, String content) {
        try {
            PostEvent event = new PostEvent("POST_CREATED", postId, authorId, content);
            String eventJson = objectMapper.writeValueAsString(event);
            kafkaTemplate.send("post-events", eventJson);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void publishCommentAdded(Long postId, Long commentId, Long authorId, String content) {
        try {
            PostEvent event = new PostEvent("COMMENT_ADDED", commentId, authorId, content);
            event.postId = postId;
            String eventJson = objectMapper.writeValueAsString(event);
            kafkaTemplate.send("post-events", eventJson);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    static class PostEvent {
        public String eventType;
        public Long postId;
        public Long authorId;
        public String content;
        public long timestamp = System.currentTimeMillis();
        
        public PostEvent(String eventType, Long postId, Long authorId, String content) {
            this.eventType = eventType;
            this.postId = postId;
            this.authorId = authorId;
            this.content = content;
        }
    }
}