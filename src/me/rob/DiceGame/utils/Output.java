package me.rob.DiceGame.utils;

/**
 * Utility class for text output
 */
public final class Output {

    /**
     * Dialogue-style print
     * @param obj any object
     * @param delay delay (in ms) between characters
     */
    public static void typewrite(Object obj, int delay) {

        String msg = String.valueOf(obj);

        if (delay <= 0) {
            System.out.println(msg);
            return;
        }

        for (int i = 0; i < msg.length(); i++) {

            System.out.print(msg.charAt(i));
            System.out.flush();

            try { Thread.sleep(delay); } catch (InterruptedException e) { throw new RuntimeException(e); }
        }
    }

    /**
     * Dialogue-style print with end line
     * @param obj any object
     * @param delay delay (in ms) between characters
     */
    public static void typewriteln(Object obj, int delay) {

        typewrite(obj, delay);

        System.out.println();
    }
}
