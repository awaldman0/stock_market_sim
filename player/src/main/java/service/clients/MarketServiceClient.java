package service.clients;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import service.core.Company;
import service.core.ShareHolding;
import service.core.Trade;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

/**
 * Client for interacting with the Market Service
 */
@Service
public class MarketServiceClient {
    private final RestTemplate restTemplate;
    
    @Value("${services.market.url:http://localhost:8082}")
    private String marketServiceUrl;
    
    /**
     * Constructor with dependency injection
     */
    public MarketServiceClient(RestTemplateBuilder restTemplateBuilder) {
        this.restTemplate = restTemplateBuilder.build();
    }
    
    /**
     * Get all companies in the market
     */
    public List<Company> getAllCompanies() {
        String url = marketServiceUrl + "/companies";
        ResponseEntity<List<Company>> response = restTemplate.exchange(
            url,
            HttpMethod.GET,
            null,
            new ParameterizedTypeReference<List<Company>>() {}
        );
        
        if (response.getStatusCode() == HttpStatus.OK) {
            return response.getBody();
        }
        
        throw new RuntimeException("Failed to get companies: " + response.getStatusCode());
    }
    
    /**
     * Get a specific company by ID
     */
    public Company getCompany(int companyId) {
        String url = marketServiceUrl + "/companies/" + companyId;
        ResponseEntity<Company> response = restTemplate.getForEntity(url, Company.class);
        
        if (response.getStatusCode() == HttpStatus.OK) {
            return response.getBody();
        }
        
        throw new RuntimeException("Failed to get company: " + response.getStatusCode());
    }
    
    /**
     * Buy shares of a company
     */
    public Trade buyShares(int clientId, int companyId, int quantity) {
        String url = marketServiceUrl + "/companies/" + companyId + "/buy";
        
        // Create request payload
        Map<String, Object> requestPayload = new HashMap<>();
        requestPayload.put("clientId", clientId);
        requestPayload.put("quantity", quantity);
        
        ResponseEntity<Trade> response = restTemplate.postForEntity(
            url, requestPayload, Trade.class);
        
        if (response.getStatusCode() == HttpStatus.OK) {
            return response.getBody();
        }
        
        throw new RuntimeException("Failed to buy shares: " + response.getStatusCode());
    }
    
    /**
     * Sell shares of a company
     */
    public Trade sellShares(int clientId, int companyId, int quantity) {
        String url = marketServiceUrl + "/companies/" + companyId + "/sell";
        
        // Create request payload
        Map<String, Object> requestPayload = new HashMap<>();
        requestPayload.put("clientId", clientId);
        requestPayload.put("quantity", quantity);
        
        ResponseEntity<Trade> response = restTemplate.postForEntity(
            url, requestPayload, Trade.class);
        
        if (response.getStatusCode() == HttpStatus.OK) {
            return response.getBody();
        }
        
        throw new RuntimeException("Failed to sell shares: " + response.getStatusCode());
    }
    
    /**
     * Get trade history for a specific company
     */
    public List<Trade> getCompanyTradeHistory(int companyId) {
        String url = marketServiceUrl + "/trades?companyId=" + companyId;
        ResponseEntity<List<Trade>> response = restTemplate.exchange(
            url,
            HttpMethod.GET,
            null,
            new ParameterizedTypeReference<List<Trade>>() {}
        );
        
        if (response.getStatusCode() == HttpStatus.OK) {
            return response.getBody();
        }
        
        throw new RuntimeException("Failed to get trade history: " + response.getStatusCode());
    }
    
    /**
     * Get all trade history
     */
    public List<Trade> getAllTradeHistory() {
        String url = marketServiceUrl + "/trades";
        ResponseEntity<List<Trade>> response = restTemplate.exchange(
            url,
            HttpMethod.GET,
            null,
            new ParameterizedTypeReference<List<Trade>>() {}
        );
        
        if (response.getStatusCode() == HttpStatus.OK) {
            return response.getBody();
        }
        
        throw new RuntimeException("Failed to get all trade history: " + response.getStatusCode());
    }
    
    /**
     * Get the current share price for a company
     */
    public double getCompanySharePrice(int companyId) {
        Company company = getCompany(companyId);
        return company.getSharePrice();
    }
}