package com.bankcore.operations.processors;

import com.bankcore.account.AccountService;
import com.bankcore.operations.ConsoleOperationType;
import com.bankcore.operations.OperationCommandProcessor;
import org.springframework.stereotype.Component;

import java.util.Scanner;
/**
 * Handles the ACCOUNT_WITHDRAW console operation.
 */
@Component
public class WithdrawAccountProcessor implements OperationCommandProcessor {
    private final Scanner scanner;
    private final AccountService accountService;

    public WithdrawAccountProcessor(Scanner scanner, AccountService accountService) {
        this.scanner = scanner;
        this.accountService = accountService;
    }

    @Override
    public void processOperation()  {
        System.out.println("Enter account id:");
        int accountId = Integer.parseInt(scanner.nextLine());

        System.out.println("Enter amount to withdraw:");
        int amountToWithdraw = Integer.parseInt(scanner.nextLine());

        // Fails if the account does not exist, the amount is invalid or the balance is too low
        accountService.withdrawFromAccount(accountId, amountToWithdraw);
        System.out.printf("Successfully withdrawn amount %s from account id=%s%n",
                amountToWithdraw,
                accountId);
    }

    @Override
    public ConsoleOperationType getOperationType() {
        return ConsoleOperationType.ACCOUNT_WITHDRAW;
    }
}
