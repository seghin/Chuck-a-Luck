package me.rob.DiceGame.engine;

/**
 * Classic dice variant {@link Dice} with an extra face that acts as a wild card
 */
public final class DiceExtended extends Dice {

    /**
     * Wild card count
     */
    private int specialCount;

    /**
     * @param seed seed for controlled generation
     */
    public DiceExtended(int n, Long seed) { super(n, seed); }

    /**
     * Generates n random numbers from 1 to 7.
     * If the number is equal to 7, specialCount is incremented by 1
     */
    @Override
    public void roll() {

        specialCount = 0;

        for (int i = 0; i < lastRoll.length; i++) {
            lastRoll[i] = random.nextInt(7) + 1;
            if (lastRoll[i] == 7) specialCount++;
        }
    }

    /**
     * @return sum of all dice excluding the wild card
     */
    @Override
    public int getSum() {

        int sum = 0;

        for (int num : lastRoll)
            if (num != 7)
                sum += num;

        return sum;
    }

    /**
     * @param prediction number expected by the player
     * @return number of dice guessed correctly (wild card can be any number)
     */
    @Override
    public int getGuesses(int prediction) {

        int guesses = 0;

        for (var num : lastRoll)
            if (prediction == num || num == 7)
                guesses += 1;

        return guesses;
    }

    /**
     * The wild card is used as the highest value possible
     * @return true if the sum is higher than 10
     */
    @Override
    public boolean isBig() {

        if (specialCount == 0) return super.isBig();

        return (getSum() + specialCount * 6) > 10;
    }

    /**
     * The wild card is used as the lowest value possible
     * @return true if the sum is lower than 11
     */
    @Override
    public boolean isSmall() {

        if (specialCount == 0) return super.isSmall();

        return (getSum() + specialCount) < 11;
    }

    /**
     * @return true if there is at least one wild card or if the sum is lower than 8 or higher than 12
     */
    @Override
    public boolean isField() { return (specialCount == 0) ? super.isField() : true; }

    @Override
    public String toString() {

        var str = new StringBuilder("Roll: [");

        for (int i = 0; i < lastRoll.length; i++) {

            str.append(lastRoll[i] == 7 ? "#" : lastRoll[i]);

            if (i < lastRoll.length - 1) str.append(", ");
        }

        return str.append("]").toString();
    }
}
