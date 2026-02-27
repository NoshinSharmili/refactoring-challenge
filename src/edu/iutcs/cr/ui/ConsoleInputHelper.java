package edu.iutcs.cr.ui;

import java.util.Scanner;

public final class ConsoleInputHelper {
    private static final Scanner SCANNER = new Scanner(System.in);

    private ConsoleInputHelper() {
    }

    public static int readIntInRange(String prompt, int min, int max, String invalidMessage) {
        while (true) {
            System.out.print(prompt);
            String rawInput = SCANNER.nextLine();

            try {
                int parsedValue = Integer.parseInt(rawInput.trim());
                if (parsedValue >= min && parsedValue <= max) {
                    return parsedValue;
                }
            } catch (NumberFormatException ignored) {
            }

            System.out.println(invalidMessage);
        }
    }

    public static double readDouble(String prompt, String invalidMessage) {
        while (true) {
            System.out.print(prompt);
            String rawInput = SCANNER.nextLine();

            try {
                return Double.parseDouble(rawInput.trim());
            } catch (NumberFormatException ignored) {
                System.out.println(invalidMessage);
            }
        }
    }

    public static boolean readBoolean(String prompt, String invalidMessage) {
        while (true) {
            System.out.print(prompt);
            String rawInput = SCANNER.nextLine().trim().toLowerCase();

            if ("true".equals(rawInput)) {
                return true;
            }

            if ("false".equals(rawInput)) {
                return false;
            }

            System.out.println(invalidMessage);
        }
    }

    public static String readNonBlank(String prompt, String invalidMessage) {
        while (true) {
            System.out.print(prompt);
            String value = SCANNER.nextLine();

            if (value != null && !value.isBlank()) {
                return value;
            }

            System.out.println(invalidMessage);
        }
    }

    public static void waitForMainMenu() {
        readIntInRange("\n\nEnter 0 to view main menu: ", 0, 0, "Please enter 0 to continue.");
    }
}
