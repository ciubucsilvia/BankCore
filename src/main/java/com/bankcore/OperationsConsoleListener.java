package com.bankcore;

import com.bankcore.operations.ConsoleOperationType;
import com.bankcore.operations.OperationCommandProcessor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

/**
 * Reads commands from the console and delegates each one to the
 * matching OperationCommandProcessor.
 */
@Component
public class OperationsConsoleListener {
    // Maps each operation type to the processor that handles it
    private final Map<ConsoleOperationType, OperationCommandProcessor> processorMap;

    // Reads user input from the console
    private final Scanner scanner;

    public OperationsConsoleListener(Scanner scanner,
                                     List<OperationCommandProcessor> processorList) {
        this.scanner = scanner;
        // Spring injects all processor beans; index them by the operation they handle
        // (note: Collectors.toMap throws if two processors share the same type)
        this.processorMap = processorList
                .stream()
                .collect(
                        Collectors.toMap(
                                OperationCommandProcessor::getOperationType,
                                processor -> processor
                        )
                );
        ;
    }

    /**
     * Main loop: show the menu, read an operation and execute it,
     * until the thread is interrupted.
     */
    public void listenUpdates() {
        while (!Thread.currentThread().isInterrupted()) {
            mainMenu();

            ConsoleOperationType operationType = listenNextOperation();

            // null means the thread was interrupted while waiting for input
            if (operationType == null) {
                return;
            }

            processNextOperation(operationType);
        }
    }

    /**
     * Reads lines from the console until a valid operation name is entered.
     * Returns null if the thread is interrupted.
     */
    private ConsoleOperationType listenNextOperation() {
        while (!Thread.currentThread().isInterrupted()) {
            var operation = scanner.nextLine();

            try {
                // The input must exactly match an enum constant name
                return ConsoleOperationType.valueOf(operation);
            } catch (IllegalArgumentException e) {
                System.out.println("No such command found");
            }
        }
        return null;
    }

    /**
     * Executes the given operation. Any error is caught and printed
     * so that one failed command does not stop the console loop.
     */
    private void processNextOperation(ConsoleOperationType operation) {
        try {
            // Find the processor responsible for this operation and run it
            var processor = processorMap.get(operation);
            processor.processOperation();
            
        } catch (Exception e) {
            System.out.printf("Error executing command %s: error=%s%n",
                    operation,
                    e.getMessage());
        }

        // Empty line to visually separate operations in the console
        System.out.println();
    }

    /**
     * Prints the main menu with all available operations.
     */
    public void mainMenu() {
        System.out.println("Please enter one of operation type:");
        printAllAvailableOperations();

        System.out.println();
    }

    // Prints every operation type that has a registered processor
    private void printAllAvailableOperations() {
        processorMap.keySet()
                .forEach(System.out::println);
    }

    /** Called when the listener thread starts. */
    public void start() {
        System.out.println("Console listener started");
    }

    /** Called when the application is shutting down. */
    public void endListen() {
        System.out.println("Console listener end listen");
    }

}
