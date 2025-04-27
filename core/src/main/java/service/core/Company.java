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
    public void sellNumShares(int clientId, int numShares) {}
    public void reclaimNumShares(int clientId, int numShares) {}
    // method should involve random chance as to whether to increase / decrease share multiplier
    public void updateShareMultiplier() {}
    // uses shareMultiplier and maybe more randomness to determine if share price should increase
    public void updateSharePrice() {}
    // name
    // Share
    // price
    // name of share
    // current share_price
    // share multiplier
    // share quantity
    // public Company(name, sharePrice, numShares) {
    //      name
    //      sharePrice
    //      numShares
    // }

    // when a share is purchased
    // create a share object to represent the share in its current state
    // decrement numShares
}
