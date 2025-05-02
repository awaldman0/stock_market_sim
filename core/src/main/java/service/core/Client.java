package service.core;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Client implements Serializable {
    private static int COUNTER = 0;
    private int id;
    private String name;
    private double totalAssets;
    private BankAccount bankAccount;
    private List<ShareHolding> portfolio;

    public Client(int id, String name, double totalAssets, BankAccount bankAccount, List<ShareHolding> portfolio) {
        this.id = id;
        this.name = name;
        this.totalAssets = totalAssets;
        this.bankAccount = bankAccount;
        this.portfolio = portfolio;
    }

    public Client(int id, String name, BankAccount bankAccount) {
        this.id = id;
        this.name = name;
        this.bankAccount = bankAccount;
        this.portfolio = new ArrayList<>();
        this.totalAssets = 0;
    }

    public Client() {
        this.id = COUNTER++;
        this.totalAssets = 0;
        this.bankAccount = new BankAccount();
        this.portfolio = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public BankAccount getBankAccount() {
        return bankAccount;
    }

    public void setBankAccount(BankAccount bankAccount) {
        if (bankAccount != null) {
            this.bankAccount = bankAccount;
        }
    }

    public double getBalance() {
        return bankAccount.getBalance();
    }

    public List<ShareHolding> getPortfolio() {
        return portfolio;
    }

    public void addShareHolding(ShareHolding shareHolding) {
        // Check if the player already has shares of this company
        for (ShareHolding existing : portfolio) {
            if (existing.getId() == shareHolding.getId()) {
                // Update existing holding
                existing.addQuantity(shareHolding.getQuantity());
                existing.addValue(shareHolding.getValue());
                updateTotalAssets();
                return;
            }
        }

        // If no existing holding found, add new one
        portfolio.add(shareHolding);
        updateTotalAssets();
    }

    /**
     * Remove a quantity of shares from the player's portfolio
     * @return true if successfully removed, false if insufficient shares
     */
    public boolean removeShares(int companyId, int quantity) {
        for (ShareHolding holding : portfolio) {
            if (holding.getCompanyId() == companyId) {
                if (holding.getQuantity() >= quantity) {
                    // Recalculate the value based on remaining quantity
                    double pricePerShare = holding.getQuantity() > 0 ?
                            holding.getValue() / holding.getQuantity() : 0;
                    holding.subtractQuantity(quantity);
                    holding.subtractValue(quantity * pricePerShare);

                    // Remove holding if quantity becomes zero
                    if (holding.getQuantity() <= 0) {
                        portfolio.remove(holding);
                    }

                    updateTotalAssets();
                    return true;
                } else {
                    return false; // Insufficient shares
                }
            }
        }
        return false; // Company not found in portfolio
    }

    /**
     * Get the total value of the player's portfolio
     */
    public double getPortfolioValue() {
        double total = 0;
        for (ShareHolding holding : portfolio) {
            total += holding.getValue();
        }
        return total;
    }

    /**
     * Get the total assets of the player (bank balance + portfolio value)
     */
    public double getTotalAssets() {
        return totalAssets;
    }

    /**
     * Update the total assets calculation
     */
    public void updateTotalAssets() {
        double bankBalance = bankAccount != null ? bankAccount.getBalance() : 0;
        totalAssets = bankBalance + getPortfolioValue();
    }

    /**
     * Get the number of shares the player holds for a specific company
     */
    public int getShareQuantity(int companyId) {
        for (ShareHolding holding : portfolio) {
            if (holding.getCompanyId() == companyId) {
                return holding.getQuantity();
            }
        }
        return 0;
    }
}
