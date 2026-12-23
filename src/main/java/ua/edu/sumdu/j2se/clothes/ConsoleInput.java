package ua.edu.sumdu.j2se.clothes;

import java.util.Scanner;

/**
 * Reading of checked values from the keyboard.
 */
public class ConsoleInput {
    private final Scanner scanner;

    /**
     * Creates the reader.
     *
     * @param scanner source of lines
     */
    public ConsoleInput(Scanner scanner) {
        this.scanner = scanner;
    }

    /**
     * Reads one line.
     *
     * @param prompt question to the user
     * @return the line without outer spaces
     * @throws IllegalStateException if the input is closed
     */
    public String readLine(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            throw new IllegalStateException("Введення завершено.");
        }
        return scanner.nextLine().trim();
    }

    /**
     * Reads a non-empty text without the ';' symbol.
     *
     * @param prompt question to the user
     * @return the text
     */
    public String readText(String prompt) {
        while (true) {
            String line = readLine(prompt);
            if (!line.isEmpty() && line.indexOf(';') < 0) {
                return line;
            }
            System.out.println("Помилка: введіть непорожній рядок без символу ';'.");
        }
    }

    /**
     * Reads an integer in the given range.
     *
     * @param prompt question to the user
     * @param min    minimal value
     * @param max    maximal value
     * @return the number
     */
    public int readInt(String prompt, int min, int max) {
        while (true) {
            String line = readLine(prompt);
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Помилка: число має бути від " + min + " до " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Помилка: потрібно ввести ціле число.");
            }
        }
    }

    /**
     * Reads a clothing size.
     *
     * @param prompt question to the user
     * @return the size
     */
    public Size readSize(String prompt) {
        while (true) {
            String line = readLine(prompt).toUpperCase();
            try {
                return Size.valueOf(line);
            } catch (IllegalArgumentException e) {
                System.out.println("Помилка: доступні розміри XS, S, M, L, XL, XXL.");
            }
        }
    }

    /**
     * Reads a price.
     *
     * @param prompt question to the user
     * @return positive number not bigger than the maximal price
     */
    public double readPrice(String prompt) {
        while (true) {
            String line = readLine(prompt).replace(',', '.');
            try {
                double value = Double.parseDouble(line);
                if (value > 0 && value <= Clothes.MAX_PRICE) {
                    return value;
                }
                System.out.println("Помилка: ціна має бути більшою за 0 і не більшою за 1000000.");
            } catch (NumberFormatException e) {
                System.out.println("Помилка: потрібно ввести число.");
            }
        }
    }
}
