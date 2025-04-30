package service.model;

import java.io.Serializable;
import service.core.Client;
import service.core.BankAccount;
import service.core.ShareHolding;

/**
 * Player class that extends the core Client class with player-specific functionality
 */
public class Player extends Client implements Serializable {
    private double totalAssets; // combined value of bank balance and share holdings

    /**
     * Constructor that leverages the Client constructor
     */
    public Player(int id, String name, BankAccount bankAccount) {
        super(id, name, bankAccount, new java.util.ArrayList<>());
        this.totalAssets = bankAccount != null ? bankAccount.getBalance() : 0;
    }
    
    /**
     * Default constructor for serialization
     */
    public Player() {
        super();
    }
    
    /**
     * Add a share holding to the player's portfolio
     */
    public void addShareHolding(ShareHolding shareHolding) {
        // Check if the player already has shares of this company
        for (ShareHolding existing : getPortfolio()) {
            if (existing.getCompanyId() == shareHolding.getCompanyId()) {
                // Update existing holding
                existing.setQuantity(existing.getQuantity() + shareHolding.getQuantity());
                existing.setValue(existing.getValue() + shareHolding.getValue());
                updateTotalAssets();
                return;
            }
        }
        
        // If no existing holding found, add new one
        getPortfolio().add(shareHolding);
        updateTotalAssets();
    }
    
    /**
     * Remove a quantity of shares from the player's portfolio
     * @return true if successfully removed, false if insufficient shares
     */
    public boolean removeShares(int companyId, int quantity) {
        for (ShareHolding holding : getPortfolio()) {
            if (holding.getCompanyId() == companyId) {
                if (holding.getQuantity() >= quantity) {
                    holding.setQuantity(holding.getQuantity() - quantity);
                    // Recalculate the value based on remaining quantity
                    double pricePerShare = holding.getQuantity() > 0 ? 
                        holding.getValue() / holding.getQuantity() : 0;
                    holding.setValue(holding.getQuantity() * pricePerShare);
                    
                    // Remove holding if quantity becomes zero
                    if (holding.getQuantity() <= 0) {
                        getPortfolio().remove(holding);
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
        for (ShareHolding holding : getPortfolio()) {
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
        double bankBalance = getBankAccount() != null ? getBankAccount().getBalance() : 0;
        totalAssets = bankBalance + getPortfolioValue();
    }
    
    /**
     * Get the number of shares the player holds for a specific company
     */
    public int getShareQuantity(int companyId) {
        for (ShareHolding holding : getPortfolio()) {
            if (holding.getCompanyId() == companyId) {
                return holding.getQuantity();
            }
        }
        return 0;
    }
}