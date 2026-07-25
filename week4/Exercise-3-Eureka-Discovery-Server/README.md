# Exercise 3 - Eureka Discovery Server with JWT Authentication

This module implements a Spring Cloud Netflix Eureka Discovery Server with JWT-based authentication for secure communication.

## Project Overview
The service demonstrates:
- JWT token creation and validation
- Secure communication using JWT tokens
- JJWT library for JWT operations
- Stateless authentication with JWT
- Protected endpoints requiring valid JWT tokens
- Token expiration and validation

## Folder Structure
```text
Exercise-3-Eureka-Discovery-Server/
└── eureka-discovery-server/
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
        │   │           └── eureka/
        │   │               ├── EurekaDiscoveryServerApplication.java
        │   │               ├── config/
        │   │               │   ├── JwtConfig.java
        │   │               │   └── SecurityConfig.java
        │   │               ├── security/
        │   │               │   ├── JwtTokenProvider.java
        │   │               │   └── JwtTokenFilter.java
        │   │               └── controller/
        │   │                   └── SecureController.java
        │   └── resources/
        │       ├── application.yml
        │       └── application.properties
        └── test/
```

## Technologies Used
- Java 17
- Spring Boot 3.3.2
- Spring Cloud Netflix Eureka Server
- Spring Security
- JJWT (JSON Web Token) Library
- Maven
- Spring Boot DevTools

## Maven Commands
```bash
mvn clean install
mvn spring-boot:run
```

## How to Run
```bash
cd eureka-discovery-server
mvn spring-boot:run
```

## JWT Configuration
The application is configured with JWT properties in `application.yml`:
```yaml
spring:
  security:
    jwt:
      secret: your-secret-key-change-this-in-production-to-a-strong-key
      expiration: 3600000  # 1 hour in milliseconds
```

## API Endpoints

### Public Endpoints (No Authentication Required)
- `GET /` - Welcome message
- `GET /login?username=user1` - Generate JWT token
- `GET /eureka/**` - Eureka dashboard access

### Protected Endpoints (Require JWT Token)
- `GET /secure` - Protected endpoint returning success message
- `GET /jwt-info` - JWT validation information
- `GET /service-info` - Eureka service information
- `POST /secure-message` - Send secure message with authentication verification

## Testing the JWT Authentication

### Step 1: Generate JWT Token
```bash
curl -X GET "http://localhost:8761/login?username=admin"
```

Response:
```json
{
  "message": "JWT Token generated successfully",
  "token": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJhZG1pbiIsImlhdCI6MTY5MDAwMDAwMCwiZXhwIjoxNjkwMDAzNjAwfQ.XYZ...",
  "type": "Bearer",
  "username": "admin",
  "expiresIn": 3600
}
```

### Step 2: Access Protected Endpoint Without Token (Should Fail)
```bash
curl -X GET "http://localhost:8761/secure"
```

Response: 401 Unauthorized or error

### Step 3: Access Protected Endpoint With JWT Token
```bash
curl -X GET "http://localhost:8761/secure" \
  -H "Authorization: Bearer <YOUR_JWT_TOKEN>"
```

Response: "This is a secure endpoint - JWT validation successful!"

### Step 4: Get JWT Information
```bash
curl -X GET "http://localhost:8761/jwt-info" \
  -H "Authorization: Bearer <YOUR_JWT_TOKEN>"
```

Response:
```json
{
  "message": "JWT Token Validation Successful",
  "service": "Eureka Discovery Server",
  "authentication": "JWT Based",
  "status": "AUTHORIZED"
}
```

### Step 5: Get Service Information
```bash
curl -X GET "http://localhost:8761/service-info" \
  -H "Authorization: Bearer <YOUR_JWT_TOKEN>"
```

Response:
```json
{
  "service_name": "Eureka Discovery Server",
  "version": "1.0.0",
  "port": 8761,
  "authentication_enabled": true,
  "token_type": "JWT"
}
```

### Step 6: Send Secure Message
```bash
curl -X POST "http://localhost:8761/secure-message" \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <YOUR_JWT_TOKEN>" \
  -d '{"message": "Hello from JWT authenticated client"}'
```

Response:
```json
{
  "received_message": "Hello from JWT authenticated client",
  "authentication_status": "VERIFIED",
  "timestamp": 1690000000000
}
```

### Step 7: Test with Postman

**Generate Token:**
1. Create new GET request to: `http://localhost:8761/login?username=admin`
2. Click Send
3. Copy the `token` value

**Access Protected Endpoint:**
1. Create new GET request to: `http://localhost:8761/secure`
2. Go to **Authorization** tab
3. Select Type: **Bearer Token**
4. Paste the token value
5. Click Send
6. Should receive: "This is a secure endpoint - JWT validation successful!"

## Key Implementation Details

### JwtConfig.java
- Reads JWT secret and expiration from `application.yml`
- Provides getters for JWT configuration values
- Used by JwtTokenProvider for token operations

### JwtTokenProvider.java
- `createToken()` - Creates new JWT token with expiration
- `validateToken()` - Validates token signature and expiration
- `getUsername()` - Extracts username from token claims
- `getAuthentication()` - Returns Spring Authentication object

### JwtTokenFilter.java
- Extends OncePerRequestFilter for single execution per request
- Extracts Bearer token from Authorization header
- Validates token using JwtTokenProvider
- Sets authentication in SecurityContext if token is valid

### SecurityConfig.java
- `@EnableWebSecurity` enables Spring Security
- Configures stateless session management (important for JWT)
- Adds JwtTokenFilter before UsernamePasswordAuthenticationFilter
- Permits public endpoints without authentication
- Disables CSRF (required for stateless JWT authentication)

### SecureController.java
- Provides endpoints for JWT token generation and validation
- Demonstrates both public and protected endpoints
- Shows different ways to access secured resources

## How to Access the Eureka Dashboard
Open the following URL in your browser:
```text
http://localhost:8761/
```
Note: Dashboard access is configured as public for ease of access.

## JWT Token Structure
JWT tokens consist of three parts separated by dots:
```
header.payload.signature
```

Example token decode:
```
Header: {"alg":"HS256","typ":"JWT"}
Payload: {"sub":"admin","iat":1690000000,"exp":1690003600}
Signature: Cryptographically signed using the secret key
```

## Security Best Practices
1. **Change the JWT secret** in production to a strong, random key
2. **Use HTTPS** for all JWT-based communication in production
3. **Store tokens securely** on the client side
4. **Implement token refresh** mechanism for long-lived sessions
5. **Add token revocation** capability for logout functionality
6. **Monitor token expiration** and implement automatic refresh
