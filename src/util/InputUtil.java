package util;

import java.util.Scanner;

public class InputUtil {
    private static final Scanner scanner = new Scanner(System.in);

    public static int readInt() {
        int value = scanner.nextInt();
        scanner.nextLine(); // ⭐ clear buffer
        return value;
    }

    public static double readDouble() {
        double value = scanner.nextDouble();
        scanner.nextLine(); // ⭐ clear buffer
        return value;
    }

    public static String readString() {
        return scanner.nextLine().trim();
    }
}
