package service.core;

import java.io.Serializable;

public abstract class Company implements Serializable {
    private static int COUNTER = 2000;
    private int id;
    private String name;
    private double sharePrice;
    private double shareMultiplier;
    private int numShares;

    public Company(String name, double sharePrice, double shareMultiplier, int numShares) {
        this.id = COUNTER++;
        this.name = name;
        this.sharePrice = sharePrice;
        this.shareMultiplier = shareMultiplier;
        this.numShares = numShares;
    }

    public Company() {
        this.id = COUNTER++;
        this.sharePrice = 30.0;
        this.shareMultiplier = 1.0;
        this.numShares = 1000;
    }
    public int getId() {
        return id;
    }

    public int getNumShares() {
        return numShares;
    }

    public double getSharePrice() {
        return sharePrice;
    }

    public String getName() {
        return name;
    }

    public void increaseShares(int numShares) {
        if (numShares <= 0) {
            throw new IllegalArgumentException("Number of shares must be greater than zero");
        }
        this.numShares += numShares;
    }

    public void decreaseShares(int numShares) {
        if (numShares <= 0 || numShares > this.numShares) {
            throw new IllegalArgumentException("Number of shares must be greater than zero and less than current number of shares");
        }
        this.numShares -= numShares;
    }

    // allow individual companies to implement
    public void updateShareMultiplier() {}
    public void updateSharePrice() {}
}