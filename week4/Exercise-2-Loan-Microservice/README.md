# Exercise 2 - Loan Microservice with OAuth2 Resource Server

This module implements a Spring Boot 3 REST microservice for loan details with OAuth2 Resource Server configuration for centralized authentication and authorization.

## Project Overview
The service exposes REST endpoints for loan details that are protected by OAuth2 JWT token validation. It demonstrates:
- OAuth2 Resource Server configuration
- JWT token validation
- Protected endpoints requiring authentication
- User information retrieval from JWT claims

## Folder Structure
```text
Exercise-2-Loan-Microservice/
└── loan/
    ├── pom.xml
    ├── README.md
    ├── .gitignore
    ├── mvnw
    ├── mvnw.cmd
    └── src/
        ├── main/
        │   ├── java/
        │   │   └── com/
        │   │       └── cognizant/
        │   │           └── loan/
        │   │               ├── LoanApplication.java
        │   │               ├── config/
        │   │               │   └── ResourceServerConfig.java
        │   │               ├── controller/
        │   │               │   ├── LoanController.java
        │   │               │   └── SecureController.java
        │   │               ├── service/
        │   │               │   └── LoanService.java
        │   │               └── model/
        │   │                   └── Loan.java
        │   └── resources/
        │       ├── application.yml
        │       └── application.properties
        └── test/
```

## Technologies Used
- Java 17
- Spring Boot 3.x
- Spring Security
- Spring Cloud OAuth2 Resource Server
- JWT Token Validation
- Maven
- Spring Web
- Spring Boot DevTools

## How to Run
```bash
cd loan
mvn clean install
mvn spring-boot:run
```

## API Endpoints

### Public Endpoint (if configured to allow)
- GET /loans/{number} - Retrieve loan details by number

### Protected Endpoints (Require OAuth2 JWT Token)
- GET /secure - Returns a secure message confirming authentication
- GET /user-info - Returns authenticated user information from JWT
- GET /loans/protected - Protected loan service endpoint

All protected endpoints require a valid JWT token in the Authorization header:
```
Authorization: Bearer <JWT_TOKEN>
```

### Example OAuth2 Configuration
The application is configured to validate JWT tokens from Google's OAuth2 provider:
```yaml
spring:
  security:
    oauth2:
      resourceserver:
        jwt:
          issuer-uri: https://accounts.google.com
          jwk-set-uri: https://www.googleapis.com/oauth2/v3/certs
```

## Testing the OAuth2 Resource Server

### 1. Test Without Token (Should Fail - 401 Unauthorized)
```bash
curl -X GET http://localhost:8081/secure
# Response: 401 Unauthorized
```

### 2. Test With Valid JWT Token
First, obtain a JWT token from the OAuth2 provider, then use it:
```bash
curl -X GET http://localhost:8081/secure \
  -H "Authorization: Bearer <YOUR_JWT_TOKEN>"
# Response: "This is a secure endpoint - Access Granted!"
```

### 3. Postman Testing
1. Create a new GET request
2. URL: `http://localhost:8081/secure`
3. Go to **Authorization** tab
4. Select Type: **Bearer Token**
5. Paste your JWT token
6. Click Send
7. Should receive: `"This is a secure endpoint - Access Granted!"`

### 4. Test User Information Endpoint
```bash
curl -X GET http://localhost:8081/user-info \
  -H "Authorization: Bearer <YOUR_JWT_TOKEN>"
# Response: "Authenticated user: <user_id_from_jwt>"
```

## Key Implementation Details

### ResourceServerConfig.java
- Enables Spring Security with `@EnableWebSecurity`
- Configures OAuth2 Resource Server with JWT validation
- All requests require valid JWT token for authentication

### SecureController.java
- Demonstrates protected endpoints
- Requires valid OAuth2 JWT token
- Shows how to access authenticated user information
- Provides multiple secure endpoint examples

### application.yml
- Configures JWT issuer URI for token validation
- Sets JWK Set URI for public key retrieval
- Spring automatically validates JWT signature and claims
