package com.revhub.search.controller;

import com.revhub.search.dto.SearchResultDTO;
import com.revhub.search.service.SearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/search")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class SearchController {

    private final SearchService searchService;

    @GetMapping("/users")
    public ResponseEntity<List<SearchResultDTO>> searchUsers(@RequestParam String q) {
        return ResponseEntity.ok(searchService.searchUsers(q));
    }

    @GetMapping("/posts")
    public ResponseEntity<List<SearchResultDTO>> searchPosts(@RequestParam String query) {
        return ResponseEntity.ok(searchService.searchPosts(query));
    }

    @GetMapping("/all")
    public ResponseEntity<List<SearchResultDTO>> searchAll(@RequestParam String query) {
        return ResponseEntity.ok(searchService.searchAll(query));
    }

    @GetMapping("/hashtags")
    public ResponseEntity<List<String>> searchHashtags(@RequestParam String query) {
        return ResponseEntity.ok(searchService.searchHashtags(query));
    }
}
