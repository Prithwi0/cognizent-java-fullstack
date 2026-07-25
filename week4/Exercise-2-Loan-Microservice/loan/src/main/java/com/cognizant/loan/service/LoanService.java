package com.cognizant.loan.service;

import com.cognizant.loan.model.Loan;
import org.springframework.stereotype.Service;

/**
 * Service layer that returns hard-coded loan data for the exercise.
 */
@Service
public class LoanService {

    /**
     * Builds and returns a dummy loan response for the provided loan number.
     *
     * @param number loan number supplied in the request path
     * @return dummy loan details
     */
    public Loan getLoan(String number) {
        if (number == null || number.isBlank()) {
            throw new IllegalArgumentException("Loan number is required");
        }

        return new Loan(number, "Car", 400000, 3258, 18);
    }
}
