// src/com/cashflow/model/CurrentAccount.java
package com.cashflow.model;

/**
 * A Current Account is a specific type of Account.
 * It allows the balance to go negative up to a defined overdraft limit.
 */
public class CurrentAccount extends Account {
    private double overdraftLimit;

    public CurrentAccount(long accountNumber, String accountHolderName, double initialBalance, double overdraftLimit) {
        // Calls the constructor of the parent class (Account)
        super(accountNumber, accountHolderName, initialBalance);
        this.overdraftLimit = overdraftLimit;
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
        // Specific business rule for CurrentAccount
        if ((this.balance - amount) < -this.overdraftLimit) {
            System.out.printf("Error: Withdrawal failed. Exceeds overdraft limit of $%.2f\n", this.overdraftLimit);
            return false;
        }
        this.balance -= amount;
        return true;
    }
}