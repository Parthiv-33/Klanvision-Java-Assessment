package com.klanvision.bank;

import java.util.ArrayList;

public class Account {

    String accountNumber;
    String accountHolderName;
    String pin;
    double balance;

    ArrayList<String> transactions = new ArrayList<>();

    // Constructor
    Account(String accountNumber, String accountHolderName,
            String pin, double balance) {

        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.pin = pin;
        this.balance = balance;
    }

    // Deposit
    void deposit(double amount) {

        if (amount > 0) {

            balance = balance + amount;

            transactions.add("Deposited: ₹" + amount);

            System.out.println("Amount deposited: ₹" + amount);
            System.out.println("Current balance: ₹" + balance);

        } else {

            System.out.println("Invalid deposit amount ❌");
        }
    }

    // Withdraw
    void withdraw(double amount) {

        if (amount <= 0) {

            System.out.println("Invalid withdrawal amount ❌");

        } else if (amount <= balance) {

            balance = balance - amount;

            transactions.add("Withdrawn: ₹" + amount);

            System.out.println("Amount withdrawn: ₹" + amount);
            System.out.println("Current balance: ₹" + balance);

        } else {

            System.out.println("Insufficient balance ❌");
        }
    }

    // Transaction history
    void showTransactions() {

        System.out.println();
        System.out.println("====== TRANSACTION HISTORY ======");

        if (transactions.isEmpty()) {

            System.out.println("No transactions yet.");

        } else {

            for (String transaction : transactions) {
                System.out.println(transaction);
            }
        }
    }
}