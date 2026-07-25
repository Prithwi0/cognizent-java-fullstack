package com.cognizant.account.controller;

import com.cognizant.account.model.Account;
import com.cognizant.account.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Account Controller Class.
 * Exposes REST API endpoints for Account resource.
 * Directly communicates only with the service layer.
 */
@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService accountService;

    /**
     * Constructor injection for the AccountService.
     *
     * @param accountService The injected AccountService instance
     */
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    /**
     * GET /accounts/{number}
     * Retrieves account information for a specific account number.
     *
     * @param number The account number passed in the URL path
     * @return ResponseEntity containing the Account object with HTTP 200 OK status
     */
    @GetMapping("/{number}")
    public ResponseEntity<Account> getAccount(@PathVariable("number") String number) {
        Account account = accountService.getAccount(number);
        return ResponseEntity.ok(account);
    }
}
