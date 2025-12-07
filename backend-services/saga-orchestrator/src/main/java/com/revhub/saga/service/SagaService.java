package com.revhub.saga.service;

import com.revhub.saga.event.PostCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
@Slf4j
public class SagaService {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final RestTemplate restTemplate;

    public void updateFeed(PostCreatedEvent event) {
        log.info("Updating feed for post: {}", event.getPostId());
        kafkaTemplate.send("feed-events", event);
    }

    public void sendNotifications(PostCreatedEvent event) {
        log.info("Sending notifications for post: {}", event.getPostId());
        kafkaTemplate.send("notification-events", event);
    }

    public void rollbackPostCreation(PostCreatedEvent event) {
        log.info("Rolling back post creation for post: {}", event.getPostId());
        try {
            restTemplate.delete("http://localhost:8082/posts/" + event.getPostId());
        } catch (Exception e) {
            log.error("Failed to rollback post creation", e);
        }
    }
}
