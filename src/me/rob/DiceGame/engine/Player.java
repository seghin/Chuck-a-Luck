package me.rob.DiceGame.engine;

import java.math.BigDecimal;

/**
 * Represents the player and manages their financial state.
 */
public final class Player {

    /**
     * Current player balance
     */
    private BigDecimal balance = BigDecimal.ZERO;

    /**
     * @param amount amount to add (can be positive or negative)
     */
    public void updateBalance(BigDecimal amount) { balance = balance.add(amount); }

    @Override
    public String toString() { return String.format("(€%.2f)", balance); }
}
