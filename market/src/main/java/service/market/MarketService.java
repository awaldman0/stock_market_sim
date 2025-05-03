package service.market;

import org.springframework.stereotype.Service;
import service.core.Company;
import service.core.Trade;
import service.market.exception.CompanyNotFoundException;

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
    private Map<Integer, Trade> trades;

    public MarketService(Map<Integer, Company> companies, Map<Integer, Trade> trades) {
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

    public boolean hasCompany(Company company) {
        return companies.containsKey(company.getId());
    }

    public void removeCompany(int companyId) {
        if (!companies.containsKey(companyId)) {
            throw new CompanyNotFoundException("Company with specified ID not found");
        }
        companies.remove(companyId);
    }

    public List<Company> getCompanies() {
        return new ArrayList<>(companies.values());
    }

    public Company getCompany(int companyId) {
        return companies.get(companyId);
    }

    public void addTrade(Trade trade) {
        trades.put(trade.getId(), trade);
    }

    public Trade getTrade(Integer tradeId) {
        return trades.get(tradeId);
    }

    public List<Trade> getTradesByCompany(int companyId) {
        List<Trade> companyTrades = trades.values().stream().filter(trade -> trade.getCompanyId() == companyId).toList();
        return companyTrades;
    }

    public List<Trade> getAllTrades() {
        return new ArrayList<>(trades.values());
    }
}