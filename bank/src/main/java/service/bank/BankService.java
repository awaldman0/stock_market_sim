package service.bank;
import service.core.*;
import java.util.HashMap;

public class BankService {
    private float interestRate = 0.05f; // 5% interest rate
    private HashMap<Integer, BankAccount> clientIdToAccounts = new HashMap<Integer, BankAccount>(); // map of clientId to BankAccount	

	// this would call the BankAccount constructor
	// parameters not finalized just thinking about some things to include
	public BankAccount createAccount(int clientId, int accountId, String accountName, double funds) {
        // create a new account and add it to the map
        BankAccount account = new BankAccount(accountId, accountName, funds);
        clientIdToAccounts.put(clientId, account);
        return account;
    }

	public void removeAccount(int clientId) {
        // remove the account from the map
        clientIdToAccounts.remove(clientId);
    }

    public void depositFunds(int clientId, double amount) {
        // find the account and deposit the funds
        BankAccount account = clientIdToAccounts.get(clientId);
        if (account != null) {
            account.balance += amount;
        } else {
            throw new IllegalArgumentException("Account not found");
        }
    }
    public void withdrawFunds(int clientId, double amount) {
        BankAccount account = clientIdToAccounts.get(clientId);
        if (account != null && account.balance >= amount) {
            account.balance -= amount;
        } else if (account != null && account.balance < amount){
            throw new IllegalArgumentException("Request denied due to insufficient funds");
        } else {
            throw new IllegalArgumentException("Account not found");
        }
    }
    public void updateInterest() {
        // update the interest on all accounts
        for (BankAccount account : clientIdToAccounts.values()) {
            account.balance += account.balance * interestRate;
        }
    }

}
