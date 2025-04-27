package service.controllers;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import service.core.AbstractCompany;
import service.core.Trade;
import service.market.MarketService;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;
import java.util.Random;

/** Market Service
 * Intermediary between clients and companies in the exchange market
 *
 * Endpoints:
 * - GET /companies - get list of companies in market
 * - POST /companies - add a company to the market
 * - DELETE /companies - remove a company from the market
 * - GET /companies/{companyId} - get a specific company's info
 * - POST /companies/{companyId}/buy - buy shares from a specific company
 * - POST /companies/{companyId}/sell - sell company shares
 *
 */

// SOMETHING I NEED TO IMPLEMENT: how will market contact companies
// should I have a separate market class that is composed of companies (e.g. add / remove company) and then have the controller as well
// should I define endpoints to allow companies to register with the market service
// ^ seems counterintuitive because market service would be maintaining list of companies and that
// it not its role

// define a default base endpoint for the class
@RestController(value="/market")
public class MarketController {
    private final MarketService market;

    // Spring will search for beans (objects managed by Spring) that match parameter(s)
        // beans are created with annotations like @Service, @RestController, etc.
        // the parameters are what the MarketController DEPENDS ON
    // and will create and inject them when class is instantiated
    // removes the need for news on behalf of programmer
    @Autowired
    public MarketController(MarketService market) {
        this.market = market;
    }

    @Value("${server.port}")
    private int serverPort;

    // path is empty string because request references base url /companies
    @GetMapping(path="/companies", produces="application/json")
    public ResponseEntity<List<AbstractCompany>> getAllCompanies() {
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
    @PostMapping(path="/companies/{companyId}", consumes="application/json")
    public ResponseEntity<AbstractCompany> addCompanyToMarket(HttpServletRequest request, @RequestBody AbstractCompany company) {
        market.addCompany(company);
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("Content-Location", request.getRequestURI())
                .body(company);
    }

    @DeleteMapping(path="/companies/{companyId}")
    public ResponseEntity<Void> removeCompanyFromMarket(@RequestBody AbstractCompany company) {
        market.removeCompany(company);
        // delete request returns no content (204 status)
        return ResponseEntity
                .noContent()
                .build();
    }

    @PostMapping(path="/companies/{companyId}/buy", consumes="application/json", produces="application/json")
    public ResponseEntity<Trade> buyCompanyShares (@RequestBody Integer quantity, @PathVariable Integer companyId) {

    }

    @PostMapping(path="/companies/{companyId}/sell", consumes="application/json", produces="application/json")
    public ResponseEntity<Trade> sellCompanyShares (@RequestBody Integer quantity, @PathVariable Integer companyId) {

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
