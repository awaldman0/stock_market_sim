package service.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import service.core.Company;
import service.core.Trade;
import service.core.TradeResponse;

@RestController
public class CompanyController {
    private final boolean TRADE_SUCCESS = true;
    private final boolean TRADE_FAILURE = false;

    // by default spring uses empty constructor for controllers
    // with no dependencies here for clarity
    public CompanyController() {
    }

    /**
     *
     * @param quantity - num shares to sell
     * @param company - company selling shares
     * @return - CompanyDTO containing details of selling company
     */
    @PostMapping(path="/sell", consumes="application/json")
    public ResponseEntity<TradeResponse> sellShares(@RequestBody Company company, @RequestParam Integer quantity) {
        double tradeValue = quantity * company.getSharePrice();
        company.decreaseShares(quantity);
        TradeResponse tradeData = new TradeResponse(TRADE_SUCCESS, quantity, tradeValue);
        return ResponseEntity.
                status(HttpStatus.OK)
                .body(tradeData);
    }

    /**
     *
     * @param quantity - num shares to reclaim
     * @param company - company reclaiming shares
     * @return - CompanyDTO containing details of reclaiming company
     */
    @PostMapping(path="/reclaim", consumes="application/json")
    public ResponseEntity<TradeResponse> reclaimShares(@RequestBody Company company, @RequestParam Integer quantity) {
        // calculate trade value before updating shares (potentially update share price)
        double tradeValue = quantity * company.getSharePrice();
        company.increaseShares(quantity);
        TradeResponse tradeData = new TradeResponse(TRADE_SUCCESS, quantity, tradeValue);
        return ResponseEntity.
                status(HttpStatus.OK)
                .body(tradeData);
    }

}
