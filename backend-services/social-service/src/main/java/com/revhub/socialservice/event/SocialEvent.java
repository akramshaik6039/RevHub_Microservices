package com.revhub.socialservice.event;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SocialEvent {
    private String eventType;
    private Long userId;
    private Long targetId; // postId or followingId
    private LocalDateTime timestamp;
    
    public static SocialEvent postLiked(Long userId, Long postId) {
        return new SocialEvent("POST_LIKED", userId, postId, LocalDateTime.now());
    }
    
    public static SocialEvent postUnliked(Long userId, Long postId) {
        return new SocialEvent("POST_UNLIKED", userId, postId, LocalDateTime.now());
    }
    
    public static SocialEvent userFollowed(Long followerId, Long followingId) {
        return new SocialEvent("USER_FOLLOWED", followerId, followingId, LocalDateTime.now());
    }
    
    public static SocialEvent userUnfollowed(Long followerId, Long followingId) {
        return new SocialEvent("USER_UNFOLLOWED", followerId, followingId, LocalDateTime.now());
    }
}