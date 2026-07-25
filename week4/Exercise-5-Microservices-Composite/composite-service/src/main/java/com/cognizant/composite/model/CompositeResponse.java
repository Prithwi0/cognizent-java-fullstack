package com.cognizant.composite.model;

public class CompositeResponse {

    private Long customerId;
    private String customerName;
    private AccountDetails account;
    private LoanDetails loan;

    public CompositeResponse() {
    }

    public CompositeResponse(Long customerId, String customerName, AccountDetails account, LoanDetails loan) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.account = account;
        this.loan = loan;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public AccountDetails getAccount() {
        return account;
    }

    public void setAccount(AccountDetails account) {
        this.account = account;
    }

    public LoanDetails getLoan() {
        return loan;
    }

    public void setLoan(LoanDetails loan) {
        this.loan = loan;
    }
}
