package service.core;

import java.io.Serializable;

public class BankAccount implements Serializable {
    private int number;
    private String name;
    private double balance;

    public BankAccount(int number, String name, double balance) {
        this.number = number;
        this.name = name;
        this.balance = balance;
    }

    public BankAccount() {}
}
