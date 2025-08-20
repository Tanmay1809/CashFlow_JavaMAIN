// src/com/cashflow/Main.java
package com.cashflow;

import com.cashflow.model.Account;
import com.cashflow.model.SavingsAccount;
import com.cashflow.service.ATM;
import com.cashflow.service.Bank;

public class Main {
    public static void main(String[] args) {
        // 1. Create ONE central bank instance.
        Bank centralBank = new Bank();

        // 2. Create customer accounts and register them with the bank.
        centralBank.addAccount(new SavingsAccount(112233L, "Alice Smith", 5000.00));
        centralBank.addAccount(new SavingsAccount(445566L, "Bob Johnson", 1500.00));
        System.out.println("Customer accounts created and registered with the bank.");

        // 3. Create MULTIPLE ATM instances.
        //    Pass the SAME centralBank object to each one.
        ATM atmDowntown = new ATM(centralBank, "Downtown Branch");
        ATM atmAirport = new ATM(centralBank, "Airport Kiosk");

        // 4. Start one of the ATMs to run the simulation.
        //    (In a real application, these would run on separate threads).
        //    You can comment out one line and run the other to simulate using a different ATM.
        System.out.println("\n--- Starting Downtown ATM Simulation ---");
        atmDowntown.start();
        
        // System.out.println("\n--- Starting Airport ATM Simulation ---");
        // atmAirport.start();
    }
}