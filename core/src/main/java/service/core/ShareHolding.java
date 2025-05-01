package service.core;

public class ShareHolding {
    private static int COUNTER = 4000;
    private int id;
    private int companyId;
    private String companyName; // company
    private double value; // overall value value += (quantity * sharePrice)
    private int quantity;

    public ShareHolding(int companyId, String companyName, double value, int quantity) {
        this.id = COUNTER++;
        this.companyId = companyId;
        this.companyName = companyName;
        this.value = value;
        this.quantity = quantity;
    }

    public int getId() {
        return id;
    }

    public int getCompanyId() {
        return companyId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public double getValue() {
        return value;
    }

    public int getQuantity() {
        return quantity;
    }

    public void subtractQuantity(int quantity) {
        if (quantity <= 0 || quantity > this.quantity) {
            throw new IllegalArgumentException("Quantity must be greater than 0 and less than or equal to current quantity");
        }
        this.quantity -= quantity;
    }

    public void addQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }
        this.quantity += quantity;
    }

    public void subtractValue(double value) {
        if (value <= 0) {
            throw new IllegalArgumentException("Value must be positive");
        }
        this.value -= value;
    }

    public void addValue(double value) {
        if (value <= 0) {
            throw new IllegalArgumentException("Value must be positive");
        }
        this.value += value;
    }
}
