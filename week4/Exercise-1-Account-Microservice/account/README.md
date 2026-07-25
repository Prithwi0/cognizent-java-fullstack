# Account Microservice (Exercise 1)

This project is a clean, production-ready REST API implementing the Account microservice for the Cognizant DeepSkilling Week 4 Assignment. It follows a clean layered architecture using Spring Boot 3.x and Java 17.

## Folder Structure

```text
Exercise-1-Account-Microservice/
└── account/
    ├── pom.xml
    ├── README.md
    ├── .gitignore
    └── src/
        ├── main/
        │   ├── java/
        │   │   └── com/
        │   │       └── cognizant/
        │   │           └── account/
        │   │               ├── AccountApplication.java
        │   │               ├── controller/
        │   │               │   └── AccountController.java
        │   │               ├── service/
        │   │               │   └── AccountService.java
        │   │               └── model/
        │   │                   └── Account.java
        │   └── resources/
        │       └── application.properties
        └── test/
```

## Technologies Used
- **Java 17**
- **Spring Boot 3.x**
- **Spring Web**
- **Spring Boot DevTools**
- **Maven**

## How to Run Using Maven

Navigate to the project root (`Exercise-1-Account-Microservice/account`) and execute:

```bash
# Clean and build the application
mvn clean install

# Run the Spring Boot application
mvn spring-boot:run
```

The application will start on port `8080`.

## API Endpoint
### Get Account Details
Retrieve details of a bank account by its account number.

- **URL**: `/accounts/{number}`
- **Method**: `GET`
- **Headers**: `Accept: application/json`

### Expected JSON Response
```json
{
  "number": "00987987973432",
  "type": "Savings",
  "balance": 234343.0
}
```

## Postman Testing Steps

1. Open **Postman**.
2. Click on **New** -> **HTTP Request**.
3. Set the request method to **GET**.
4. Enter the request URL:
   `http://localhost:8080/accounts/00987987973432`
5. Click **Send**.
6. Verify the status code is `200 OK` and the returned JSON matches the expected structure.
