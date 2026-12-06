package com.bankcore.account;

import com.bankcore.user.User;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * Service responsible for all account-related operations:
 * creating, finding, depositing, withdrawing, transferring and closing accounts.
 * Accounts are stored in memory (no database).
 */
@Service
public class AccountService {
    // In-memory storage of accounts: account id -> account
    private final Map<Integer, Account> accountMap;
    // Simple auto-increment counter used to generate unique account ids
    private int idCounter;
    // Configuration values (default balance, transfer commission)
    private final AccountProperties accountProperties;

    public AccountService(AccountProperties accountProperties) {
        this.accountProperties = accountProperties;
        this.accountMap = new HashMap<>();
        this.idCounter = 0;

    }

    /**
     * Creates a new account for the given user with the default initial balance
     * taken from the application properties.
     */
    public Account createAccount(User user) {
        idCounter++;

        Account account = new Account(idCounter, user.getId(), accountProperties.getDefaultAccountAmount());
        accountMap.put(account.getId(), account);

        return account;
    }

    /**
     * Looks up an account by its id.
     * Returns an empty Optional if no such account exists.
     */
    public Optional<Account> findAccountById(int id) {
        return Optional.ofNullable(accountMap.get(id));
    }

    /**
     * Returns all accounts that belong to the user with the given id.
     */
    public List<Account> getAllUserAccounts(int userId) {

        return accountMap.values()
                .stream()
                .filter(account -> account.getUserId() == userId)
                .toList();
    }

    /**
     * Adds money to the account balance.
     *
     * @throws IllegalArgumentException if the account does not exist
     *
     */
    public void depositAccount(int accountId, int moneyToDeposit) {
        // Fail fast if the account does not exist
        Account account = findAccountById(accountId)
                .orElseThrow(() -> new IllegalArgumentException("No such account: id=%d".formatted(accountId)));

        // Validate the amount before changing the balance
        if(moneyToDeposit <= 0) {
            throw new IllegalArgumentException("Cannot deposit not positive amount: amount=%s"
                    .formatted(moneyToDeposit));
        }

        account.setMoneyAccount(account.getMoneyAccount() + moneyToDeposit);
    }

    /**
     * Withdraws money from the account.
     *
     * @throws IllegalArgumentException if the account does not exist
     *
     */
    public void withdrawFromAccount(int accountId, int moneyToWithdraw) {
        // Fail fast if the account does not exist
        Account account = findAccountById(accountId)
                .orElseThrow(() -> new IllegalArgumentException("No such account: id=%d".formatted(accountId)));

        // The withdrawal amount must be strictly positive
        if(moneyToWithdraw <= 0) {
            throw new IllegalArgumentException("Cannot withdraw not positive amount: amount=%s"
                    .formatted(moneyToWithdraw));
        }

        // Not enough funds on the account
        if(account.getMoneyAccount() < moneyToWithdraw) {
            throw new IllegalArgumentException(("Cannot withdraw from amount: id=%s, " +
                    "moneyAmount=%s, attemptedWithdraw=%s%n")
                    .formatted(account.getId(), account.getMoneyAccount(), moneyToWithdraw));
        }

        account.setMoneyAccount(account.getMoneyAccount() - moneyToWithdraw);
    }

    /**
     * Closes an account. The remaining balance is moved to another account
     * of the same user. A user cannot close their only account.
     *
     * @return the account that was closed
     */
    public Account closeAccount(int accountId) {
        Account accountToRemove = findAccountById(accountId)
                .orElseThrow(() -> new IllegalArgumentException("No such account: id=%d".formatted(accountId)));

        // A user must always keep at least one account
        List<Account> accountList = getAllUserAccounts(accountToRemove.getUserId());
        if(accountList.size() == 1) {
            throw new IllegalArgumentException("Cannot close the only one account");
        }

        // Pick any other account of the same user to receive the remaining money
        Account accountToDeposit = accountList.stream()
                .filter(item -> item.getId() != accountToRemove.getId())
                .findFirst()
                .orElseThrow();

        // Move the remaining balance, then remove the closed account
        accountToDeposit.setMoneyAccount(accountToDeposit.getMoneyAccount()
                + accountToRemove.getMoneyAccount());
        accountMap.remove(accountId);

        return accountToRemove;
    }

    /**
     * Transfers money between two accounts.
     * Transfers between accounts of the same user are free; transfers to
     * another user's account are charged a percentage commission.
     */
    public void transfer(int fromAccountId, int toAccountId, int amountToTransfer) {
        // Both accounts must exist
        Account accountFrom = findAccountById(fromAccountId)
                .orElseThrow(() -> new IllegalArgumentException("No such account: id=%d"
                        .formatted(fromAccountId)));

        Account accountTo = findAccountById(toAccountId)
                .orElseThrow(() -> new IllegalArgumentException("No such account: id=%d"
                        .formatted(toAccountId)));

        // The transfer amount must be strictly positive
        if(amountToTransfer <= 0) {
            throw new IllegalArgumentException("Cannot transfer not positive amount: amount=%s"
                    .formatted(amountToTransfer));
        }

        // The source account must have enough money
        if(accountFrom.getMoneyAccount() < amountToTransfer) {
            throw new IllegalArgumentException(("Cannot withdraw from amount: id=%s, " +
                    "moneyAmount=%s, attemptedTransfer=%s%n")
                    .formatted(accountFrom.getId(), accountFrom.getMoneyAccount(), amountToTransfer));
        }

        // Amount the receiver actually gets:
        // - same owner: full amount (no commission)
        // - different owner: amount minus commission (result is truncated to int)
        int totalAmountToDeposit = accountTo.getUserId() == accountFrom.getUserId()
                ? amountToTransfer
                : (int) (amountToTransfer - amountToTransfer * accountProperties.getTransferCommission());

        // The sender always loses the full amount; the receiver gets the amount after commission
        accountFrom.setMoneyAccount(accountFrom.getMoneyAccount() - amountToTransfer);
        accountTo.setMoneyAccount(accountTo.getMoneyAccount() + totalAmountToDeposit);
    }
}
