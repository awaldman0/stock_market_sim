package service.companies;

import org.springframework.stereotype.Service;
import service.core.Company;

public class CompanyA extends Company {
    private static final double SHARE_MULTIPLIER = 3.0;
    private static final int MULTIPLIER_ODDS = 200;
    private String name;
    private int id;
    private double sharePrice;
    private int numShares;

    private static final CompanyA instance;

    // Eagerly initialized singleton with a static block (so that I can put a breakpoint on the code)
    static {
        instance = new CompanyA("CompanyA", 30.0, SHARE_MULTIPLIER, 1000);
    }

    private CompanyA(String name, double sharePrice, double shareMultiplier, int numShares) {
        super(name, sharePrice, shareMultiplier, numShares);
    }

    public static CompanyA getInstance() {
        return instance;
    }

    @Override
    public void updateShareMultiplier() {}
    @Override
    public void updateSharePrice() {}
}
