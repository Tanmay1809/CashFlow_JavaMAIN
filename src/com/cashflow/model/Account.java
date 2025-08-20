// src/com/cashflow/model/Account.java
package com.cashflow.model;

/**
 * Abstract base class for a generic bank account.
 * All other account types will inherit from this class.
 */
public abstract class Account {
    // --- Encapsulated Fields ---
    private long accountNumber;
    private String accountHolderName;
    protected double balance; // protected so subclasses can access it directly

    public Account(long accountNumber, String accountHolderName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance;
    }

    // --- Public Getters ---
    public long getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    // --- Abstract Methods (to be implemented by subclasses) ---
    // They now return a boolean to indicate success or failure.
    public abstract boolean deposit(double amount);
    public abstract boolean withdraw(double amount);

    /**
     * Prints the current account balance to the console.
     */
    public void displayBalance() {
        // %.2f formats the double to two decimal places
        System.out.printf("Current Balance: $%.2f\n", this.balance);
    }
}