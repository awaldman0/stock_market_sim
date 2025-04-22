package service.core;

public class ShareHolding {
    private String name; // company
    private double value; // overall value value += (quantity * sharePrice)
    private int quantity;

    public ShareHolding(String name, double value, int quantity) {
        this.name = name;
        this.value = value;
        this.quantity = quantity;
    }
    public ShareHolding() {}
}
