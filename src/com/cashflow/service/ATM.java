// src/com/cashflow/service/ATM.java
package com.cashflow.service;

import com.cashflow.model.Account;
import java.util.Scanner;

/**
 * Represents an ATM interface. It connects to a Bank to process requests.
 * Multiple instances of this class can be created.
 */
public class ATM {
    private Bank bank; // Holds a reference to the central bank
    private Account currentAccount;
    private Scanner scanner;
    private String atmLocation;

    // The constructor requires a Bank object to connect to.
    public ATM(Bank bank, String location) {
        this.bank = bank; // Connect this ATM to the central bank
        this.scanner = new Scanner(System.in);
        this.atmLocation = location;
    }

    public void start() {
        System.out.println("\n🏧 Welcome to the CashFlow ATM at " + atmLocation + "!");
        // The main loop for the ATM session
        while (true) {
            if (currentAccount == null) {
                authenticateUser();
            } else {
                showMenuAndProcessChoice();
            }
        }
    }

    private void authenticateUser() {
        System.out.print("Please enter your account number (or 0 to shutdown ATM): ");
        long accNumber = scanner.nextLong();
        if (accNumber == 0) {
            System.out.println("Shutting down ATM at " + atmLocation + ".");
            System.exit(0);
        }
        
        // The ATM asks the BANK for the account. It doesn't own the account.
        this.currentAccount = bank.getAccount(accNumber);

        if (this.currentAccount != null) {
            System.out.println("\nHello, " + currentAccount.getAccountHolderName() + "!");
        } else {
            System.out.println("Authentication failed. Account not found.");
        }
    }
    
    // ... other methods like showMenuAndProcessChoice(), deposit(), withdraw(), logout() ...
    // These methods would call currentAccount.deposit() or currentAccount.withdraw()
    // as shown in the previous complete example.
    private void showMenuAndProcessChoice() {
        System.out.println("\nSelect an option:");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Logout");
        System.out.print("Choice: ");

        int choice = scanner.nextInt();
        switch (choice) {
            case 1:
                currentAccount.displayBalance();
                break;
            case 2:
                System.out.print("Enter amount to deposit: ");
                double depositAmount = scanner.nextDouble();
                if (currentAccount.deposit(depositAmount)) {
                    System.out.println("Deposit successful.");
                }
                break;
            case 3:
                System.out.print("Enter amount to withdraw: ");
                double withdrawAmount = scanner.nextDouble();
                if (currentAccount.withdraw(withdrawAmount)) {
                    System.out.println("Withdrawal successful.");
                }
                break;
            case 4:
                System.out.println("Logging out...");
                currentAccount = null;
                return; // Return to the authentication screen
            default:
                System.out.println("Invalid option.");
        }
        if (currentAccount != null) {
           currentAccount.displayBalance();
        }
    }
}