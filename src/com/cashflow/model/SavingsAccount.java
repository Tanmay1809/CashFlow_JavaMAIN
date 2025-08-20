// src/com/cashflow/model/SavingsAccount.java
package com.cashflow.model;

/**
 * A Savings Account is a specific type of Account.
 * It enforces a minimum balance rule on withdrawals.
 */
public class SavingsAccount extends Account {
    // A constant specific to SavingsAccount
    private static final double MINIMUM_BALANCE = 500.0;

    public SavingsAccount(long accountNumber, String accountHolderName, double initialBalance) {
        // Calls the constructor of the parent class (Account)
        super(accountNumber, accountHolderName, initialBalance);
    }

    @Override
    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Error: Deposit amount must be positive.");
            return false;
        }
        this.balance += amount;
        return true;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Error: Withdrawal amount must be positive.");
            return false;
        }
        // Specific business rule for SavingsAccount
        if ((this.balance - amount) < MINIMUM_BALANCE) {
            System.out.printf("Error: Withdrawal failed. A minimum balance of $%.2f must be maintained.\n", MINIMUM_BALANCE);
            return false;
        }
        this.balance -= amount;
        return true;
    }
}