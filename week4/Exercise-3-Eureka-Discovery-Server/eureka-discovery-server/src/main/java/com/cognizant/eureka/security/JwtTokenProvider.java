package com.cognizant.eureka.security;

import com.cognizant.eureka.config.JwtConfig;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import java.util.Date;

/**
 * JWT Token Provider for creating, validating, and extracting information from JWT tokens.
 * Uses JJWT library for JWT operations.
 */
@Component
public class JwtTokenProvider {

    @Autowired
    private JwtConfig jwtConfig;

    /**
     * Create a JWT token for the given username.
     *
     * @param username The username for which to create the token
     * @return JWT token string
     */
    public String createToken(String username) {
        Claims claims = Jwts.claims().setSubject(username);
        Date now = new Date();
        Date validity = new Date(now.getTime() + jwtConfig.getExpiration());

        return Jwts.builder()
                .setClaims(claims)
                .setIssuedAt(now)
                .setExpiration(validity)
                .signWith(SignatureAlgorithm.HS256, jwtConfig.getSecret())
                .compact();
    }

    /**
     * Validate JWT token.
     *
     * @param token JWT token string to validate
     * @return true if token is valid, false otherwise
     */
    public boolean validateToken(String token) {
        try {
            Jwts.parser().setSigningKey(jwtConfig.getSecret()).parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get username from JWT token.
     *
     * @param token JWT token string
     * @return Username extracted from token
     */
    public String getUsername(String token) {
        return Jwts.parser().setSigningKey(jwtConfig.getSecret()).parseClaimsJws(token).getBody().getSubject();
    }

    /**
     * Get Authentication object from JWT token.
     *
     * @param token JWT token string
     * @return Authentication object
     */
    public Authentication getAuthentication(String token) {
        String username = getUsername(token);
        return new UsernamePasswordAuthenticationToken(username, null, null);
    }
}
