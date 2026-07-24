package com.cognizant.springlearn.controller;

import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping
public class AuthenticationController {

    private static final Logger LOGGER = LoggerFactory.getLogger(AuthenticationController.class);
    private static final String SECRET_KEY = "secretkey";

    private final AuthenticationManager authenticationManager;

    public AuthenticationController(AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }

    @GetMapping("/authenticate")
    public Map<String, String> authenticate(@RequestHeader("Authorization") String authHeader) {
        LOGGER.info("START");
        LOGGER.debug("Authorization header: {}", authHeader);

        UsernamePasswordAuthenticationToken authRequest = getAuthRequest(authHeader);
        Authentication authentication = authenticationManager.authenticate(authRequest);
        String user = authentication.getName();
        List<String> roles = authentication.getAuthorities().stream()
                .map(Object::toString)
                .toList();
        String token = generateJwt(user, roles);

        Map<String, String> response = new HashMap<>();
        response.put("token", token);

        LOGGER.info("END");
        return response;
    }

    private UsernamePasswordAuthenticationToken getAuthRequest(String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Basic ")) {
            return null;
        }
        String encodedCredentials = authHeader.substring("Basic ".length());
        byte[] decodedBytes = Base64.getDecoder().decode(encodedCredentials);
        String credentials = new String(decodedBytes, StandardCharsets.UTF_8);
        LOGGER.debug("Decoded credentials: {}", credentials);

        String[] parts = credentials.split(":", 2);
        if (parts.length != 2) {
            return null;
        }

        return new UsernamePasswordAuthenticationToken(parts[0], parts[1]);
    }

    private String generateJwt(String user, List<String> roles) {
        JwtBuilder builder = Jwts.builder();
        builder.setSubject(user);
        builder.claim("roles", roles);
        builder.setIssuedAt(new Date());
        builder.setExpiration(new Date((new Date()).getTime() + 1200000));
        builder.signWith(SignatureAlgorithm.HS256, SECRET_KEY);
        return builder.compact();
    }
}
