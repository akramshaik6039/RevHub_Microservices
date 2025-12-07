package com.revhub.chatservice.service;

import com.revhub.chatservice.entity.ChatMessage;
import com.revhub.chatservice.repository.ChatMessageRepository;
import com.revhub.chatservice.event.ChatEvent;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ChatService {
    
    @Autowired
    private ChatMessageRepository chatMessageRepository;
    
    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;
    
    public ChatMessage sendMessage(String senderUsername, String receiverUsername, String content) {
        return sendMessage(null, senderUsername, null, receiverUsername, content);
    }
    
    public ChatMessage sendMessage(String senderId, String senderUsername, String receiverId, String receiverUsername, String content) {
        ChatMessage message = new ChatMessage();
        message.setSenderId(senderId);
        message.setSenderUsername(senderUsername);
        message.setReceiverId(receiverId);
        message.setReceiverUsername(receiverUsername);
        message.setContent(content);
        message.setTimestamp(LocalDateTime.now());
        message.setRead(false);
        message.setMessageType("TEXT");
        
        ChatMessage savedMessage = chatMessageRepository.save(message);
        
        // Publish chat event
        ChatEvent event = ChatEvent.messageSent(savedMessage.getId(), senderId, receiverId, content);
        kafkaTemplate.send("chat-events", event);
        
        return savedMessage;
    }
    
    public List<ChatMessage> getConversation(String userId1, String userId2) {
        return chatMessageRepository.findConversation(userId1, userId2);
    }
    
    public List<ChatMessage> getUnreadMessages(String userId) {
        return chatMessageRepository.findByReceiverIdAndIsReadFalse(userId);
    }
    
    public void markAsRead(String messageId) {
        ChatMessage message = chatMessageRepository.findById(messageId).orElse(null);
        if (message != null) {
            message.setRead(true);
            chatMessageRepository.save(message);
            
            // Publish message read event
            ChatEvent event = ChatEvent.messageRead(messageId, message.getSenderId(), message.getReceiverId());
            kafkaTemplate.send("chat-events", event);
        }
    }
    
    public long getUnreadCount(String receiverId, String senderId) {
        return chatMessageRepository.countUnreadMessages(receiverId, senderId);
    }
}