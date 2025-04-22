package service.market;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RestController;

import java.net.InetAddress;
import java.net.UnknownHostException;

// spring boot controller
// intermediary between client, companies, and bank
@RestController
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
