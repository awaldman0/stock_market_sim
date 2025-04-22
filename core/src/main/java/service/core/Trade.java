package service.core;

public class Trade {
    private Client client;
    private double sharePrice;
    private int quantityPurchased;
    private String companyName;
    // maybe private String purchaseTime;

    public Trade(Client client, double sharePrice, int quantityPurchased, String companyName) {
        this.client = client;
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
