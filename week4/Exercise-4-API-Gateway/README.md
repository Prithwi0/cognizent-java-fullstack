# Exercise 4 - API Gateway with Rate Limiting, Caching, and Path Rewriting

This exercise implements an advanced Spring Cloud Gateway with rate limiting, caching, path rewriting, and circuit breaker pattern for managing requests to multiple microservices.

## Project Overview
The API Gateway demonstrates advanced features for production-ready API gateway implementation:
- **Rate Limiting**: Request throttling per user using Resilience4j
- **Caching**: In-memory caching for GET requests
- **Path Rewriting**: URL transformation before routing
- **Circuit Breaker**: Fallback handling for unavailable services
- **Service Discovery**: Eureka-based dynamic service discovery
- **Global Logging Filter**: Request/response logging

## Microservices Architecture
This exercise contains multiple Spring Boot applications:
- **eureka-server**: Service discovery registry (port 8761)
- **greet-service**: Sample greeting service (port 8082)
- **api-gateway**: API Gateway (port 9090)
- Supports routing to: Customer Service & Billing Service (via load balancing)

## Features

### 1. Rate Limiting
- Per-user rate limiting using Redis-backed token bucket algorithm
- Configurable rates per service:
  - Customer Service: 10 req/s, burst 20
  - Billing Service: 15 req/s, burst 30
  - Greet Service: 20 req/s, burst 40
- Returns 429 (Too Many Requests) when limit exceeded

### 2. Caching
- In-memory cache for GET requests
- 1-minute TTL (Time To Live)
- Automatic cache invalidation
- Cache hit/miss logging

### 3. Path Rewriting
- Strips service prefix from request paths
- Examples:
  - `/customer-service/users` → `/users` → customer-service
  - `/billing-service/bills` → `/bills` → billing-service
  - `/greet/hello` → `/hello` → greet-service

### 4. Circuit Breaker Pattern
- Automatically opens circuit when service is down
- Graceful fallback responses
- Configurable failure thresholds:
  - Sliding window: 10 calls
  - Failure rate: 50%
  - Wait duration in open state: 10 seconds

### 5. Retry Logic
- Automatic retry on specific HTTP errors
- Customer Service: 3 retries
- Billing Service: 2 retries
- Greet Service: Configured via properties

## Folder Structure
```
Exercise-4-API-Gateway/
├── api-gateway/
│   ├── pom.xml
│   ├── README.md
│   └── src/main/
│       ├── java/com/cognizant/gateway/
│       │   ├── ApiGatewayApplication.java
│       │   ├── config/
│       │   │   ├── RouteConfig.java
│       │   │   └── SecurityConfig.java (if added)
│       │   ├── controller/
│       │   │   └── FallbackController.java
│       │   └── filter/
│       │       ├── LogFilter.java
│       │       └── CachingFilter.java
│       └── resources/
│           ├── application.yml
│           └── application.properties
├── greet-service/
│   ├── pom.xml
│   └── src/main/
├── eureka-server/
│   ├── pom.xml
│   └── src/main/
└── ...
```

## Technologies Used
- Java 17
- Spring Boot 3.3.2
- Spring Cloud Gateway
- Spring Cloud Netflix Eureka
- Resilience4j (Rate Limiter & Circuit Breaker)
- Spring Data Redis (for rate limiting)
- Maven

## Prerequisites
- Java 17 or higher
- Maven 3.6+
- Redis server running on localhost:6379 (for rate limiting)
- Eureka server accessible at http://localhost:8761/eureka/

## How to Run

### 1. Start Redis (for rate limiting)
```bash
# On Windows (if installed)
redis-server

# Or using Docker
docker run -d -p 6379:6379 redis:latest
```

### 2. Start Eureka Server
```bash
cd eureka-server
mvn spring-boot:run
```

### 3. Start Greet Service
```bash
cd greet-service
mvn spring-boot:run
```

### 4. Start API Gateway
```bash
cd api-gateway
mvn spring-boot:run
```

The API Gateway will start on port 9090 and register with Eureka.

## API Endpoints

### Greet Service (via Gateway)
```
GET http://localhost:9090/greet/greet
```
Response: "Hello from Greet Service"

### Customer Service (via Gateway)
```
GET http://localhost:9090/customer-service/customers
```
Path rewritten to: `/customers` on customer-service
Requires valid JWT token for exercise 2 integration

### Billing Service (via Gateway)
```
GET http://localhost:9090/billing-service/bills
```
Path rewritten to: `/bills` on billing-service
Requires valid JWT token for exercise 2 integration

### Gateway Health Check
```
GET http://localhost:9090/fallback/health
```
Response:
```json
{
  "status": "UP",
  "gateway": "api-gateway",
  "timestamp": 1690000000000,
  "features": ["rate-limiting", "caching", "path-rewriting", "circuit-breaker"]
}
```

### Fallback Endpoints (when services are down)
```
GET http://localhost:9090/fallback/customer
GET http://localhost:9090/fallback/billing
```

## Testing Rate Limiting

### Using curl with loop
```bash
# This will hit rate limit after 10 requests
for i in {1..15}; do 
  curl -X GET http://localhost:9090/greet/greet
  echo "Request $i"
done
```

### Using Apache Bench
```bash
ab -n 100 -c 10 http://localhost:9090/greet/greet
```

Expected: Some requests return 429 (Too Many Requests)

## Testing Caching

### First request (cache miss)
```bash
curl -X GET http://localhost:9090/greet/greet
# Logs: "Cache MISS for: ..."
```

### Second request within 1 minute (cache hit)
```bash
curl -X GET http://localhost:9090/greet/greet
# Logs: "Cache HIT for: ..."
```

### After 1 minute
```bash
curl -X GET http://localhost:9090/greet/greet
# Logs: "Cache MISS for: ..." (cache expired)
```

## Testing Path Rewriting

### Before rewriting (client sees)
```
GET http://localhost:9090/customer-service/users
```

### After rewriting (backend service sees)
```
GET /users on customer-service
```

## Testing Circuit Breaker

### When service is healthy
```bash
curl -X GET http://localhost:9090/customer-service/users
# Normal response from service
```

### When service fails repeatedly
```bash
# After 5+ failures in sliding window, circuit opens
curl -X GET http://localhost:9090/customer-service/users
# Returns fallback response
```

### Fallback Response
```json
{
  "status": "SERVICE_UNAVAILABLE",
  "message": "Customer Service is temporarily unavailable",
  "service": "customer-service",
  "fallback": true,
  "timestamp": 1690000000000,
  "recommendation": "Please try again later"
}
```

## Configuration

### Rate Limiting Configuration (application.yml)
```yaml
spring:
  cloud:
    gateway:
      routes:
        - id: customer-service-route
          filters:
            - name: RequestRateLimiter
              args:
                redis-rate-limiter:
                  replenish-rate: 10      # Requests per second
                  burst-capacity: 20      # Max burst
                key-resolver: "#{@userKeyResolver}"
```

### Circuit Breaker Configuration (application.yml)
```yaml
resilience4j:
  circuitbreaker:
    instances:
      customerServiceCircuitBreaker:
        slidingWindowSize: 10            # Number of calls to evaluate
        failureRateThreshold: 50         # Failure rate percentage
        slowCallRateThreshold: 50        # Slow call rate percentage
        slowCallDurationThreshold: 2s    # Threshold for slow calls
```

## Monitoring and Actuator Endpoints

### Gateway Health
```
GET http://localhost:9090/actuator/health
```

### Metrics
```
GET http://localhost:9090/actuator/metrics
```

### Circuit Breaker Status
```
GET http://localhost:9090/actuator/circuitbreakers
```

### Rate Limiter Status
```
GET http://localhost:9090/actuator/ratelimiters
```

### Prometheus Metrics
```
GET http://localhost:9090/actuator/prometheus
```

## Troubleshooting

### Rate Limiting not working
- Check Redis is running: `redis-cli ping` (should return PONG)
- Check application.yml has Redis configuration
- Check logs for Redis connection errors

### Circuit Breaker not triggering
- Ensure service is actually failing/unavailable
- Check failure rate threshold and sliding window size
- Monitor logs for circuit breaker state changes

### Path rewriting not working
- Verify regex pattern in RewritePath filter
- Check service names match in route configuration
- Enable DEBUG logging: `logging.level.org.springframework.cloud.gateway=DEBUG`

### Cache not working
- Check if request is GET method (only GET cached)
- Verify cache TTL hasn't expired (1 minute)
- Check logs for "Cache HIT" or "Cache MISS"

## Key Files

### RouteConfig.java
Configures routes with path rewriting and rate limiting. Provides `userKeyResolver` bean for rate limiting key generation.

### CachingFilter.java
Global filter for caching GET request responses with 1-minute TTL.

### FallbackController.java
Provides fallback responses when downstream services are unavailable.

### LogFilter.java
Global filter for logging all incoming requests with timestamp.

## Future Enhancements
1. Add distributed caching using Redis instead of in-memory
2. Implement authentication token validation at gateway level
3. Add request/response transformation
4. Implement load balancing strategies customization
5. Add distributed tracing with Spring Cloud Sleuth
6. Implement request metrics collection
7. Add API key validation
8. Implement CORS policy management
