package service.clients;

import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

/** Client class
 * Purpose: Abstract the details of making Http requests to an external service and encapsulate functionality into this object
 * Idea:
 * - MarketController does not need to know how to make Http requests or what endpoints to access
 * - A client object handles this responsibility and can be used by the MarketController
 */

@Service
public class BankClient {
    private final RestTemplate restTemplate;

    // pass builder so that we can configure the rest template as necessary
    public BankClient(RestTemplateBuilder restTemplateBuilder) {
        this.restTemplate = restTemplateBuilder.build();
    }

    // methods should handle requests to the bank service
    public void withdrawFundsFromClient(int clientId, double amount) {
        String url = "http://localhost:8081/bank/accounts/" + clientId + "/withdraw";
        restTemplate.postForEntity(url, amount, String.class);
    }

    public void depositFundsToClient(int clientId, double amount) {
        String url = "http://localhost:8081/bank/accounts/" + clientId + "/deposit";
        restTemplate.postForEntity(url, amount, String.class);
    }
}
