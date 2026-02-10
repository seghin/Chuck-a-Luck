package me.rob.DiceGame.engine;

import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;

/**
 * A classic dice with 6 faces
 */
public class Dice {

    protected final SecureRandom random;

    protected final int[] lastRoll;

    /**
     * @param n number of dice
     * @param seed seed for controlled generation
     */
    public Dice(int n, Long seed) {

        if (n < 1) throw new IllegalArgumentException("At least one dice is needed.");

        random = initSecureRandom(seed);

        lastRoll = new int[n];
    }

    /**
     * @param seed seed for controlled generation
     * @return the correct SecureRandom instance
     */
    private SecureRandom initSecureRandom(Long seed) {

        if (seed == null) return new SecureRandom();

        try {

            var random = SecureRandom.getInstance("SHA1PRNG"); // needed for the seed
            random.setSeed(seed);

            return random;

        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Generates n random numbers from 1 to 6
     */
    public void roll() {
        for (int i = 0; i < lastRoll.length; i++)
            lastRoll[i] = random.nextInt(6) + 1;
    }

    /**
     * @return sum of all dice
     */
    public int getSum() {

        int sum = 0;

        for (int num : lastRoll) sum += num;

        return sum;
    }

    /**
     * @param prediction number expected by the player
     * @return number of dice guessed correctly
     */
    public int getGuesses(int prediction) {

        int guesses = 0;

        for (var num : lastRoll)
            if (num == prediction)
                guesses++;

        return guesses;
    }

    /**
     * @return true if not all dice show the same value
     */
    public boolean isNotTriple() {

        if (lastRoll.length < 2) return true;

        return !Arrays.stream(lastRoll).allMatch(d -> d == lastRoll[0]);
    }

    /**
     * @return true if the sum is higher than 10
     */
    public boolean isBig() { return (isNotTriple() && getSum() > 10); }

    /**
     * @return true if the sum is lower than 11
     */
    public boolean isSmall() { return (isNotTriple() && getSum() < 11); }

    /**
     * @return true if the sum is lower than 8 or higher than 12
     */
    public boolean isField() {

        int sum = getSum();

        return (sum < 8 || sum > 12);
    }

    @Override
    public String toString() { return "Roll: " + Arrays.toString(lastRoll); }
}