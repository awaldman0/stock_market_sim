package service.market;

import org.springframework.stereotype.Service;
import service.core.AbstractCompany;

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

    public MarketService(Map<Integer, AbstractCompany> companies) {
        this.companies = companies;
    }

    public MarketService() {
        this.companies = new ConcurrentHashMap<>();
    }

    public void addCompany(AbstractCompany company) {
        int companyId = company.getId();
        companies.putIfAbsent(companyId, company);
    }

    public void removeCompany(AbstractCompany company) {
        int companyId = company.getId();
        companies.remove(companyId);
    }
}