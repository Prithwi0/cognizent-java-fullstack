package com.cognizant.loan.controller;

import com.cognizant.loan.model.Loan;
import com.cognizant.loan.service.LoanService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller exposing the loan endpoint.
 */
@RestController
@RequestMapping("/loans")
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    /**
     * Returns dummy loan information for the supplied loan number.
     *
     * @param number loan identifier from the URL path
     * @return HTTP 200 with the loan payload
     */
    @GetMapping("/{number}")
    public ResponseEntity<Loan> getLoan(@PathVariable("number") String number) {
        Loan loan = loanService.getLoan(number);
        return ResponseEntity.ok(loan);
    }
}
