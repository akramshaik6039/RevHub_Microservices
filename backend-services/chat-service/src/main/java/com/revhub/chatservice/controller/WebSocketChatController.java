package com.revhub.chatservice.controller;

import com.revhub.chatservice.dto.ChatMessageDTO;
import com.revhub.chatservice.entity.ChatMessage;
import com.revhub.chatservice.service.ChatService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.security.Principal;

@Controller
@RequiredArgsConstructor
@Slf4j
public class WebSocketChatController {

    private final ChatService chatService;
    private final SimpMessagingTemplate messagingTemplate;

    @MessageMapping("/chat.send")
    public void sendMessage(@Payload ChatMessageDTO messageDTO, SimpMessageHeaderAccessor headerAccessor, Principal principal) {
        try {
            String senderUsername = principal != null ? principal.getName() : messageDTO.getSenderUsername();
            
            ChatMessage savedMessage = chatService.sendMessage(
                senderUsername, 
                messageDTO.getReceiverUsername(), 
                messageDTO.getContent()
            );
            
            ChatMessageDTO response = convertToDTO(savedMessage);
            
            // Send to receiver
            messagingTemplate.convertAndSendToUser(
                messageDTO.getReceiverUsername(),
                "/queue/messages",
                response
            );
            
            // Send confirmation to sender
            messagingTemplate.convertAndSendToUser(
                senderUsername,
                "/queue/messages",
                response
            );
            
            log.info("Message sent from {} to {}", senderUsername, messageDTO.getReceiverUsername());
            
        } catch (Exception e) {
            log.error("Error sending message: ", e);
        }
    }

    @MessageMapping("/chat.typing")
    public void handleTyping(@Payload ChatMessageDTO messageDTO, Principal principal) {
        String senderUsername = principal != null ? principal.getName() : messageDTO.getSenderUsername();
        
        messagingTemplate.convertAndSendToUser(
            messageDTO.getReceiverUsername(),
            "/queue/typing",
            senderUsername + " is typing..."
        );
    }

    private ChatMessageDTO convertToDTO(ChatMessage message) {
        ChatMessageDTO dto = new ChatMessageDTO();
        dto.setId(message.getId());
        dto.setSenderUsername(message.getSenderUsername());
        dto.setReceiverUsername(message.getReceiverUsername());
        dto.setContent(message.getContent());
        dto.setTimestamp(message.getTimestamp());
        dto.setRead(message.isRead());
        return dto;
    }
}