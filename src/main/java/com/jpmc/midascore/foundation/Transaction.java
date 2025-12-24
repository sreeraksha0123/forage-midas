package com.jpmc.midascore.foundation;

public class Transaction {
    private long userId;
    private float amount;

    public Transaction() {
    }

    public Transaction(long userId, float amount) {
        this.userId = userId;
        this.amount = amount;
    }

    public long getUserId() {
        return userId;
    }

    public float getAmount() {
        return amount;
    }
}