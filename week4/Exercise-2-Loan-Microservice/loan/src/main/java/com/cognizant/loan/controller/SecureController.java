package com.cognizant.loan.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.security.Principal;

/**
 * Secure REST controller demonstrating OAuth2 protected endpoints.
 * All endpoints require a valid JWT token for access.
 */
@RestController
public class SecureController {

    /**
     * Secure endpoint that returns a protected message.
     * Requires valid OAuth2 JWT token.
     *
     * @return A secure message confirming authentication
     */
    @GetMapping("/secure")
    public String secure() {
        return "This is a secure endpoint - Access Granted!";
    }

    /**
     * Endpoint that returns authenticated user information.
     * Requires valid OAuth2 JWT token.
     *
     * @param principal The authenticated user principal
     * @return User information from the JWT token
     */
    @GetMapping("/user-info")
    public String userInfo(Principal principal) {
        return "Authenticated user: " + (principal != null ? principal.getName() : "Unknown");
    }

    /**
     * Secure loan service endpoint.
     * Requires valid OAuth2 JWT token.
     *
     * @return Confirmation that loan service is accessible
     */
    @GetMapping("/loans/protected")
    public String protectedLoans() {
        return "Protected loans endpoint - Authorization verified!";
    }
}
