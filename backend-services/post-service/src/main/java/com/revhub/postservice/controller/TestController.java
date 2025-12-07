package com.revhub.postservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/")
    public String home() {
        return "Post Service is running!";
    }

    @GetMapping("/test")
    public String test() {
        return "Post Service test endpoint working!";
    }
}