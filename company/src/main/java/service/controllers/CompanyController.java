package service.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import service.companies.CompanyA;
import service.companies.CompanyB;
import service.core.Company;
import service.core.CompanyDTO;
import service.core.TradeDTO;

import java.util.HashMap;
import java.util.Map;

@RestController
public class CompanyController {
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
    public ResponseEntity<CompanyDTO> sellShares(@RequestBody Company company, @RequestBody Integer quantity) {
        company.decreaseShares(quantity);
        // package this into a method in Company class potentially - toDTO
        CompanyDTO companyData = new CompanyDTO(company.getId(), company.getName(), company.getSharePrice(), company.getNumShares());
        return ResponseEntity.
                status(HttpStatus.OK)
                .body(companyData);
    }

    /**
     *
     * @param quantity - num shares to reclaim
     * @param company - company reclaiming shares
     * @return - CompanyDTO containing details of reclaiming company
     */
    @PostMapping(path="/reclaim", consumes="application/json")
    public ResponseEntity<CompanyDTO> reclaimShares(@RequestBody Company company, @RequestBody Integer quantity) {
        company.increaseShares(quantity);
        CompanyDTO companyData = new CompanyDTO(company.getId(), company.getName(), company.getSharePrice(), company.getNumShares());
        return ResponseEntity.
                status(HttpStatus.OK)
                .body(companyData);
    }

}
