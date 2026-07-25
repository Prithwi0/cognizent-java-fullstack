package com.cognizant.gateway.config;

import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Mono;

/**
 * Configures routes for the API gateway with advanced filtering, rate limiting, and path rewriting.
 * Routes are primarily configured in application.yml with programmatic route configuration here.
 */
@Configuration
public class RouteConfig {

    @Bean
    public KeyResolver userKeyResolver() {
        return exchange -> exchange.getPrincipal()
                .map(principal -> principal.getName())
                .defaultIfEmpty("anonymous")
                .switchIfEmpty(Mono.just(exchange.getRequest().getRemoteAddress().getAddress().getHostAddress()));
    }

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                // Customer Service Route
                .route("customer-service-route", r -> r
                        .path("/customer-service/**")
                        .uri("lb://customer-service"))
                // Billing Service Route
                .route("billing-service-route", r -> r
                        .path("/billing-service/**")
                        .uri("lb://billing-service"))
                // Greet Service Route
                .route("greet-service-route", r -> r
                        .path("/greet/**")
                        .uri("lb://greet-service"))
                .build();
    }
}
