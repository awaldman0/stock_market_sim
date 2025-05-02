package service.clients;

import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import service.core.Company;
import service.core.TradeResponse;

/** Client class
 * Purpose: Abstract the details of making Http requests to an external service and encapsulate functionality into this object
 * Idea:
 * - MarketController does not need to know how to make Http requests or what endpoints to access
 * - A client object handles this responsibility and can be used by the MarketController
 */

@Service
public class CompanyClient {
    private final RestTemplate restTemplate;

    public CompanyClient(RestTemplateBuilder restTemplateBuilder) {
        this.restTemplate = restTemplateBuilder.build();
    }

    public TradeResponse sellShares(Company company, int quantity) {
        String url = "http://localhost:8084/company/sell?quantity=" + quantity;
        return restTemplate.postForObject(url, company, TradeResponse.class);
    }

    public TradeResponse reclaimShares(Company company, int quantity) {
        String url = "http://localhost:8084/company/reclaim?quantity=" + quantity;
        return restTemplate.postForObject(url, company, TradeResponse.class);
    }
}
