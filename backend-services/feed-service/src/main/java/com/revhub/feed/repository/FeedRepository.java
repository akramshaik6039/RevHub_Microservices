package com.revhub.feed.repository;

import com.revhub.feed.entity.FeedItem;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface FeedRepository extends MongoRepository<FeedItem, String> {
    List<FeedItem> findByUserIdOrderByAddedToFeedAtDesc(String userId, Pageable pageable);
    void deleteByUserIdAndPostId(String userId, String postId);
}