package service.core;

import java.io.Serializable;
import java.util.List;

public class Client implements Serializable {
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

    public Client() {}
    // BankAccount
        // accountId
        // double balance
    // Portfolio
        // List<Share> shareHoldings
}
