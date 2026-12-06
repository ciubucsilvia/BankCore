package com.bankcore.operations.processors;

import com.bankcore.operations.ConsoleOperationType;
import com.bankcore.operations.OperationCommandProcessor;
import com.bankcore.user.User;
import com.bankcore.user.UserService;
import org.springframework.stereotype.Component;

import java.util.List;
/**
 * Handles the SHOW_ALL_USERS console operation:
 * prints every registered user together with their accounts.
 * Needs no user input, so it does not use a Scanner.
 */
@Component
public class ShowAllUsersProcessor implements OperationCommandProcessor {

    private final UserService userService;

    public ShowAllUsersProcessor(UserService userService) {
        this.userService = userService;
    }

    @Override
    public void processOperation() {
        List<User> users = userService.getAllUsers();

        System.out.println("List of all users:");
        // Uses User.toString() to print each user
        users.forEach(System.out::println);
    }

    @Override
    public ConsoleOperationType getOperationType() {
        return ConsoleOperationType.SHOW_ALL_USERS;
    }
}
