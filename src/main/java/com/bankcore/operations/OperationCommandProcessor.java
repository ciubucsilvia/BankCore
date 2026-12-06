package com.bankcore.operations;

/**
 * Contract for a console command handler.
 * Each implementation handles exactly one ConsoleOperationType.
 */
public interface OperationCommandProcessor {
    /**
     * Executes the operation: reads input from the console,
     * calls the services and prints the result
     */
    //
    void processOperation();

    // Returns the operation type this processor is responsible for
    ConsoleOperationType getOperationType();
}
