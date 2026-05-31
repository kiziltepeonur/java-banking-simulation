package util;

import java.util.Scanner;

public class InputUtil {

    // Tek Scanner instance
    private static final Scanner scanner = new Scanner(System.in);

    // String input
    public static String getString(String msg) {
        System.out.print(msg);
        return scanner.nextLine();
    }

    // double input hatalı girişte tekrar dener
    public static double getDouble(String msg) {
        while (true) {
            try {
                System.out.print(msg);

                return Double.parseDouble(
                        scanner.nextLine().replace(",", ".")
                );

            } catch (NumberFormatException e) {
                System.out.println("Geçerli sayı giriniz.");
            }
        }
    }

    // int input hatalı girişte tekrar dener
    public static int getInt(String msg) {
        while (true) {
            try {
                System.out.print(msg);

                return Integer.parseInt(scanner.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("Geçerli tam sayı giriniz.");
            }
        }
    }
}