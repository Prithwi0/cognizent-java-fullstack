package com.cognizant.eureka.controller;

import com.cognizant.eureka.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * Secure REST controller demonstrating JWT-based authentication.
 * Endpoints for generating, validating, and using JWT tokens.
 */
@RestController
public class SecureController {

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    /**
     * Public endpoint for home page.
     *
     * @return Welcome message
     */
    @GetMapping("/")
    public String home() {
        return "Welcome to Eureka Discovery Server with JWT Authentication!";
    }

    /**
     * Public endpoint to generate JWT token.
     * In a real application, this would validate username and password first.
     *
     * @param username The username for which to generate token
     * @return JWT token and other information
     */
    @GetMapping("/login")
    public Map<String, Object> login(@RequestParam String username) {
        String token = jwtTokenProvider.createToken(username);
        Map<String, Object> response = new HashMap<>();
        response.put("message", "JWT Token generated successfully");
        response.put("token", token);
        response.put("type", "Bearer");
        response.put("username", username);
        response.put("expiresIn", 3600);
        return response;
    }

    /**
     * Secure endpoint that returns a protected message.
     * Requires valid JWT token in Authorization header.
     *
     * @return A secure message
     */
    @GetMapping("/secure")
    public String secure() {
        return "This is a secure endpoint - JWT validation successful!";
    }

    /**
     * Secure endpoint demonstrating JWT token information.
     * Requires valid JWT token in Authorization header.
     *
     * @return Secure information
     */
    @GetMapping("/jwt-info")
    public Map<String, Object> jwtInfo() {
        Map<String, Object> info = new HashMap<>();
        info.put("message", "JWT Token Validation Successful");
        info.put("service", "Eureka Discovery Server");
        info.put("authentication", "JWT Based");
        info.put("status", "AUTHORIZED");
        return info;
    }

    /**
     * Protected endpoint for Eureka service information.
     * Requires valid JWT token.
     *
     * @return Service information
     */
    @GetMapping("/service-info")
    public Map<String, Object> serviceInfo() {
        Map<String, Object> info = new HashMap<>();
        info.put("service_name", "Eureka Discovery Server");
        info.put("version", "1.0.0");
        info.put("port", 8761);
        info.put("authentication_enabled", true);
        info.put("token_type", "JWT");
        return info;
    }

    /**
     * Test endpoint for secure communication.
     * Requires valid JWT token.
     *
     * @param message Optional message parameter
     * @return Echoed response with authentication info
     */
    @PostMapping("/secure-message")
    public Map<String, Object> secureMessage(@RequestBody(required = false) Map<String, String> payload) {
        Map<String, Object> response = new HashMap<>();
        response.put("received_message", payload != null ? payload.get("message") : "No message provided");
        response.put("authentication_status", "VERIFIED");
        response.put("timestamp", System.currentTimeMillis());
        return response;
    }
}
