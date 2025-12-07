package com.revhub.feed.service;

import com.revhub.feed.entity.FeedItem;
import com.revhub.feed.repository.FeedRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.PageRequest;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FeedService {
    
    @Autowired
    private FeedRepository feedRepository;

    @Cacheable(value = "userFeed", key = "#userId + '_' + #page + '_' + #size")
    public List<FeedItem> getUserFeed(String userId, int page, int size) {
        return feedRepository.findByUserIdOrderByAddedToFeedAtDesc(userId, PageRequest.of(page, size));
    }

    public void addToUserFeed(String userId, FeedItem feedItem) {
        feedItem.setUserId(userId);
        feedRepository.save(feedItem);
    }

    @KafkaListener(topics = "post-events")
    public void handlePostEvents(String message) {
        try {
            if (message.contains("POST_CREATED")) {
                System.out.println("New post created, updating follower feeds");
                // Parse event and add to follower feeds
            }
        } catch (Exception e) {
            System.err.println("Error processing post event: " + e.getMessage());
        }
    }

    @KafkaListener(topics = "social-events")
    public void handleSocialEvents(String message) {
        try {
            if (message.contains("FOLLOW_ADDED")) {
                System.out.println("New follow relationship, rebuilding feed");
                // Rebuild feed for new follower
            }
        } catch (Exception e) {
            System.err.println("Error processing social event: " + e.getMessage());
        }
    }
}