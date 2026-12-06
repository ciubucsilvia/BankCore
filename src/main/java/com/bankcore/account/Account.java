package com.bankcore.account;

/**
 * Represents a bank account that belongs to a single user.
 */
public class Account {
    // Unique account id (never changes)
    private final int id;
    // Id of the user who owns this account (never changes)
    private final int userId;
    // Current balance of the account
    private double moneyAccount;

    public Account(int id, int userId, double moneyAccount) {
        this.id = id;
        this.userId = userId;
        this.moneyAccount = moneyAccount;
    }

    public int getId() {
        return id;
    }

    public int getUserId() {
        return userId;
    }

    public double getMoneyAccount() {
        return moneyAccount;
    }

    public void setMoneyAccount(double moneyAccount) {
        this.moneyAccount = moneyAccount;
    }

    @Override
    public String toString() {
        return "Account{" +
                "id=" + id +
                ", userId=" + userId +
                ", moneyAccount=" + moneyAccount +
                '}';
    }
}
