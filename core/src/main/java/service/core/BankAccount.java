package service.core;

import java.io.Serializable;

public class BankAccount implements Serializable {
    public int number;
    public String name;
    public double balance;

    public BankAccount(int number, String name, double balance) {
        this.number = number;
        this.name = name;
        this.balance = balance;
    }

    public BankAccount() {}
}
