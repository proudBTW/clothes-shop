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
        System.out.println("Практична робота №8. Варіант 1");
        System.out.println("Виконавець: Полонський А. В., КНдн-41");
    }

    /**
     * Shows the main menu until the user chooses exit.
     */
    private static void runMenu(ConsoleInput input) {
        while (true) {
            System.out.println("\n1. Створити новий об'єкт");
            System.out.println("2. Вивести інформацію про всі об'єкти");
            System.out.println("0. Завершити роботу");
            int choice = input.readInt("Ваш вибір: ", 0, 2);
            if (choice == 0) {
                System.out.println("Роботу завершено.");
                return;
            }
            if (choice == 1) {
                createObject(input);
            } else {
                printAll();
            }
        }
    }

    /**
     * Asks for the type and data of a new object and adds it to the list.
     */
    private static void createObject(ConsoleInput input) {
        System.out.println("Тип: 1 - Clothes, 2 - Pants, 3 - Shirts, 4 - Jeans, 5 - TShirt, 0 - назад");
        int type = input.readInt("Ваш вибір: ", 0, 5);
        if (type == 0) {
            return;
        }
        String name = input.readText("Назва: ");
        Size size = input.readSize("Розмір (XS-XXL): ");
        double price = input.readPrice("Ціна: ");
        String color = input.readText("Колір: ");
        Clothes item;
        switch (type) {
            case 2:
                item = new Pants(name, size, price, color, readLength(input));
                break;
            case 3:
                item = new Shirts(name, size, price, color, readSleeve(input));
                break;
            case 4:
                int length = readLength(input);
                int fit = input.readInt("Крій (1 - SLIM, 2 - REGULAR, 3 - LOOSE): ", 1, 3);
                item = new Jeans(name, size, price, color, length, Fit.values()[fit - 1]);
                break;
            case 5:
                Sleeve sleeve = readSleeve(input);
                boolean printed = input.readInt("Принт (1 - є, 0 - немає): ", 0, 1) == 1;
                item = new TShirt(name, size, price, color, sleeve, printed);
                break;
            default:
                item = new Clothes(name, size, price, color);
                break;
        }
        ITEMS.add(item);
        System.out.println("Додано: " + item);
    }

    /**
     * Reads the length of pants.
     */
    private static int readLength(ConsoleInput input) {
        return input.readInt("Довжина, см (20-150): ", 20, 150);
    }

    /**
     * Reads the sleeve type.
     */
    private static Sleeve readSleeve(ConsoleInput input) {
        int sleeve = input.readInt("Рукав (1 - короткий, 2 - довгий): ", 1, 2);
        return sleeve == 1 ? Sleeve.SHORT : Sleeve.LONG;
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
