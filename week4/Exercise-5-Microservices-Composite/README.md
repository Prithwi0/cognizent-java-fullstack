# Exercise 5 - Microservices Composite

This exercise contains four Spring Boot applications:
- customer-service
- account-service
- loan-service
- composite-service

## Features
- composite-service calls account-service and loan-service
- GET /customer/{id} returns a combined response with customer details, account, and loan

## Run
1. Start account-service
2. Start loan-service
3. Start composite-service

Then access:
```text
http://localhost:8085/customer/1
```
