package service.controllers;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import service.clients.BankClient;
import service.clients.CompanyClient;
import service.clients.PlayerClient;
import service.core.*;
import service.market.MarketService;
import service.market.exception.CompanyNotFoundException;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

/** Market Service
 * Intermediary between clients and companies in the exchange market
 *
 * Endpoints:
 * - GET /companies - get list of companies in market
 * - POST /companies - add a company to the market
 * - GET /companies/{companyId} - get a specific company's info
 * - DELETE /companies/{companyId} - remove a company from the market
 * - POST /companies/{companyId}/buy - buy shares from a specific company
 * - POST /companies/{companyId}/sell - sell company shares
 *
 */

// define a default base endpoint for the class
@RestController
public class MarketController {
    private final MarketService market;
    // clients to interface with bank & company services
    private final BankClient bankClient;
    private final CompanyClient companyClient;
    private final PlayerClient playerClient;
    // Spring will search for beans (objects managed by Spring) that match parameter(s)
        // beans are created with annotations like @Service, @RestController, etc.
        // the parameters are what the MarketController DEPENDS ON
    // and will create and inject them when class is instantiated
    // removes the need for news on behalf of programmer
    @Autowired
    public MarketController(MarketService market, BankClient bankClient, CompanyClient companyClient, PlayerClient playerClient) {
        this.market = market;
        this.bankClient = bankClient;
        this.companyClient = companyClient;
        this.playerClient = playerClient;
    }

    @Value("${server.port}")
    private int serverPort;

    @GetMapping(path="/")
    public ResponseEntity<String> testEndpoint() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body("Hello World");
    }

    // path is empty string because request references base url /companies
    @GetMapping(path="/companies", produces="application/json")
    public ResponseEntity<List<Company>> getAllCompanies() {
        return ResponseEntity.
                status(HttpStatus.OK)
                .body(market.getCompanies());
    }

    /**
     *
     * @param request - object containing data related to request
     * @param company - company to add to market
     * @return ResponseEntity containing resource and its location
     */
    @PostMapping(path="/companies", consumes="application/json")
    public ResponseEntity<Company> addCompanyToMarket(HttpServletRequest request, @RequestBody Company company) {
        market.addCompany(company);
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("Content-Location", request.getRequestURI())
                .body(company);
    }

    @DeleteMapping(path="/companies/{companyId}")
    public ResponseEntity<Void> removeCompanyFromMarket(@PathVariable Integer companyId) {
        market.removeCompany(companyId);
        // delete request returns no content (204 status)
        return ResponseEntity
                .noContent()
                .build();
    }

    @PostMapping(path="/companies/{companyId}/buy", consumes="application/json", produces="application/json")
    public ResponseEntity<Trade> buyCompanyShares (@RequestBody Integer clientId, @RequestBody Integer quantity, @PathVariable Integer companyId) throws Exception {
        Company company = market.getCompany(companyId);
        if (company == null) {
            throw new CompanyNotFoundException("Company with specified ID not found.");
        }

        Player client = playerClient.getPlayer(clientId);
        if (client == null) {
            throw new Exception("Player with specified ID not found.");
        }

        double playerBalance = client.getBalance();
        double tradeValue = company.getSharePrice() * quantity;
        if (playerBalance < tradeValue) {
            throw new Exception("Unable to execute trade request");
        }

        // withdraw funds from player
        bankClient.withdrawFromClient(clientId, tradeValue);

        // maybe find something else to return because market already knows data about company
        // does not need more information on company
        // - thinking something like a sellResponse (reclaimResponse for other controller)
        ResponseEntity<CompanyDTO> companyData = companyClient.sellShares(company, quantity);
        // if sellResponse.status = Success ...

        // create trade
        Trade trade = new Trade(
                clientId,
                companyId,
                company.getName(),
                company.getSharePrice(),
                quantity);
        // add to market history
        market.addTrade(trade);
        // update player's shareHoldings
        ShareHolding holding = client.getShareHolding(companyId);
        // create new share holding if necessary
        if (holding == null) {
            holding = new ShareHolding(companyId, company.getName(), tradeValue, quantity);
            client.addShareHolding(holding);
        } else {
            holding.addQuantity(quantity);
            holding.addValue(tradeValue);
        }

        return ResponseEntity.
                status(HttpStatus.OK).
                body(trade);
    }

    @PostMapping(path="/companies/{companyId}/sell", consumes="application/json", produces="application/json")
    public ResponseEntity<Trade> sellCompanyShares (@RequestBody Integer clientId, @RequestBody Integer quantity, @PathVariable Integer companyId) {
        Company company = market.getCompany(companyId);
        if (company == null) {
            throw new CompanyNotFoundException("Company with specified ID not found.");
        }

        Player client = playerClient.getPlayer(clientId);
        if (client == null) {
            throw new Exception("Player with specified ID not found.");
        }

        // update player's balance to reflect sale of shares
        double tradeValue = company.getSharePrice() * quantity;
        bankClient.depositToClient(clientId, tradeValue);

        // maybe find something else to return because market already knows data about company
        // does not need more information on company
        // - thinking something like a reclaimResponse
        ResponseEntity<CompanyDTO> companyData = companyClient.reclaimShares(company, quantity);
        // if reclaimResponse.status = Success ...

        // create trade
        Trade trade = new Trade(
                clientId,
                companyId,
                company.getName(),
                company.getSharePrice(),
                quantity);
        // add trade to market history
        market.addTrade(trade);

        // update player's share holdings
        ShareHolding holding = client.getHolding(companyId);
        holding.subtractQuantity(quantity);
        holding.subtractValue(tradeValue);

        return ResponseEntity.
                status(HttpStatus.OK).
                body(trade);
    }

    @GetMapping(path="/trades", produces="application/json")
    public ResponseEntity<List<Trade>> getTradeHistory(@RequestParam Integer companyId) {
        // fetch trade history of all companies
        if (companyId == null) {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(market.getAllTrades());
        }

        // return trades for individual company
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(market.getTrades(companyId));
    }

    private String getHost () {
        try {
            InetAddress host = InetAddress.getLocalHost();
            return "%s:%d".formatted(host.getHostAddress(),
                    serverPort);
        } catch (UnknownHostException unknownHostException) {
            unknownHostException.printStackTrace();
        }

        return null;
    }
}
