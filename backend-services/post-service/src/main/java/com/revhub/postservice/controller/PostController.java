package com.revhub.postservice.controller;

import com.revhub.postservice.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/posts")
public class PostController {
    
    @Autowired
    private PostService postService;
    
    @GetMapping("/user/{userId}/count")
    public ResponseEntity<Integer> getUserPostCount(@PathVariable Long userId) {
        Integer count = postService.getUserPostCount(userId);
        return ResponseEntity.ok(count);
    }
}