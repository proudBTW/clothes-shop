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
        System.out.print("Кількість елементів: ");
        int count = Integer.parseInt(scanner.nextLine().trim());
        Clothes[] items = new Clothes[count];
        for (int i = 0; i < items.length; i++) {
            System.out.println("Елемент " + (i + 1));
            System.out.print("Назва: ");
            String name = scanner.nextLine();
            System.out.print("Розмір: ");
            String size = scanner.nextLine();
            System.out.print("Ціна: ");
            double price = Double.parseDouble(scanner.nextLine().trim());
            items[i] = new Clothes(name, size, price);
        }
        for (Clothes item : items) {
            System.out.println(item);
        }
    }
}
