package com.bankcore.operations.processors;

import com.bankcore.account.Account;
import com.bankcore.account.AccountService;
import com.bankcore.operations.ConsoleOperationType;
import com.bankcore.operations.OperationCommandProcessor;
import com.bankcore.user.UserService;
import org.springframework.stereotype.Component;

import java.util.Scanner;
/**
 * Handles the ACCOUNT_CREATE console operation:
 * opens an additional account for an existing user.
 */
@Component
public class CreateAccountProcessor implements OperationCommandProcessor {

    private final Scanner scanner;
    private final UserService userService;
    private final AccountService accountService;

    public CreateAccountProcessor(Scanner scanner, UserService userService, AccountService accountService) {
        this.scanner = scanner;
        this.userService = userService;
        this.accountService = accountService;
    }

    @Override
    public void processOperation() {
        System.out.println("Enter the user id for which to create an account:");
        int userId = Integer.parseInt(scanner.nextLine());

        // The user must exist, otherwise the operation fails
        var user = userService.findUserById(userId)
                .orElseThrow(
                        () -> new IllegalArgumentException("No such user with id=%d"
                                .formatted(userId)));

        // Create the account in the service and also attach it to the user's account list
        Account account = accountService.createAccount(user);
        user.getAccountList().add(account);

        System.out.printf("New account created with Id: %s for user: %s%n",
                account.getId(),
                user.getLogin());
    }

    @Override
    public ConsoleOperationType getOperationType() {
        return ConsoleOperationType.ACCOUNT_CREATE;
    }
}
