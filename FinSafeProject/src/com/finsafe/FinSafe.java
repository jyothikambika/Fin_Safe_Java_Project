package com.finsafe;

import java.util.*;

// Custom Exception
class InSufficientFundsException extends Exception {
    public InSufficientFundsException(String msg) {
        super(msg);
    }
}

// Account Class (Encapsulation)
class Account {
    private String accountHolder;
    private double balance;
    private ArrayList<Double> transactions;

    public Account(String name, double initialBalance) {
        this.accountHolder = name;
        this.balance = initialBalance;
        this.transactions = new ArrayList<>();
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive!");
        }
        balance += amount;
        transactions.add(amount);
        System.out.println("Deposit successful!");
    }

    // REQUIRED METHOD (processTransaction)
    public void processTransaction(double amount) throws InSufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid amount!");
        }

        if (amount > balance) {
            throw new InSufficientFundsException("Insufficient balance!");
        }

        balance -= amount;
        transactions.add(-amount);
        System.out.println("Transaction successful!");
    }

    public void showBalance() {
        System.out.println("Current Balance: ₹ " + balance);
    }

    // Last 5 transactions
    public void printMiniStatement() {
        System.out.println("\n--- Mini Statement ---");

        int start = Math.max(0, transactions.size() - 5);

        for (int i = start; i < transactions.size(); i++) {
            double t = transactions.get(i);
            if (t > 0)
                System.out.println("Deposited: ₹ " + t);
            else
                System.out.println("Withdrawn: ₹ " + (-t));
        }

        if (transactions.size() == 0) {
            System.out.println("No transactions yet.");
        }
    }
}

// Main Class (ONLY ONE PUBLIC CLASS)
public class FinSafe {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Welcome to FinSafe ===");
        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        Account acc = new Account(name, 0);

        while (true) {
            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Mini Statement");
            System.out.println("5. Exit");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter amount to deposit: ");
                        double d = sc.nextDouble();
                        acc.deposit(d);
                        break;

                    case 2:
                        System.out.print("Enter amount to withdraw: ");
                        double w = sc.nextDouble();
                        acc.processTransaction(w);
                        break;

                    case 3:
                        acc.showBalance();
                        break;

                    case 4:
                        acc.printMiniStatement();
                        break;

                    case 5:
                        System.out.println("Thank you for using FinSafe!");
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }
            } 
            catch (InSufficientFundsException e) {
                System.out.println(e.getMessage());
            } 
            catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}