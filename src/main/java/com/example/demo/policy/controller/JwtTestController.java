package com.example.demo.policy.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class JwtTestController {

    @GetMapping("/public")
    public String publicEndpoint() {
        return "This endpoint is public, no JWT needed.";
    }

    @GetMapping("/protected")
    public String protectedEndpoint() {
        return "You hit a protected endpoint! JWT passed.";
    }
}