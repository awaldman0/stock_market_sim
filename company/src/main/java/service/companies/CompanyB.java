package service.companies;
import service.core.Company;


public class CompanyB extends Company {
    private static final double SHARE_MULTIPLIER = 1.5;
    private static final int MULTIPLIER_ODDS = 100;
    private String name;
    private int id;
    private double sharePrice;
    private int numShares;

    private static final CompanyB instance;

    // Eagerly initialized singleton with a static block (so that I can put a breakpoint on the code)
    static {
        instance = new CompanyB("CompanyB", 30.0, SHARE_MULTIPLIER, 1000);
    }

    private CompanyB(String name, double sharePrice, double shareMultiplier, int numShares) {
        super(name, sharePrice, shareMultiplier, numShares);
    }

    public static CompanyB getInstance() {
        return instance;
    }

    @Override
    public void updateShareMultiplier() {}
    @Override
    public void updateSharePrice() {}
}

