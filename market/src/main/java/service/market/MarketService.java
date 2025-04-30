package service.market;

import org.springframework.stereotype.Service;
import service.core.Company;
import service.core.Trade;

import java.util.ArrayList;
import java.util.List;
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
    private Map<Integer, Company> companies;
    private Map<Integer, List<Trade>> trades;

    public MarketService(Map<Integer, Company> companies, Map<Integer, List<Trade>> trades) {
        this.companies = companies;
        this.trades = trades;
    }

    public MarketService() {
        this.companies = new ConcurrentHashMap<>();
        this.trades = new ConcurrentHashMap<>();
    }

    public void addCompany(Company company) {
        int companyId = company.getId();
        companies.putIfAbsent(companyId, company);
    }

    public void removeCompany(int companyId) {
        companies.remove(companyId);
    }

    public List<Company> getCompanies() {
        return new ArrayList<>(companies.values());
    }

    public Company getCompany(int companyId) {
        return companies.get(companyId);
    }

    public void addTrade(Trade trade) {
        // computeIfAbsent returns the list if it exists already, otherwise creates new
        trades.computeIfAbsent(trade.getId(), k -> new ArrayList<>()).add(trade);
    }

    public List<Trade> getTrades(Integer tradeId) {
        return trades.get(tradeId);
    }

    public List<Trade> getAllTrades() {
        List<Trade> allTrades = new ArrayList<>();
        for (List<Trade> tradeList : trades.values()) {
            allTrades.addAll(tradeList);
        }

        return allTrades;
    }
}