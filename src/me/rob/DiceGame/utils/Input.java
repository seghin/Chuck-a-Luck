package me.rob.DiceGame.utils;

import java.math.BigDecimal;
import java.util.Scanner;

/**
 * Utility class for input validation
 */
public final class Input {

    private static final Scanner scanner = new Scanner(System.in);

    /**
     * @param msg message to print
     * @return string entered by the player
     */
    public static String getString(String msg) {

        Output.typewrite(msg + " ", 50);

        return scanner.nextLine();
    }

    /**
     * @param msg message to print
     * @param options available options
     * @return one of the options
     */
    public static String getOption(String msg, String[] options) {

        while (true) {

            String choice = getString(msg).trim();

            for (var option : options)
                if (choice.equalsIgnoreCase(option))
                    return option;

            Output.typewrite("Invalid choice. Try again.\n", 50);
        }
    }

    /**
     * Asks the user for confirmation (Yes/No)
     * @param msg message to print
     * @return true id the player answers 'y', false if answers 'n'
     */
    public static boolean getConfirm(String msg) {

        String choice = getOption(msg + " (Y/N)", new String[]{"y", "n"});

        return choice.equalsIgnoreCase("y");
    }

    /**
     * @param msg message to print
     * @return integer entered by the player (exclude user errors)
     */
    public static int getInt(String msg) {

        while (true) {

            try {

                return Integer.parseInt(getString(msg));

            } catch (NumberFormatException e) {

                Output.typewrite("Not a number. Try again.\n", 50);
            }
        }
    }

    /**
     * @param msg message to print
     * @return BigDecimal entered by the player (exclude user errors)
     */
    public static BigDecimal getBigDecimal(String msg) {

        String input;

        while (true) {

            try {

                input = getString(msg).replace(',', '.');

                return new BigDecimal(input);

            } catch (NumberFormatException e) {

                Output.typewrite("Insert a valid number.\n", 50);
            }
        }
    }

    /**
     * @param msg message to print
     * @return positive BigDecimal entered by the player (exclude user errors)
     */
    public static BigDecimal getPositiveBigDecimal(String msg) {

        BigDecimal num;

        while (true) {

            num = getBigDecimal(msg);

            if (num.compareTo(BigDecimal.ZERO) >= 0) return num;

            Output.typewrite("The value must be positive.\n", 50);
        }
    }

    /**
     * @param msg message to print
     * @param min the floor (included)
     * @param max the ceiling (included)
     * @return integer between min and max entered by the player
     */
    public static int getIntInRange(String msg, int min, int max) {

        int num;

        while (true) {

            num = getInt(msg);

            if (num >= min && num <= max) return num;

            System.out.println("The number is out of range.");
        }
    }
}
