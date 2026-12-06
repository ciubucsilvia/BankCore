package com.bankcore.operations.processors;

import com.bankcore.account.AccountService;
import com.bankcore.operations.ConsoleOperationType;
import com.bankcore.operations.OperationCommandProcessor;
import org.springframework.stereotype.Component;

import java.util.Scanner;
/**
 * Handles the ACCOUNT_DEPOSIT console operation.
 */
@Component
public class DepositAccountProcessor implements OperationCommandProcessor {

    private final Scanner scanner;
    private final AccountService accountService;

    public DepositAccountProcessor(Scanner scanner, AccountService accountService) {
        this.scanner = scanner;
        this.accountService = accountService;
    }

    @Override
    public void processOperation() {
        System.out.println("Enter account id:");
        int accountId = Integer.parseInt(scanner.nextLine());

        System.out.println("Enter amount to deposit:");
        int amountToDeposit = Integer.parseInt(scanner.nextLine());

        // Validation (account exists, amount is valid) is done inside the service
        accountService.depositAccount(accountId, amountToDeposit);
        System.out.printf("Successfully deposited amount %s to account id=%s%n",
                amountToDeposit,
                accountId);
    }

    @Override
    public ConsoleOperationType getOperationType() {
        return ConsoleOperationType.ACCOUNT_DEPOSIT;
    }
}
