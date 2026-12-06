package com.bankcore.account;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

/**
 * Holds account-related configuration loaded from application.properties.
 */
@Component
@PropertySource("classpath:application.properties")
public class AccountProperties {
    // Initial balance of every newly created account
    private final int defaultAccountAmount;
    // Commission rate for transfers to other users (e.g. 0.02 = 2%)
    private final double transferCommission;

    public AccountProperties(
            @Value("${account.default-amount}") int defaultAmount,
            @Value("${account.transfer-commission}") double transferCommission
    ) {
        this.defaultAccountAmount = defaultAmount;
        this.transferCommission = transferCommission;
    }

    /** @return the initial balance for new accounts */
    public int getDefaultAccountAmount() {
        return defaultAccountAmount;
    }

    /** @return the transfer commission rate as a fraction (0.02 = 2%) */
    public double getTransferCommission() {
        return transferCommission;
    }
}
