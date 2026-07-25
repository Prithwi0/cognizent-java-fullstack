package com.cognizant.account.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.security.Principal;
import java.util.HashMap;
import java.util.Map;

/**
 * REST controller for handling OAuth2 authentication and user information.
 * Demonstrates OAuth2 login and OIDC user information retrieval.
 */
@RestController
public class UserController {

    /**
     * Public endpoint for home page.
     *
     * @return Welcome message
     */
    @GetMapping("/")
    public String home() {
        return "Welcome to Account Service with OAuth2 Authentication!";
    }

    /**
     * Endpoint to display authenticated user information.
     * Requires OAuth2 authentication.
     *
     * @param principal The authenticated user principal
     * @return Principal information
     */
    @GetMapping("/user")
    public Principal user(Principal principal) {
        return principal;
    }

    /**
     * Endpoint to get OIDC user details including claims.
     * Requires OAuth2 authentication with OIDC provider.
     *
     * @param oidcUser The OIDC user with claims
     * @return User information map
     */
    @GetMapping("/user-info")
    public Map<String, Object> userInfo(@AuthenticationPrincipal OidcUser oidcUser) {
        Map<String, Object> userInfo = new HashMap<>();
        if (oidcUser != null) {
            userInfo.put("subject", oidcUser.getSubject());
            userInfo.put("email", oidcUser.getEmail());
            userInfo.put("name", oidcUser.getFullName());
            userInfo.put("given_name", oidcUser.getGivenName());
            userInfo.put("family_name", oidcUser.getFamilyName());
            userInfo.put("picture", oidcUser.getPicture());
            userInfo.put("email_verified", oidcUser.getEmailVerified());
            userInfo.put("locale", oidcUser.getLocale());
            userInfo.put("claims", oidcUser.getClaims());
        }
        return userInfo;
    }

    /**
     * Endpoint to get account summary for authenticated user.
     * Requires OAuth2 authentication.
     *
     * @param principal The authenticated user
     * @return Account summary information
     */
    @GetMapping("/account/summary")
    public Map<String, String> accountSummary(Principal principal) {
        Map<String, String> summary = new HashMap<>();
        summary.put("message", "Account summary for authenticated user");
        summary.put("authenticated_user", principal.getName());
        summary.put("account_status", "ACTIVE");
        summary.put("service_name", "Account Service");
        return summary;
    }

    /**
     * Endpoint for logout.
     *
     * @return Logout confirmation message
     */
    @GetMapping("/logout")
    public String logout() {
        return "You have been logged out successfully";
    }
}
