package com.bankcore.operations.processors;

import com.bankcore.account.Account;
import com.bankcore.account.AccountService;
import com.bankcore.operations.ConsoleOperationType;
import com.bankcore.operations.OperationCommandProcessor;
import com.bankcore.user.User;
import com.bankcore.user.UserService;
import org.springframework.stereotype.Component;

import java.util.Scanner;
/**
 * Handles the ACCOUNT_CLOSE console operation.
 */
@Component
public class CloseAccountProcessor implements OperationCommandProcessor {
    private final Scanner scanner;
    private final AccountService accountService;
    private final UserService userService;

    public CloseAccountProcessor(Scanner scanner, AccountService accountService, UserService userService) {
        this.scanner = scanner;
        this.accountService = accountService;
        this.userService = userService;
    }

    @Override
    public void processOperation() {
        System.out.println("Enter account id to close:");
        int accountId = Integer.parseInt(scanner.nextLine());

        // Close the account; its remaining balance is moved to another account of the same user
        Account account = accountService.closeAccount(accountId);

        // The account must also be removed from the owner's account list,
        // because the user object keeps its own copy of the list
        User user = userService.findUserById(account.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("No such user with id=%s"
                        .formatted(account.getUserId())));
        user.getAccountList().remove(account);

        System.out.println("Account successfully closed with id=%s".formatted(accountId));
    }

    @Override
    public ConsoleOperationType getOperationType() {
        return ConsoleOperationType.ACCOUNT_CLOSE;
    }
}
