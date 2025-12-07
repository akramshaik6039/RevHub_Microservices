package com.revhub.saga.orchestrator;

import com.revhub.saga.event.PostCreatedEvent;
import com.revhub.saga.service.SagaService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class PostCreationSaga {

    private final SagaService sagaService;

    @KafkaListener(topics = "post-events", groupId = "saga-orchestrator")
    public void handlePostCreated(PostCreatedEvent event) {
        log.info("Saga: Post created event received for post: {}", event.getPostId());
        
        try {
            // Step 1: Update feed service
            sagaService.updateFeed(event);
            
            // Step 2: Send notifications
            sagaService.sendNotifications(event);
            
            log.info("Saga: Post creation completed successfully");
        } catch (Exception e) {
            log.error("Saga: Post creation failed, initiating rollback", e);
            sagaService.rollbackPostCreation(event);
        }
    }
}
