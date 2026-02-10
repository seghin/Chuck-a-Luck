package me.rob.DiceGame.engine;

import me.rob.DiceGame.utils.Input;
import me.rob.DiceGame.utils.Output;
import me.rob.DiceGame.utils.Resources;

import java.math.BigDecimal;

/**
 * Main orchestrator for the Chuck-a-Luck game.
 */
public final class Game {

    private final GameState state;

    private final Dice dice;

    /**
     * @param mode game mode
     * @param seed seed for controlled generation
     */
    public Game(GameMode mode, Long seed) {
        this.state = new GameState(mode);
        this.dice = (mode == GameMode.EXTENDED) ? new DiceExtended(3, seed) : new Dice(3, seed);
    }

    /**
     * Starts the game
     */
    public void start() {

        String[] options = {"s", "t", "b", "m", "f", "q"};

        String choice;

        int prediction = 0;

        BigDecimal wager, payout;

        Bet currentBet;

        if (Input.getConfirm("Do you want to read the rules?")) {

            System.out.println(Resources.getRules(state.mode));

            Input.getString("Press enter to continue.");
        }

        while (true) {

            Output.typewriteln(state, 50);

            choice = Input.getOption("Bet on (S)ingle or (T)riple or (B)ig or s(M)all or (F)ield or (Q)uit to leave the game?", options);

            if (choice.equalsIgnoreCase("q")) break;

            wager = Input.getPositiveBigDecimal("How much do you want to bet?");

            if (choice.equalsIgnoreCase("s") || choice.equalsIgnoreCase("t"))
                prediction = Input.getIntInRange("What number do you bet on? (1-6)", 1, 6);

            currentBet = new Bet(choice, wager, prediction);

            dice.roll();

            Output.typewriteln(dice, 50);

            payout = currentBet.calculatePayout(dice);

            Output.typewriteln((payout.compareTo(BigDecimal.ZERO) <= 0) ? "Sorry! You lost." : "You win! Payout: €" + payout, 50);

            state.update(payout);
        }
    }

    /**
     * State of the game
     */
    private static final class GameState {

        private final GameMode mode;

        private final Player player = new Player();

        private int round = 1;

        public GameState(GameMode mode) { this.mode = mode; }

        /**
         * Updates the state
         * @param amount amount to add at the player (can be positive or negative)
         */
        public void update(BigDecimal amount) {
            player.updateBalance(amount);
            round++;
        }

        @Override
        public String toString() { return player + " " + mode.toString() + " MODE: Round " + round; }
    }
}