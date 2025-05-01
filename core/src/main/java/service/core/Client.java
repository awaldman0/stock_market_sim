package service.core;

import java.io.Serializable;
import java.util.List;

public class Client implements Serializable {
    private static int COUNTER = 0;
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

    public Client() {
        this.clientId = COUNTER++;
    }

    public int getClientId() {
        return id;
    }

    public String getClientName() {
        return name;
    }

    public BankAccount getBankAccount() {
        return bankAccount;
    }

    public List<ShareHolding> getPortfolio() {
        return portfolio;
    }

    public void setBankAccount(BankAccount bankAccount) {
        if (bankAccount != null) {
            this.bankAccount = bankAccount;
        }
    }
}
