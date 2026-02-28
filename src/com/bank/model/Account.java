package com.bank.model;

public class Account {

    private double balance;
    private boolean active;

    public Account(double balance, boolean active) {
        this.balance = balance;
        this.active = active;
    }

    public double getBalance() {
        return balance;
    }

    public boolean isActive() {
        return active;
    }

    public void deduct(double amount) {
        this.balance -= amount;
    }
}