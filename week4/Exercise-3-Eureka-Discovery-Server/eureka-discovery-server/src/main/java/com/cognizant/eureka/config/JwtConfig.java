package com.cognizant.eureka.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

/**
 * JWT Configuration class that holds JWT-related properties.
 * These properties are used by JwtTokenProvider for token creation and validation.
 */
@Configuration
public class JwtConfig {

    @Value("${spring.security.jwt.secret}")
    private String secret;

    @Value("${spring.security.jwt.expiration}")
    private long expiration;

    /**
     * Get the JWT secret key.
     *
     * @return JWT secret key
     */
    public String getSecret() {
        return secret;
    }

    /**
     * Get the JWT token expiration time in milliseconds.
     *
     * @return JWT expiration time
     */
    public long getExpiration() {
        return expiration;
    }
}
