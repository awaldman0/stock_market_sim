package service.core;

import java.io.Serializable;

public class Trade implements Serializable {
    private static int COUNTER = 3000;
    private int id;
    private int clientId;
    private int companyId;
    private String companyName;
    private double sharePrice;
    private int quantityPurchased;
    // maybe private String purchaseTime;

    public Trade(int clientId, int companyId, String companyName, double sharePrice, int quantityPurchased) {
        this.id = COUNTER++;
        this.clientId = clientId;
        this.companyId = companyId;
        this.sharePrice = sharePrice;
        this.quantityPurchased = quantityPurchased;
        this.companyName = companyName;
    }
    public Trade () {
        this.id = COUNTER++;
    }
    // price of share
    // name of company purchased from
    // time of purchase
    // int shareQuantity
    public int getId() {
        return id;
    }
}
