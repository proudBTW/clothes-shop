package ua.edu.sumdu.j2se.clothes;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Driver class with the console menu.
 */
public class Main {
    private static final ArrayList<Clothes> ITEMS = new ArrayList<Clothes>();

    /**
     * Program entry point.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in,
                System.console() == null ? "UTF-8" : System.console().charset().name());
        ConsoleInput input = new ConsoleInput(scanner);
        printHeader();
        try {
            runMenu(input);
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Prints information about the program.
     */
    private static void printHeader() {
        System.out.println("Практична робота №7. Варіант 1");
        System.out.println("Виконавець: Полонський А. В., КНдн-41");
    }

    /**
     * Shows the menu until the user chooses exit.
     */
    private static void runMenu(ConsoleInput input) {
        while (true) {
            System.out.println("\n1. Створити одяг (Clothes)");
            System.out.println("2. Створити штани (Pants)");
            System.out.println("3. Створити сорочку (Shirts)");
            System.out.println("4. Вивести інформацію про всі об'єкти");
            System.out.println("0. Завершити роботу");
            int choice = input.readInt("Ваш вибір: ", 0, 4);
            if (choice == 0) {
                System.out.println("Роботу завершено.");
                return;
            }
            if (choice == 4) {
                printAll();
            } else {
                createObject(input, choice);
            }
        }
    }

    /**
     * Reads the data of a new object of the chosen type and adds it to the list.
     */
    private static void createObject(ConsoleInput input, int type) {
        String name = input.readText("Назва: ");
        Size size = input.readSize("Розмір (XS-XXL): ");
        double price = input.readPrice("Ціна: ");
        String color = input.readText("Колір: ");
        Clothes item;
        if (type == 2) {
            int length = input.readInt("Довжина, см (20-150): ", 20, 150);
            item = new Pants(name, size, price, color, length);
        } else if (type == 3) {
            int sleeve = input.readInt("Рукав (1 - короткий, 2 - довгий): ", 1, 2);
            item = new Shirts(name, size, price, color, sleeve == 1 ? Sleeve.SHORT : Sleeve.LONG);
        } else {
            item = new Clothes(name, size, price, color);
        }
        ITEMS.add(item);
        System.out.println("Додано: " + item);
    }

    /**
     * Prints all objects through references of the base type.
     */
    private static void printAll() {
        if (ITEMS.isEmpty()) {
            System.out.println("Список порожній.");
        }
        for (Clothes item : ITEMS) {
            System.out.println(item);
        }
    }
}
