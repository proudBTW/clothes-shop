package ua.edu.sumdu.j2se.clothes;

import java.util.Scanner;

/**
 * Driver class of the program.
 */
public class Main {
    /**
     * Program entry point.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in,
                System.console() == null ? "UTF-8" : System.console().charset().name());
        int count = (int) readPositive(scanner, "Кількість елементів (1-100): ", 100, true);
        if (count == 0) {
            return;
        }
        Clothes[] items = new Clothes[count];
        for (int i = 0; i < items.length; i++) {
            System.out.println("Елемент " + (i + 1));
            System.out.print("Назва: ");
            String name = scanner.nextLine();
            System.out.print("Розмір: ");
            String size = scanner.nextLine();
            double price = readPositive(scanner, "Ціна: ", 1_000_000, false);
            if (price == 0) {
                return;
            }
            System.out.print("Колір: ");
            String color = scanner.nextLine();
            items[i] = new Clothes(name, size, price, color);
        }
        for (Clothes item : items) {
            System.out.println(item);
        }
    }

    /**
     * Reads a positive number, repeating the question after wrong input.
     *
     * @return the number, or 0 if the input is closed
     */
    private static double readPositive(Scanner scanner, String prompt, double max, boolean whole) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                return 0;
            }
            String line = scanner.nextLine().trim().replace(',', '.');
            try {
                double value = whole ? Integer.parseInt(line) : Double.parseDouble(line);
                if (value > 0 && value <= max) {
                    return value;
                }
                System.out.println("Помилка: значення поза допустимими межами.");
            } catch (NumberFormatException e) {
                System.out.println("Помилка: потрібно ввести число.");
            }
        }
    }
}
