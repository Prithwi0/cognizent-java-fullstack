package com.cognizant.account.service;

import com.cognizant.account.model.Account;
import org.springframework.stereotype.Service;

/**
 * Account Service Class.
 * Handles the business logic for the Account microservice.
 * Follows layered architecture patterns and returns dummy data.
 */
@Service
public class AccountService {

    /**
     * Retrieves the Account details for the given account number.
     * Generates and returns a dummy Account object as per specifications.
     *
     * @param number The unique bank account number
     * @return An Account object containing dummy details
     * @throws IllegalArgumentException if the account number is invalid
     */
    public Account getAccount(String number) {
        if (number == null || number.isBlank()) {
            throw new IllegalArgumentException("Account number is required");
        }

        // Return mock data for demonstration purposes
        return new Account(number, "Savings", 234343.0);
    }
}
