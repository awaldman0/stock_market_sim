package service.core;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Trade implements Serializable {
    private static int COUNTER = 2000;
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

    public int getId() {
        return id;
    }

    public int getClientId() {
        return clientId;
    }

    public int getCompanyId() {
        return companyId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public double getSharePrice() {
        return sharePrice;
    }

    public int getQuantityPurchased() {
        return quantityPurchased;
    }

    // only implemented getters under assumption that trades should not be modified once created
}
