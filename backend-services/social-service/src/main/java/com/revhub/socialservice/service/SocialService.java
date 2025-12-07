package com.revhub.socialservice.service;

import com.revhub.socialservice.entity.Like;
import com.revhub.socialservice.entity.Follow;
import com.revhub.socialservice.repository.LikeRepository;
import com.revhub.socialservice.repository.FollowRepository;
import com.revhub.socialservice.event.SocialEvent;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SocialService {
    
    @Autowired
    private LikeRepository likeRepository;
    
    @Autowired
    private FollowRepository followRepository;
    
    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;
    
    public Like likePost(Long userId, Long postId) {
        if (likeRepository.existsByUserIdAndPostId(userId, postId)) {
            throw new RuntimeException("Post already liked");
        }
        
        Like like = new Like();
        like.setUserId(userId);
        like.setPostId(postId);
        
        Like savedLike = likeRepository.save(like);
        
        // Publish like event
        SocialEvent event = SocialEvent.postLiked(userId, postId);
        kafkaTemplate.send("social-events", event);
        
        return savedLike;
    }
    
    public void unlikePost(Long userId, Long postId) {
        Like like = likeRepository.findByUserIdAndPostId(userId, postId);
        if (like != null) {
            likeRepository.delete(like);
            
            // Publish unlike event
            SocialEvent event = SocialEvent.postUnliked(userId, postId);
            kafkaTemplate.send("social-events", event);
        }
    }
    
    public Follow followUser(Long followerId, Long followingId) {
        if (followRepository.existsByFollowerIdAndFollowingId(followerId, followingId)) {
            throw new RuntimeException("Already following this user");
        }
        
        Follow follow = new Follow();
        follow.setFollowerId(followerId);
        follow.setFollowingId(followingId);
        follow.setStatus(Follow.FollowStatus.ACCEPTED);
        
        Follow savedFollow = followRepository.save(follow);
        
        // Publish follow event
        SocialEvent event = SocialEvent.userFollowed(followerId, followingId);
        kafkaTemplate.send("social-events", event);
        
        return savedFollow;
    }
    
    public void unfollowUser(Long followerId, Long followingId) {
        Follow follow = followRepository.findByFollowerIdAndFollowingId(followerId, followingId);
        if (follow != null) {
            followRepository.delete(follow);
            
            // Publish unfollow event
            SocialEvent event = SocialEvent.userUnfollowed(followerId, followingId);
            kafkaTemplate.send("social-events", event);
        }
    }
    
    public List<Follow> getFollowers(Long userId) {
        return followRepository.findByFollowingId(userId);
    }
    
    public List<Follow> getFollowing(Long userId) {
        return followRepository.findByFollowerId(userId);
    }
    
    public long getLikeCount(Long postId) {
        return likeRepository.countByPostId(postId);
    }
    
    public Integer getFollowersCount(Long userId) {
        return (int) followRepository.countByFollowingId(userId);
    }
    
    public Integer getFollowingCount(Long userId) {
        return (int) followRepository.countByFollowerId(userId);
    }
}