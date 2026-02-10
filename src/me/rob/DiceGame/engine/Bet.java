package me.rob.DiceGame.engine;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Contains the bet data
 * @param type type of the bet (Single, Triple, ecc.)
 * @param wager money wagered by the player
 * @param prediction number expected by the player
 */
public record Bet(String type, BigDecimal wager, int prediction) {

    /**
     * Multipliers for the Single bet
     */
    private static final int[] SINGLE_MULTIPLIERS = {-1, 1, 2, 10};

    /**
     * @param dice current game dice
     * @return the payout (can be positive or negative)
     */
    public BigDecimal calculatePayout(Dice dice) {

        int guesses = (prediction != 0) ? dice.getGuesses(prediction) : 0;

        BigDecimal result = switch (type.toLowerCase()) {

            case "s" -> wager.multiply(new BigDecimal(SINGLE_MULTIPLIERS[guesses]));

            case "t" -> (guesses == 3) ? wager.multiply(new BigDecimal(30)) : wager.negate();

            case "b" -> (dice.isBig()) ? wager : wager.negate();

            case "m" -> (dice.isSmall()) ? wager : wager.negate();

            case "f" -> (dice.isField()) ? wager : wager.negate();

            default -> BigDecimal.ZERO;
        };

        return result.setScale(2, RoundingMode.HALF_UP);
    }
}