package com.cognizant.gateway.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * Fallback controller for circuit breaker fallback responses.
 * Returns graceful error responses when downstream services are unavailable.
 */
@RestController
@RequestMapping("/fallback")
public class FallbackController {

    private static final Logger LOGGER = LoggerFactory.getLogger(FallbackController.class);

    /**
     * Fallback endpoint for customer service.
     * Called when customer service is unavailable.
     *
     * @return Fallback response
     */
    @GetMapping("/customer")
    @PostMapping("/customer")
    public Map<String, Object> customerServiceFallback() {
        LOGGER.warn("Customer Service is currently unavailable. Returning fallback response.");
        Map<String, Object> response = new HashMap<>();
        response.put("status", "SERVICE_UNAVAILABLE");
        response.put("message", "Customer Service is temporarily unavailable");
        response.put("service", "customer-service");
        response.put("fallback", true);
        response.put("timestamp", System.currentTimeMillis());
        response.put("recommendation", "Please try again later");
        return response;
    }

    /**
     * Fallback endpoint for billing service.
     * Called when billing service is unavailable.
     *
     * @return Fallback response
     */
    @GetMapping("/billing")
    @PostMapping("/billing")
    public Map<String, Object> billingServiceFallback() {
        LOGGER.warn("Billing Service is currently unavailable. Returning fallback response.");
        Map<String, Object> response = new HashMap<>();
        response.put("status", "SERVICE_UNAVAILABLE");
        response.put("message", "Billing Service is temporarily unavailable");
        response.put("service", "billing-service");
        response.put("fallback", true);
        response.put("timestamp", System.currentTimeMillis());
        response.put("recommendation", "Please try again later");
        return response;
    }

    /**
     * General gateway health check endpoint.
     *
     * @return Gateway status
     */
    @GetMapping("/health")
    public Map<String, Object> gatewayHealth() {
        Map<String, Object> health = new HashMap<>();
        health.put("status", "UP");
        health.put("gateway", "api-gateway");
        health.put("timestamp", System.currentTimeMillis());
        health.put("features", new String[]{"rate-limiting", "caching", "path-rewriting", "circuit-breaker"});
        return health;
    }
}
