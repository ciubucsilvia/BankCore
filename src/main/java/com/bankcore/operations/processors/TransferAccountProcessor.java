package com.bankcore.operations.processors;

import com.bankcore.account.AccountService;
import com.bankcore.operations.ConsoleOperationType;
import com.bankcore.operations.OperationCommandProcessor;
import org.springframework.stereotype.Component;

import java.util.Scanner;
/**
 * Handles the ACCOUNT_TRANSFER console operation.
 * A commission is applied when the accounts belong to different users
 * (see AccountService.transfer).
 */
@Component
public class TransferAccountProcessor implements OperationCommandProcessor {

    private final Scanner scanner;
    private final AccountService accountService;

    public TransferAccountProcessor(Scanner scanner, AccountService accountService) {
        this.scanner = scanner;
        this.accountService = accountService;
    }


    @Override
    public void processOperation()  {
        System.out.println("Enter source account id:");
        int fromAccountId = Integer.parseInt(scanner.nextLine());

        System.out.println("Enter destination account id:");
        int toAccountId = Integer.parseInt(scanner.nextLine());

        System.out.println("Enter amount to transfer:");
        int amountToTransfer = Integer.parseInt(scanner.nextLine());

        // Validation and commission calculation are handled by the service
        accountService.transfer(fromAccountId, toAccountId, amountToTransfer);

        System.out.printf("Successfully transferred %s from account id=%s " +
                "to account id=%s%n", amountToTransfer, fromAccountId, toAccountId);
    }

    @Override
    public ConsoleOperationType getOperationType() {
        return ConsoleOperationType.ACCOUNT_TRANSFER;
    }
}
