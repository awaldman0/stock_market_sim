package service.market;

// spring boot controller
// intermediary between client, companies, and bank
@RestController
public class MarketService {
    /* Endpoints
    - purchaseSharesFromCompany
    - sellShares
    - getSharePrices
    - getCompanyInfo
     */
    @Value($"{server.port}")
    private int serverPort;

}
