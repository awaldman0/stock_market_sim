package service.controllers;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import service.clients.BankServiceClient;
import service.clients.MarketServiceClient;
import service.core.BankAccount;
import service.core.Company;
import service.model.Player;
import service.services.PlayerService;
import service.core.ShareHolding;
import service.core.Trade;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;

/**
 * REST Controller for Player Service
 * 
 * Endpoints:
 * - GET /players - Get all players
 * - GET /players/{playerId} - Get a specific player
 * - POST /players - Register a new player
 * - PUT /players/{playerId} - Update a player
 * - DELETE /players/{playerId} - Remove a player
 * - GET /players/{playerId}/portfolio - Get player's portfolio
 * - GET /players/{playerId}/portfolio/value - Get total value of player's portfolio
 * - GET /players/{playerId}/assets - Get total assets (bank balance + portfolio value)
 * - POST /players/{playerId}/buy - Buy shares for a player
 * - POST /players/{playerId}/sell - Sell shares for a player
 */
@RestController
public class PlayerController {
    private final PlayerService playerService;
    private final BankServiceClient bankClient;
    private final MarketServiceClient marketClient;
    
    @Autowired
    public PlayerController(PlayerService playerService, 
                           BankServiceClient bankClient, 
                           MarketServiceClient marketClient) {
        this.playerService = playerService;
        this.bankClient = bankClient;
        this.marketClient = marketClient;
    }
    
    @GetMapping(path="/", produces="application/json")
    public ResponseEntity<String> testEndpoint() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body("Player Service is running");
    }
    
    /**
     * Get all players
     */
    @GetMapping(path="/players", produces="application/json")
    public ResponseEntity<List<Player>> getAllPlayers() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(playerService.getAllPlayers());
    }
    
    /**
     * Get a specific player by ID
     */
    @GetMapping(path="/players/{playerId}", produces="application/json")
    public ResponseEntity<Player> getPlayer(@PathVariable Integer playerId) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(playerService.getPlayer(playerId));
    }
    
    /**
     * Register a new player
     */
    @PostMapping(path="/players", consumes="application/json", produces="application/json")
    public ResponseEntity<Player> registerPlayer(HttpServletRequest request, 
                                                @RequestBody Map<String, Object> registrationData) {
        String name = (String) registrationData.get("name");
        double initialFunds = registrationData.containsKey("initialFunds") ? 
                             ((Number) registrationData.get("initialFunds")).doubleValue() : 0.0;
        
        // Create a bank account for the player
        BankAccount account = bankClient.createAccount(0, name + "'s Account", initialFunds);
        
        // Generate a unique player ID
        int playerId = (int) (System.currentTimeMillis() % 100000);
        
        // Create and register the player
        Player player = new Player(playerId, name, account);
        playerService.registerPlayer(player);
        
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header("Content-Location", request.getRequestURI() + "/" + playerId)
                .body(player);
    }
    
    /**
     * Update player information
     */
    @PutMapping(path="/players/{playerId}", consumes="application/json", produces="application/json")
    public ResponseEntity<Player> updatePlayer(@PathVariable Integer playerId, 
                                              @RequestBody Player updatedPlayer) {
        // Ensure the path parameter matches the player ID in the request body
        updatedPlayer.setId(playerId);
        
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(playerService.updatePlayer(playerId, updatedPlayer));
    }
    
    /**
     * Remove a player from the system
     */
    @DeleteMapping(path="/players/{playerId}")
    public ResponseEntity<Void> removePlayer(@PathVariable Integer playerId) {
        playerService.removePlayer(playerId);
        
        return ResponseEntity
                .noContent()
                .build();
    }
    
    /**
     * Get a player's portfolio
     */
    @GetMapping(path="/players/{playerId}/portfolio", produces="application/json")
    public ResponseEntity<List<ShareHolding>> getPlayerPortfolio(@PathVariable Integer playerId) {
        Player player = playerService.getPlayer(playerId);
        
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(player.getPortfolio());
    }
    
    /**
     * Get the total value of a player's portfolio
     */
    @GetMapping(path="/players/{playerId}/portfolio/value", produces="application/json")
    public ResponseEntity<Map<String, Double>> getPortfolioValue(@PathVariable Integer playerId) {
        double portfolioValue = playerService.getPlayerPortfolioValue(playerId);
        
        Map<String, Double> response = new HashMap<>();
        response.put("portfolioValue", portfolioValue);
        
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }
    
    /**
     * Get a player's total assets (bank balance + portfolio value)
     */
    @GetMapping(path="/players/{playerId}/assets", produces="application/json")
    public ResponseEntity<Map<String, Object>> getPlayerAssets(@PathVariable Integer playerId) {
        Player player = playerService.getPlayer(playerId);
        double bankBalance = player.getBankAccount().getBalance();
        double portfolioValue = playerService.getPlayerPortfolioValue(playerId);
        double totalAssets = playerService.getPlayerTotalAssets(playerId);
        
        Map<String, Object> response = new HashMap<>();
        response.put("bankBalance", bankBalance);
        response.put("portfolioValue", portfolioValue);
        response.put("totalAssets", totalAssets);
        
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }
    
    /**
     * Buy shares for a player
     */
    @PostMapping(path="/players/{playerId}/buy", consumes="application/json", produces="application/json")
    public ResponseEntity<Map<String, Object>> buyShares(@PathVariable Integer playerId,
                                                      @RequestBody Map<String, Object> purchaseData) {
        int companyId = ((Number) purchaseData.get("companyId")).intValue();
        int quantity = ((Number) purchaseData.get("quantity")).intValue();
        
        // Get current share price
        Company company = marketClient.getCompany(companyId);
        double sharePrice = company.getSharePrice();
        double totalCost = sharePrice * quantity;
        
        // Get player and check bank balance
        Player player = playerService.getPlayer(playerId);
        double bankBalance = player.getBankAccount().getBalance();
        
        if (bankBalance < totalCost) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", "Insufficient funds");
            errorResponse.put("available", bankBalance);
            errorResponse.put("required", totalCost);
            
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(errorResponse);
        }
        
        // Execute trade
        Trade trade = marketClient.buyShares(playerId, companyId, quantity);
        
        // Withdraw funds from bank account
        bankClient.withdrawFunds(playerId, totalCost);
        
        // Update player's portfolio
        ShareHolding newHolding = new ShareHolding(
            company.getId(),
            company.getName(),
            totalCost,
            quantity
        );
        player.addShareHolding(newHolding);
        playerService.updatePlayer(playerId, player);
        
        // Create response
        Map<String, Object> response = new HashMap<>();
        response.put("trade", trade);
        response.put("newBalance", player.getBankAccount().getBalance() - totalCost);
        response.put("portfolioValue", player.getPortfolioValue());
        
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }
    
    /**
     * Sell shares for a player
     */
    @PostMapping(path="/players/{playerId}/sell", consumes="application/json", produces="application/json")
    public ResponseEntity<Map<String, Object>> sellShares(@PathVariable Integer playerId,
                                                      @RequestBody Map<String, Object> saleData) {
        int companyId = ((Number) saleData.get("companyId")).intValue();
        int quantity = ((Number) saleData.get("quantity")).intValue();
        
        // Get current share price
        Company company = marketClient.getCompany(companyId);
        double sharePrice = company.getSharePrice();
        double totalValue = sharePrice * quantity;
        
        // Get player and check share holdings
        Player player = playerService.getPlayer(playerId);
        int availableShares = player.getShareQuantity(companyId);
        
        if (availableShares < quantity) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", "Insufficient shares");
            errorResponse.put("available", availableShares);
            errorResponse.put("requested", quantity);
            
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(errorResponse);
        }
        
        // Execute trade
        Trade trade = marketClient.sellShares(playerId, companyId, quantity);
        
        // Deposit funds into bank account
        bankClient.depositFunds(playerId, totalValue);
        
        // Update player's portfolio
        player.removeShares(companyId, quantity);
        playerService.updatePlayer(playerId, player);
        
        // Create response
        Map<String, Object> response = new HashMap<>();
        response.put("trade", trade);
        response.put("newBalance", player.getBankAccount().getBalance() + totalValue);
        response.put("portfolioValue", player.getPortfolioValue());
        
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }
    
    /**
     * Get market information (all companies)
     */
    @GetMapping(path="/market/companies", produces="application/json")
    public ResponseEntity<List<Company>> getMarketCompanies() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(marketClient.getAllCompanies());
    }
    
    /**
     * Get information about a specific company
     */
    @GetMapping(path="/market/companies/{companyId}", produces="application/json")
    public ResponseEntity<Company> getCompanyInfo(@PathVariable Integer companyId) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(marketClient.getCompany(companyId));
    }
}