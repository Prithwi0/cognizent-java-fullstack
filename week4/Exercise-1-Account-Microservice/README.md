# Exercise 1 - Account Microservice with OAuth2/OIDC Centralized Authentication

This module implements a Spring Boot 3 REST microservice with centralized OAuth2/OIDC authentication using an external identity provider (Google).

## Project Overview
The service demonstrates:
- OAuth2 login flow with OIDC provider integration
- Centralized authentication using Google as the OAuth2 provider
- OIDC user information retrieval and display
- Protected endpoints requiring OAuth2 authentication
- User profile information extraction from OAuth2 tokens

## Prerequisites
To use this application with Google OAuth2, you need:
1. Google Cloud Project with OAuth2 credentials
2. Client ID and Client Secret from Google Cloud Console
3. Authorized redirect URI configured as: `http://localhost:8080/login/oauth2/code/google`

## Configuration Steps

### 1. Update application.yml
Replace `YOUR_GOOGLE_CLIENT_ID` and `YOUR_GOOGLE_CLIENT_SECRET` with your actual credentials:
```yaml
spring:
  security:
    oauth2:
      client:
        registration:
          google:
            client-id: YOUR_GOOGLE_CLIENT_ID
            client-secret: YOUR_GOOGLE_CLIENT_SECRET
```

### 2. Run the Application
```bash
mvn clean install
mvn spring-boot:run
```

The application will start on port 8080.

## API Endpoints

### Public Endpoints
- `GET /` - Welcome message (no authentication required)

### Protected Endpoints (Require OAuth2 Login)
- `GET /user` - Returns authenticated user principal
- `GET /user-info` - Returns detailed OIDC user information including:
  - Subject (sub)
  - Email
  - Full name, given name, family name
  - Picture URL
  - Email verification status
  - Locale
  - All OIDC claims

- `GET /account/summary` - Returns account summary for authenticated user
- `GET /logout` - Logout endpoint

## Testing the OAuth2 Login

### 1. Navigate to Home Page
```
http://localhost:8080/
```
Response: "Welcome to Account Service with OAuth2 Authentication!"

### 2. Access Protected Resource
Navigate to:
```
http://localhost:8080/user
```
This will redirect you to Google's login page (if not already logged in), then display your user information.

### 3. View Detailed User Information
After logging in, navigate to:
```
http://localhost:8080/user-info
```
Response:
```json
{
  "subject": "110169...",
  "email": "user@example.com",
  "name": "John Doe",
  "given_name": "John",
  "family_name": "Doe",
  "picture": "https://...",
  "email_verified": true,
  "locale": "en",
  "claims": { ... }
}
```

### 4. Account Summary
```
http://localhost:8080/account/summary
```
Response:
```json
{
  "message": "Account summary for authenticated user",
  "authenticated_user": "110169...",
  "account_status": "ACTIVE",
  "service_name": "Account Service"
}
```

### 5. Logout
```
http://localhost:8080/logout
```

## Key Implementation Details

### SecurityConfig.java
- `@EnableWebSecurity` annotation enables Spring Security
- `.oauth2Login()` enables OAuth2 login flow
- Public endpoints: `/`, `/login`, `/login/**`, `/actuator/**`
- Protected endpoints require authentication
- Default success URL redirects to `/user`
- Logout configuration removes session and cookies

### UserController.java
- `@GetMapping("/user")` returns Principal (authenticated user info)
- `@GetMapping("/user-info")` returns detailed OIDC claims using `@AuthenticationPrincipal OidcUser`
- Demonstrates accessing user profile information from OIDC provider
- Multiple endpoints showing different ways to access user data

### application.yml
- OAuth2 client registration for Google
- OIDC provider configuration:
  - Authorization URI: Google's OAuth2 authorization endpoint
  - Token URI: Google's token endpoint
  - User Info URI: Google's user info endpoint
  - User Name Attribute: Uses "sub" claim as username

## OAuth2 Flow Diagram
```
1. User accesses protected endpoint
2. Browser redirects to /login
3. Spring Security redirects to Google Authorization Server
4. User logs in with Google credentials
5. Google redirects back with authorization code
6. Spring exchanges code for access token + ID token
7. ID token is validated (OIDC)
8. User is authenticated and redirected to success URL
9. Application displays user information
```

## Technologies Used
- Java 17
- Spring Boot 3.3.2
- Spring Security with OAuth2 Client
- OpenID Connect (OIDC)
- Google as OAuth2 Provider
- Maven
