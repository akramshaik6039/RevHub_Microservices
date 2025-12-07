package com.revhub.socialservice.controller;

import com.revhub.socialservice.service.SocialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/social")
public class SocialController {
    
    @Autowired
    private SocialService socialService;
    
    @GetMapping("/followers/{userId}/count")
    public ResponseEntity<Integer> getFollowersCount(@PathVariable Long userId) {
        Integer count = socialService.getFollowersCount(userId);
        return ResponseEntity.ok(count);
    }
    
    @GetMapping("/following/{userId}/count")
    public ResponseEntity<Integer> getFollowingCount(@PathVariable Long userId) {
        Integer count = socialService.getFollowingCount(userId);
        return ResponseEntity.ok(count);
    }
}