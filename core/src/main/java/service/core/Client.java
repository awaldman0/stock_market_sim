package service.core;

import java.io.Serializable;
import java.util.List;

public class Client implements Serializable {
    private static int COUNTER = 0;
    private int clientId;
    private String clientName;
    private BankAccount bankAccount;
    private List<ShareHolding> portfolio;

    public Client(int clientId, String clientName, BankAccount bankAccount, List<ShareHolding> portfolio) {
        this.clientId = clientId;
        this.clientName = clientName;
        this.bankAccount = bankAccount;
        this.portfolio = portfolio;
    }

    public Client() {
        this.clientId = COUNTER++;
    }

    public int getClientId() {
        return clientId;
    }

    public String getClientName() {
        return clientName;
    }

    public BankAccount getBankAccount() {
        return bankAccount;
    }

    public List<ShareHolding> getPortfolio() {
        return portfolio;
    }

    public void setBankAccount(BankAccount bankAccount) {
        this.bankAccount = bankAccount;
    }
}
