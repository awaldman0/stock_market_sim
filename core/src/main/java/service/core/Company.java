package service.core;

import java.io.Serializable;
import java.util.Random;

public class Company implements Serializable {
    private static int COUNTER = 2000;
    private int id;
    private String name;
    private double sharePrice;
    private int numShares;
    private final int INITIAL_SHARES;

    public Company(String name, double sharePrice, int numShares) {
        this.id = COUNTER++;
        this.name = name;
        this.sharePrice = sharePrice;
        this.numShares = numShares;
        this.INITIAL_SHARES = numShares;
    }

    public Company() {
        this.id = COUNTER++;
        this.sharePrice = 30.0;
        this.numShares = 1000;
        this.INITIAL_SHARES = numShares;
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

    public void updateSharePrice() {
        // unable to update share price
        if (numShares <= 0) {
            return;
        }
        double demand = (double) INITIAL_SHARES / this.numShares;
        this.sharePrice *= demand;
    }
}