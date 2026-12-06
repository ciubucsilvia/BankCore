package com.bankcore;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

/**
 * Starts the console listener in a separate thread when the Spring context
 * is initialized, and stops it when the context is destroyed.
 * A separate thread is needed so the console input loop does not block
 * the application startup.
 */
@Component
public class ConsoleListenerStarter {
    private final OperationsConsoleListener consoleListener;
    // Background thread that runs the console input loop
    private Thread consoleListenerThread;

    public ConsoleListenerStarter(OperationsConsoleListener operationsConsoleListener) {
        this.consoleListener = operationsConsoleListener;
    }

    // Called by Spring after the bean is created and dependencies are injected
    @PostConstruct
    public void postConstruct() {
        consoleListenerThread = new Thread(() -> {
            consoleListener.start();
            consoleListener.listenUpdates();
        });
        consoleListenerThread.start();
    }

    // Called by Spring before the bean is destroyed (application shutdown)
    @PreDestroy
    public void preDestroy() {
        // Ask the listener thread to stop, then print the shutdown message
        consoleListenerThread.interrupt();
        consoleListener.endListen();
    }
}
