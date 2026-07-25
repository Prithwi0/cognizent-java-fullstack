package com.cognizant.account;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Application Class for the Account Microservice.
 * This class bootstrap and launch the Spring Boot application.
 */
@SpringBootApplication
public class AccountApplication {

    /**
     * The main method that starts the Spring Boot application context.
     *
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(AccountApplication.class, args);
    }
}
