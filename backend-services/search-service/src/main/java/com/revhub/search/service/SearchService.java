package com.revhub.search.service;

import com.revhub.search.dto.SearchResultDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SearchService {

    private final RestTemplate restTemplate;

    public List<SearchResultDTO> searchUsers(String query) {
        try {
            String url = "http://localhost:8081/profile/search?query=" + query;
            SearchResultDTO[] results = restTemplate.getForObject(url, SearchResultDTO[].class);
            return results != null ? Arrays.asList(results) : new ArrayList<>();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public List<SearchResultDTO> searchPosts(String query) {
        try {
            String url = "http://localhost:8082/posts/search?query=" + query;
            SearchResultDTO[] results = restTemplate.getForObject(url, SearchResultDTO[].class);
            return results != null ? Arrays.asList(results) : new ArrayList<>();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public List<SearchResultDTO> searchAll(String query) {
        List<SearchResultDTO> allResults = new ArrayList<>();
        allResults.addAll(searchUsers(query));
        allResults.addAll(searchPosts(query));
        return allResults;
    }

    public List<String> searchHashtags(String query) {
        try {
            String url = "http://localhost:8082/posts/hashtags?query=" + query;
            String[] results = restTemplate.getForObject(url, String[].class);
            return results != null ? Arrays.asList(results) : new ArrayList<>();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}
