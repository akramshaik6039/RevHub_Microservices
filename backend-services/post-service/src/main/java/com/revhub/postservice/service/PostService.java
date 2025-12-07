package com.revhub.postservice.service;

import com.revhub.postservice.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PostService {
    
    @Autowired
    private PostRepository postRepository;
    
    public Integer getUserPostCount(Long userId) {
        return postRepository.countByAuthorId(userId);
    }
}