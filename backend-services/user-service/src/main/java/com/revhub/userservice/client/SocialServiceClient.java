package com.revhub.userservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "social-service")
public interface SocialServiceClient {
    
    @GetMapping("/api/social/followers/{userId}/count")
    Integer getFollowersCount(@PathVariable("userId") Long userId);
    
    @GetMapping("/api/social/following/{userId}/count")
    Integer getFollowingCount(@PathVariable("userId") Long userId);
}