package service.market;

import org.springframework.stereotype.Service;
import service.core.AbstractCompany;
import service.core.Trade;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** MarketService
 * Purpose:
 * - Manage which companies are in the market
 * - MarketController utilizes a MarketService to manage companies
 */

// Service annotates classes that handle business logic
// makes MarketService a bean for Spring to manage
@Service
public class MarketService {
    private Map<Integer, AbstractCompany> companies;
    private Map<Integer, Trade> trades;

    public MarketService(Map<Integer, AbstractCompany> companies, Map<Integer, Trade> trades) {
        this.companies = companies;
        this.trades = trades;
    }

    public MarketService() {
        this.companies = new ConcurrentHashMap<>();
        this.trades = new ConcurrentHashMap<>();
    }

    public void addCompany(AbstractCompany company) {
        int companyId = company.getId();
        companies.putIfAbsent(companyId, company);
    }

    public void removeCompany(AbstractCompany company) {
        int companyId = company.getId();
        companies.remove(companyId);
    }

    public AbstractCompany getCompany(int companyId) {
        return companies.get(companyId);
    }

    public void addTrade(Trade trade) {
        int tradeId = trade.getId();
        trades.putIfAbsent(tradeId, trade);
    }

    public Trade getTrade(Integer tradeId) {
        return trades.get(tradeId);
    }
}