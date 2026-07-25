package com.cognizant.account.model;

/**
 * Account Model Class.
 * Represents the account entity containing details like account number, account type, and balance.
 */
public class Account {

    private String number;
    private String type;
    private double balance;

    /**
     * Default No-Args Constructor (required for JSON serialization/deserialization).
     */
    public Account() {
    }

    /**
     * Parameterized Constructor to initialize an Account instance.
     *
     * @param number  The unique bank account number
     * @param type    The type of bank account (e.g., Savings, Current)
     * @param balance The current balance of the account
     */
    public Account(String number, String type, double balance) {
        this.number = number;
        this.type = type;
        this.balance = balance;
    }

    // Getters and Setters

    /**
     * Gets the account number.
     * @return The account number
     */
    public String getNumber() {
        return number;
    }

    /**
     * Sets the account number.
     * @param number The account number to set
     */
    public void setNumber(String number) {
        this.number = number;
    }

    /**
     * Gets the account type.
     * @return The account type
     */
    public String getType() {
        return type;
    }

    /**
     * Sets the account type.
     * @param type The account type to set
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * Gets the account balance.
     * @return The account balance
     */
    public double getBalance() {
        return balance;
    }

    /**
     * Sets the account balance.
     * @param balance The account balance to set
     */
    public void setBalance(double balance) {
        this.balance = balance;
    }
}
