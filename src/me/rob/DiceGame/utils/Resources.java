package me.rob.DiceGame.utils;

import me.rob.DiceGame.engine.GameMode;

import java.io.InputStream;
import java.util.Scanner;

/**
 * Utility class for managing project resources.
 */
public final class Resources {

    /**
     * Reads a file in the resources folder
     * @param filename a filename in the resources folder
     * @return the file content as a string or a status message
     */
    public static String readFile(String filename) {

        try (InputStream file = Resources.class.getResourceAsStream("/" + filename)) {

            if (file == null) return "File " + filename + " not found.";

            try (var scanner = new Scanner(file)) {
                return scanner.useDelimiter("\\\\A").hasNext() ? scanner.next() : "";
            }

        } catch (Exception e) { return "File can't be read."; }
    }

    /**
     * @param mode the current GameMode
     * @return the content of the rules as a string
     */
    public static String getRules(GameMode mode) {
        return readFile("rules/" + mode.toString().toLowerCase() + ".txt");
    }
}
