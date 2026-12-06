package com.bankcore.user;

import com.bankcore.account.Account;
import com.bankcore.account.AccountService;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * Service responsible for creating and finding users.
 * Users are stored in memory (no database).
 */
@Service
public class UserService {
    // In-memory storage of users: user id -> user
    private final Map<Integer, User> userMap;

    // Logins that are already in use (used to guarantee unique logins)
    private final Set<String> takenLogins;
    // Simple auto-increment counter used to generate unique user ids
    private int idCounter;
    // Used to create the first account for every new user
    private final AccountService accountService;

    public UserService(AccountService accountService) {
        this.userMap = new HashMap<>();
        this.takenLogins = new HashSet<>();
        this.accountService = accountService;
        this.idCounter = 0;
    }

    /**
     * Creates a new user with the given login and automatically opens
     * one default account for them.
     *
     * @throws IllegalArgumentException if the login is already taken
     */
    public User createUser(String login) {
        // Check that no other user already uses this login
        if(takenLogins.contains(login)) {
            throw new IllegalArgumentException("User already exists with login=%s\n"
                    .formatted(login));
        }

        takenLogins.add(login);

        // Generate the next unique id and create the user with an empty account list
        idCounter++;
        User user = new User(idCounter, login, new ArrayList<>());

        // Every new user starts with one account
        Account newAccount = accountService.createAccount(user);
        user.getAccountList().add(newAccount);

        userMap.put(idCounter, user);

        return user;
    }

    /**
     * Looks up a user by id.
     * Returns an empty Optional if no such user exists.
     */
    public Optional<User> findUserById(int id) {
        return Optional.ofNullable(userMap.get(id));
    }

    /**
     * Returns all registered users.
     */
    public List<User> getAllUsers() {
        return userMap.values().stream().toList();
    }
}
