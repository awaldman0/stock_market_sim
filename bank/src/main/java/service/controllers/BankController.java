package service.controllers;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import service.bank.BankService;
import service.core.BankAccount;


/** Banking Service
 *
 * Endpoints:
 * - POST /accounts - create a new bank account
 * - GET /accounts/{clientId} - get a specific bank account
 * - DELETE /accounts/{clientId} - remove a bank account
 * - POST /accounts/{clientId}/deposit - deposit funds into a bank account
 * - POST /accounts/{clientId}/withdraw - withdraw funds from a bank account
 * - GET /accounts/{clientId}/balance - get the balance of a bank account
 *
 */

@RestController
public class BankController {
    private final BankService bankService;
    @Autowired
    public BankController(BankService bank) {
        this.bankService = bank;
    }

    @GetMapping(path="/", produces="application/json")
    public ResponseEntity<String> testEndpoint() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body("Bank Service is running");
    }

    //create a new bank account
    @PostMapping(path="/accounts", consumes="application/json", produces="application/json")
    public ResponseEntity<BankAccount> createAccount(@RequestBody Map<String, Object> requestBody) {
        Integer playerId = (Integer) requestBody.get("clientId");
        String accountName = (String) requestBody.get("accountName");   
        Double initialFunds = (Double) requestBody.get("initialFunds");
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(bankService.createAccount(playerId, accountName, initialFunds));
    }

    //remove a bank account
    @DeleteMapping(path="/accounts/{accountID}")
    public ResponseEntity<Void> removePlayer(@PathVariable Integer accountID) {
        bankService.removeAccount(accountID);
        return ResponseEntity
                .noContent()
                .build();
    }

    //get a specific bank account
    @GetMapping(path="/accounts/{accountID}", produces="application/json")
    public ResponseEntity<BankAccount> getAccount(@PathVariable Integer accountID) {
        BankAccount account = bankService.getAccount(accountID);
        if (account != null) {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(account);
        } else {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .build();
        }
    }

    //deposit funds into a bank account
    @PostMapping(path="/accounts/{accountID}/deposit", produces="application/json")
    public ResponseEntity<Void> depositFunds(@PathVariable Integer accountID, @RequestBody Double amount) {
        BankAccount account = bankService.getAccount(accountID);
        if (account != null) {
            bankService.depositFunds(accountID, amount);
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .build();
        } else {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .build();
        }
    }
    //withdraw funds from a bank account
    @PostMapping(path="/accounts/{accountID}/withdraw", produces="application/json")
    public ResponseEntity<Void> withdrawFunds(@PathVariable Integer accountID, @RequestBody Double amount) {
        BankAccount account = bankService.getAccount(accountID);
        if (account != null) {
            try {
                bankService.withdrawFunds(accountID, amount);
                return ResponseEntity
                    .status(HttpStatus.OK)
                    .build();
            } catch (IllegalArgumentException e) {
                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .build();
            }
        } else {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .build();
        }
    }
    //get the balance of a bank account
    @GetMapping(path="/accounts/{accountID}", produces="application/json")
    public ResponseEntity<Double> getBalance(@PathVariable Integer accountID) {
        BankAccount account = bankService.getAccount(accountID);
        if (account != null) {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(account.getBalance());
        } else {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .build();
        }
    }

}
