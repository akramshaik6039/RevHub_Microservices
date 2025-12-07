package com.revhub.chatservice.event;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class ChatEventProducer {
    
    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    public void publishMessageSent(String messageId, String senderId, String receiverId, String content) {
        try {
            ChatEvent event = new ChatEvent("MESSAGE_SENT", messageId, senderId, receiverId, content);
            String eventJson = objectMapper.writeValueAsString(event);
            kafkaTemplate.send("chat-events", eventJson);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void publishMessageRead(String messageId, String senderId, String receiverId) {
        try {
            ChatEvent event = new ChatEvent("MESSAGE_READ", messageId, senderId, receiverId, null);
            String eventJson = objectMapper.writeValueAsString(event);
            kafkaTemplate.send("chat-events", eventJson);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    static class ChatEvent {
        public String eventType;
        public String messageId;
        public String senderId;
        public String receiverId;
        public String content;
        public long timestamp = System.currentTimeMillis();
        
        public ChatEvent(String eventType, String messageId, String senderId, String receiverId, String content) {
            this.eventType = eventType;
            this.messageId = messageId;
            this.senderId = senderId;
            this.receiverId = receiverId;
            this.content = content;
        }
    }
}