package service.core;

import java.io.Serializable;
import java.util.List;

public class Client implements Serializable {
    private static int COUNTER = 1000;
    private int id;
    private String name;
    private BankAccount bankAccount;
    private List<ShareHolding> portfolio;

    public Client(String name, BankAccount bankAccount, List<ShareHolding> portfolio) {
        this.id = COUNTER++;
        this.name = name;
        this.bankAccount = bankAccount;
        this.portfolio = portfolio;
    }

    public Client() {
        this.id = COUNTER++;
    }
    // BankAccount
    // accountId
    // double balance
    // Portfolio
    // List<Share> shareHoldings
}
