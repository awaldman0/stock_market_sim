package service.clients;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import service.core.BankAccount;

/**
 * Client for interacting with the Banking Service
 */
@Service
public class BankServiceClient {
    private final RestTemplate restTemplate;
    
    @Value("${services.bank.url:http://localhost:8081}")
    private String bankServiceUrl;
    
    /**
     * Constructor with dependency injection
     */
    public BankServiceClient(RestTemplateBuilder restTemplateBuilder) {
        this.restTemplate = restTemplateBuilder.build();
    }
    
    /**
     * Create a new bank account for a player
     */
    public BankAccount createAccount(int clientId, String accountName, double initialFunds) {
        String url = bankServiceUrl + "/accounts";

        MultiValueMap<Object, Object> requestBody = new LinkedMultiValueMap<Object, Object>();
        requestBody.add("clientId", clientId);
        requestBody.add("accountName", accountName);
        requestBody.add("initialFunds", initialFunds);

        ResponseEntity<BankAccount> response = restTemplate.postForEntity(
            url, requestBody, BankAccount.class);
        
        if (response.getStatusCode() == HttpStatus.CREATED || 
            response.getStatusCode() == HttpStatus.OK) {
            return response.getBody();
        }
        
        throw new RuntimeException("Failed to create bank account: " + response.getStatusCode());
    }
    
    /**
     * Get account information
     */
    public BankAccount getAccount(int clientId) {
        String url = bankServiceUrl + "/accounts/" + clientId;
        ResponseEntity<BankAccount> response = restTemplate.getForEntity(url, BankAccount.class);
        
        if (response.getStatusCode() == HttpStatus.OK) {
            return response.getBody();
        }
        
        throw new RuntimeException("Failed to get bank account: " + response.getStatusCode());
    }
    
    /**
     * Deposit funds into an account
     */
    public BankAccount depositFunds(int clientId, double amount) {
        String url = bankServiceUrl + "/accounts/" + clientId + "/deposit";
        ResponseEntity<BankAccount> response = restTemplate.postForEntity(
            url, amount, BankAccount.class);
        
        if (response.getStatusCode() == HttpStatus.OK) {
            return response.getBody();
        }
        
        throw new RuntimeException("Failed to deposit funds: " + response.getStatusCode());
    }
    
    /**
     * Withdraw funds from an account
     */
    public BankAccount withdrawFunds(int clientId, double amount) {
        String url = bankServiceUrl + "/accounts/" + clientId + "/withdraw";
        ResponseEntity<BankAccount> response = restTemplate.postForEntity(
            url, amount, BankAccount.class);
        
        if (response.getStatusCode() == HttpStatus.OK) {
            return response.getBody();
        }
        
        throw new RuntimeException("Failed to withdraw funds: " + response.getStatusCode());
    }
    
    /**
     * Get the current balance of an account
     */
    public double getAccountBalance(int clientId) {
        BankAccount account = getAccount(clientId);
        return account.getBalance();
    }
}