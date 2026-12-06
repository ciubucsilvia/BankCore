package com.bankcore.operations;

/**
 * All operations the user can enter in the console.
 * The user must type the constant name exactly as written here.
 */
public enum ConsoleOperationType {
    //    Creating a new user
    USER_CREATE,
    //    Displaying the list of all users.
    SHOW_ALL_USERS,
    //    Creating a new account for the user.
    ACCOUNT_CREATE,
    //    Account closure.
    ACCOUNT_CLOSE,
    //    Top up the account.
    ACCOUNT_DEPOSIT,
    //    Transfer of funds between accounts.
    ACCOUNT_TRANSFER,
    //    Withdrawal of funds from the account.
    ACCOUNT_WITHDRAW
}
