package service.controllers;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import service.clients.BankClient;
import service.clients.CompanyClient;
import service.core.Company;
import service.core.Trade;
import service.market.MarketService;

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
    // Spring will search for beans (objects managed by Spring) that match parameter(s)
        // beans are created with annotations like @Service, @RestController, etc.
        // the parameters are what the MarketController DEPENDS ON
    // and will create and inject them when class is instantiated
    // removes the need for news on behalf of programmer
    @Autowired
    public MarketController(MarketService market, BankClient bankClient, CompanyClient companyClient) {
        this.market = market;
        this.bankClient = bankClient;
        this.companyClient = companyClient;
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

//    @PostMapping(path="/companies/{companyId}/buy", consumes="application/json", produces="application/json")
//    public ResponseEntity<Trade> buyCompanyShares (@RequestBody Integer quantity, @PathVariable Integer companyId) {
//        // layout:
//        // make a template request to the specified company to purchase their shares
//            // update the companies shares and create a trade object
//        // clientId should also be passed in the request body so that their shareHoldings can be updated
//    }
//
//    @PostMapping(path="/companies/{companyId}/sell", consumes="application/json", produces="application/json")
//    public ResponseEntity<Trade> sellCompanyShares (@RequestBody Integer quantity, @PathVariable Integer companyId) {
//        // layout:
//        // make a template request to the specified company to reclaimShares
//        // update the companies shares and create a trade object
//        // clientId should also be passed in the request body so that their shareHoldings can be updated
//    }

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
