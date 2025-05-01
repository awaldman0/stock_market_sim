package service.core;

import java.io.Serializable;

public class BankAccount implements Serializable {
    private static int COUNTER = 1000;
    private int accountNumber;
    private String accountName;
    private double balance;

    public BankAccount(int accountNumber, String accountName, double balance) {
        this.accountNumber = accountNumber;
        this.accountName = accountName;
        this.balance = balance;
    }

    public BankAccount() {
        this.accountNumber = COUNTER++;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountName() {
        return accountName;
    }

    public double getBalance() {
        return balance;
    }

    public void increaseBalance(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0");
        }
        this.balance += amount;
    }

    public void decreaseBalance(double amount) {
        if (amount <= 0 || amount > this.balance) {
            throw new IllegalArgumentException("Amount must be greater than 0 and less than current balance");
        }
        this.balance -= amount;
    }

    // if exceptions seem problematic maybe change to something like
    /*
    public void decreaseBalance(double amount) {
        if (amount > 0 && amount <= this.balance) { this.balance -= amount; }
     */
}
