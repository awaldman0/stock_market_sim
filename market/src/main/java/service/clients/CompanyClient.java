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
public class CompanyClient {
    private final RestTemplate restTemplate;

    public CompanyClient(RestTemplateBuilder restTemplateBuilder) {
        this.restTemplate = restTemplateBuilder.build();
    }


}
