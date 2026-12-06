package com.bankcore.user;

import com.bankcore.account.Account;

import java.util.List;

/**
 * Represents a bank user with a unique login and a list of their accounts.
 */
public class User {
    // Unique user id
    private final int id;
    // Unique login name chosen at registration
    private final String login;
    // All accounts owned by this user
    private final List<Account> accountList;

    public User(int id, String login, List<Account> accountList) {
        this.id = id;
        this.login = login;
        this.accountList = accountList;
    }

    public int getId() {
        return id;
    }

    public String getLogin() {
        return login;
    }

    public List<Account> getAccountList() {
        return accountList;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", login='" + login + '\'' +
                ", accountList=" + accountList +
                '}';
    }
}
