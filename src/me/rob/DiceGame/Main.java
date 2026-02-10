package me.rob.DiceGame;

import me.rob.DiceGame.engine.Game;
import me.rob.DiceGame.engine.GameMode;

/**
 * Entry point
 */
public final class Main {

    private static Long seed = null;

    private static GameMode mode = GameMode.CLASSIC;

    public static void main(String[] args) {

        parseArguments(args);

        new Game(mode, seed).start();
    }

    /**
     * Fetch arguments (if any)
     * @param args passed by command line
     */
    private static void parseArguments(String[] args) {

        for (int i = 0; i < args.length; i++) {

            if (args[i].equals("--seed") && i + 1 < args.length) {
                parseSeed(args[i + 1]);
                i++;
            }

            if (args[i].equals("--mode") && i + 1 < args.length) {
                parseGameMode(args[i + 1]);
                i++;
            }
        }
    }

    /**
     * Fetch the seed (if present)
     * @param arg passed by command line
     */
    private static void parseSeed(String arg) {

        try {

            seed = Long.parseLong(arg);

            System.out.println("Seed found: " + seed);

        } catch (NumberFormatException e) {

            System.err.println("Seed is not valid.");
        }
    }

    /**
     * Fetch the game mode (if present)
     * @param arg passed by command line
     */
    private static void parseGameMode(String arg) {

        if (arg.equals("extended")) mode = GameMode.EXTENDED;

        else if (arg.equals("classic")) mode = GameMode.CLASSIC;

        else System.out.println("Invalid mode found: " + arg + ". Starting the game in Classic mode.");
    }
}
