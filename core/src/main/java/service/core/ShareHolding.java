package service.core;

import java.io.Serializable;

public class ShareHolding implements Serializable {
    private int companyId;
    private String companyName; // company
    private double value; // overall value value += (quantity * sharePrice)
    private int quantity;

    public ShareHolding(int companyId, String companyName, double value, int quantity) {
        this.companyId = companyId;
        this.companyName = companyName;
        this.value = value;
        this.quantity = quantity;
    }
    public ShareHolding() {}
}
