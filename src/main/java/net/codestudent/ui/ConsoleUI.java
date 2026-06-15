package net.codestudent.ui;

import java.util.Scanner;

/**
 * Весь низкоуровневый ввод/вывод.
 *
 * Если в будущем захочешь добавить GUI — заменишь только этот класс
 * (или создашь интерфейс IGameUI и реализуешь ConsoleUI + JavaFxUI).
 */
public class ConsoleUI {

    private static final Scanner SCANNER = new Scanner(System.in);

    // ─── Чтение ────────────────────────────────────────────────────────────────

    public static int readInt() {
        return Integer.parseInt(SCANNER.next());
    }

    public static String readString() {
        return SCANNER.next();
    }

    /**
     * Читает выбор от 1 до maxChoices.
     * Повторяет запрос при неверном вводе.
     */
    public static int readChoice(String prompt, int maxChoices) {
        int input;
        do {
            System.out.print(prompt);
            try {
                input = readInt();
            } catch (Exception e) {
                input = -1;
                System.out.println("Пожалуйста, введите целое число!");
            }
        } while (input < 1 || input > maxChoices);
        return input;
    }

    public static void waitForInput() {
        System.out.println("\nВведите что-нибудь, чтобы продолжить...");
        SCANNER.next();
    }

    // ─── Форматирование ────────────────────────────────────────────────────────

    public static void clearScreen() {
        for (int i = 0; i < 100; i++) System.out.println();
    }

    public static void printSeparator(int length) {
        System.out.println("-".repeat(length));
    }

    public static void printHeading(String title) {
        printSeparator(30);
        System.out.println(title);
        printSeparator(30);
    }

    public static void println(String text) {
        System.out.println(text);
    }

    public static void println() {
        System.out.println();
    }
}
