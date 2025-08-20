// src/com/cashflow/service/Bank.java
package com.cashflow.service;

import com.cashflow.model.Account;
import java.util.HashMap;
import java.util.Map;

/**
 * Represents the central bank. It manages all accounts.
 * This acts as the single source of truth for all ATM interfaces.
 */
public class Bank {
    // A map to store accounts, with the account number as the key.
    private Map<Long, Account> accounts;

    public Bank() {
        this.accounts = new HashMap<>();
        System.out.println("Central Bank is online and operational.");
    }

    /**
     * Adds a new customer account to the bank's records.
     * @param account The account object to add.
     */
    public void addAccount(Account account) {
        accounts.put(account.getAccountNumber(), account);
    }

    /**
     * Retrieves an account from the bank's records for an ATM to use.
     * @param accountNumber The account number to look up.
     * @return The Account object, or null if not found.
     */
    public Account getAccount(long accountNumber) {
        return accounts.get(accountNumber);
    }
}