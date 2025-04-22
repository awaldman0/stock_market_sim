package service.core;

import java.io.Serializable;
import java.util.List;

public class Client implements Serializable {
    private int id;
    private String name;
    private BankAccount bankAccount;
    private List<ShareHolding> portfolio;

    public Client(int id, String name, BankAccount bankAccount, List<ShareHolding> portfolio) {
        this.id = id;
        this.name = name;
        this.bankAccount = bankAccount;
        this.portfolio = portfolio;
    }

    public Client() {}
    // BankAccount
        // accountId
        // double balance
    // Portfolio
        // List<Share> shareHoldings
}
