package service.market;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.InetAddress;
import java.net.UnknownHostException;

/** Market Service
 * Intermediary between clients and companies in the exchange market
 *
 * Features:
 */

// SOMETHING I NEED TO IMPLEMENT: how will market contact companies
// should I have a separate market class that is composed of companies (e.g. add / remove company) and then have the controller as well
// should I define endpoints to allow companies to register with the market service
    // ^ seems counterintuitive because market service would be maintaining list of companies and that
    // it not its role

// define a default base endpoint for the class
@RestController(value="/companies")
public class MarketService {
    /* Endpoints
    - purchaseSharesFromCompany
    - sellShares
    - getSharePrices
    - getCompanyInfo
    - something to think about implementing: maintaining a trade history
        - a trade also seems an intuitive response for purchasing / selling shares
        - and a trade stub can be returned and added to the trade history
     */
    @Value("${server.port}")
    private int serverPort;

    @RequestMapping(
            value="/"
    )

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
