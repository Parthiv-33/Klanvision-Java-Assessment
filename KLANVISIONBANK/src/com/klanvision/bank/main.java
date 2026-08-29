package com.klanvision.bank;

import java.util.ArrayList;
import java.util.Scanner;

public class main {

    static int accountCounter = 1004;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Account> accounts = new ArrayList<>();

        // Existing accounts
        accounts.add(new Account(
                "KB1001",
                "Parthiv",
                "1234",
                10000
        ));

        accounts.add(new Account(
                "KB1002",
                "Rahul",
                "5678",
                15000
        ));

        accounts.add(new Account(
                "KB1003",
                "Anil",
                "9876",
                20000
        ));

        int choice;

        do {

            System.out.println();
            System.out.println("================================");
            System.out.println("      WELCOME TO KLAVINSON BANK");
            System.out.println("================================");

            System.out.println("1. Login");
            System.out.println("2. Create New Account");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    login(accounts, sc);
                    break;

                case 2:
                    createAccount(accounts, sc);
                    break;

                case 3:
                    System.out.println(
                            "Thank you for using Klavinson Bank!"
                    );
                    break;

                default:
                    System.out.println(
                            "Invalid choice! Please try again."
                    );
            }

        } while (choice != 3);

        sc.close();
    }

    // Login
    static void login(ArrayList<Account> accounts, Scanner sc) {

        System.out.println();
        System.out.println("========== LOGIN ==========");

        int maxAttempts = 3;

        for (int attempt = 1; attempt <= maxAttempts; attempt++) {

            System.out.print("Enter Account Number: ");
            String accountNumber = sc.nextLine();

            System.out.print("Enter PIN: ");
            String pin = sc.nextLine();

            Account loggedInAccount = null;

            for (Account account : accounts) {

                if (account.accountNumber.equals(accountNumber)
                        && account.pin.equals(pin)) {

                    loggedInAccount = account;
                    break;
                }
            }

            if (loggedInAccount != null) {

                System.out.println();
                System.out.println("Login Successful! ✅");
                System.out.println(
                        "Welcome, " + loggedInAccount.accountHolderName
                );

                accountMenu(loggedInAccount, accounts, sc);

                return;

            } else {

                int remainingAttempts = maxAttempts - attempt;

                System.out.println();
                System.out.println(
                        "Invalid Account Number or PIN ❌"
                );

                if (remainingAttempts > 0) {

                    System.out.println(
                            "Attempts remaining: "
                                    + remainingAttempts
                    );

                } else {

                    System.out.println(
                            "Account temporarily locked! 🔒"
                    );
                }
            }
        }
    }

    // Create new account
    static void createAccount(
            ArrayList<Account> accounts,
            Scanner sc) {

        System.out.println();
        System.out.println("====== CREATE NEW ACCOUNT ======");

        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        // PIN validation
        String pin;

        while (true) {

            System.out.print("Create 4-digit PIN: ");
            pin = sc.nextLine();

            if (pin.matches("\\d{4}")) {

                System.out.println("PIN accepted ✅");
                break;

            } else {

                System.out.println(
                        "Invalid PIN! Please enter exactly 4 digits."
                );
            }
        }

        // Initial deposit
        double balance;

        while (true) {

            System.out.print("Enter Initial Deposit: ₹");
            balance = sc.nextDouble();
            sc.nextLine();

            if (balance >= 0) {
                break;
            }

            System.out.println(
                    "Initial deposit cannot be negative ❌"
            );
        }

        String accountNumber = "KB" + accountCounter;
        accountCounter++;

        Account newAccount = new Account(
                accountNumber,
                name,
                pin,
                balance
        );

        accounts.add(newAccount);

        System.out.println();
        System.out.println(
                "Account Created Successfully! ✅"
        );
        System.out.println(
                "Your Account Number: " + accountNumber
        );
        System.out.println(
                "Account Holder: " + name
        );
        System.out.println(
                "Balance: ₹" + balance
        );
    }

    // Account menu
    static void accountMenu(
            Account account,
            ArrayList<Account> accounts,
            Scanner sc) {

        int choice;

        do {

            System.out.println();
            System.out.println("========== ACCOUNT MENU ==========");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transaction History");
            System.out.println("5. Transfer Money");
            System.out.println("6. Account Details");
            System.out.println("7. Logout");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println();
                    System.out.println(
                            "Current Balance: ₹" + account.balance
                    );

                    break;

                case 2:

                    System.out.print(
                            "Enter deposit amount: ₹"
                    );

                    double depositAmount = sc.nextDouble();

                    account.deposit(depositAmount);

                    break;

                case 3:

                    System.out.print(
                            "Enter withdrawal amount: ₹"
                    );

                    double withdrawAmount = sc.nextDouble();

                    account.withdraw(withdrawAmount);

                    break;

                case 4:

                    account.showTransactions();

                    break;

                case 5:

                    transferMoney(account, accounts, sc);

                    break;

                case 6:

                    showAccountDetails(account);

                    break;

                case 7:

                    System.out.println(
                            "Logged out successfully. 👋"
                    );

                    break;

                default:

                    System.out.println(
                            "Invalid choice! Please try again."
                    );
            }

        } while (choice != 7);
    }

    // Transfer money
    static void transferMoney(
            Account sender,
            ArrayList<Account> accounts,
            Scanner sc) {

        System.out.println();
        System.out.println("========== TRANSFER MONEY ==========");

        System.out.print("Enter receiver account number: ");
        String receiverNumber = sc.next();

        Account receiver = null;

        for (Account account : accounts) {

            if (account.accountNumber.equals(receiverNumber)) {

                receiver = account;
                break;
            }
        }

        if (receiver == null) {

            System.out.println(
                    "Receiver account not found ❌"
            );

            return;
        }

        if (receiver == sender) {

            System.out.println(
                    "You cannot transfer money to your own account ❌"
            );

            return;
        }

        System.out.print("Enter transfer amount: ₹");
        double amount = sc.nextDouble();

        if (amount <= 0) {

            System.out.println(
                    "Invalid transfer amount ❌"
            );

        } else if (amount > sender.balance) {

            System.out.println(
                    "Insufficient balance ❌"
            );

        } else {

            sender.balance = sender.balance - amount;
            receiver.balance = receiver.balance + amount;

            sender.transactions.add(
                    "Transferred ₹" + amount
                            + " to " + receiver.accountNumber
            );

            receiver.transactions.add(
                    "Received ₹" + amount
                            + " from " + sender.accountNumber
            );

            System.out.println();
            System.out.println(
                    "Transfer Successful! ✅"
            );

            System.out.println(
                    "Amount transferred: ₹" + amount
            );

            System.out.println(
                    "Receiver: " + receiver.accountHolderName
            );

            System.out.println(
                    "Remaining Balance: ₹" + sender.balance
            );
        }
    }

    // Account details
    static void showAccountDetails(Account account) {

        System.out.println();
        System.out.println("========== ACCOUNT DETAILS ==========");

        System.out.println(
                "Account Number : " + account.accountNumber
        );

        System.out.println(
                "Account Holder : " + account.accountHolderName
        );

        System.out.println(
                "Balance        : ₹" + account.balance
        );
    }
}