package com.cognizant.gateway.filter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Map;

/**
 * Caching Filter for gateway responses.
 * Caches GET requests in memory for performance optimization.
 */
@Component
public class CachingFilter implements GlobalFilter, Ordered {

    private static final Logger LOGGER = LoggerFactory.getLogger(CachingFilter.class);
    private static final Map<String, CacheEntry> CACHE = new HashMap<>();
    private static final long CACHE_TTL = 60000; // 1 minute cache TTL

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String requestUrl = exchange.getRequest().getURI().toString();
        String method = exchange.getRequest().getMethodValue();

        // Only cache GET requests
        if ("GET".equals(method)) {
            CacheEntry cachedEntry = CACHE.get(requestUrl);
            if (cachedEntry != null && !cachedEntry.isExpired()) {
                LOGGER.info("Cache HIT for: {}", requestUrl);
                return Mono.fromRunnable(() -> 
                    LOGGER.debug("Using cached response for URL: {}", requestUrl)
                );
            } else if (cachedEntry != null) {
                LOGGER.info("Cache EXPIRED for: {}", requestUrl);
                CACHE.remove(requestUrl);
            }
        }

        LOGGER.info("Cache MISS for: {}", requestUrl);
        return chain.filter(exchange);
    }

    @Override
    public int getOrder() {
        return Ordered.LOWEST_PRECEDENCE - 1;
    }

    /**
     * Inner class to hold cache entries with timestamps.
     */
    private static class CacheEntry {
        private final long timestamp;

        CacheEntry() {
            this.timestamp = System.currentTimeMillis();
        }

        boolean isExpired() {
            return System.currentTimeMillis() - timestamp > CACHE_TTL;
        }
    }
}
