package service.core;

public class Trade {
    private int clientId;
    private int companyId;
    private String companyName;
    private double sharePrice;
    private int quantityPurchased;
    // maybe private String purchaseTime;

    public Trade(int clientId, int companyId, String companyName, double sharePrice, int quantityPurchased) {
        this.clientId = clientId;
        this.companyId = companyId;
        this.sharePrice = sharePrice;
        this.quantityPurchased = quantityPurchased;
        this.companyName = companyName;
    }
    public Trade () {}
    // price of share
    // name of company purchased from
    // time of purchase
    // int shareQuantity
}
