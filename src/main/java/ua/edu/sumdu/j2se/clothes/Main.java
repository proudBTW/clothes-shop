package ua.edu.sumdu.j2se.clothes;

import java.util.Arrays;
import java.util.Scanner;

/**
 * Driver class with the console menu.
 */
public class Main {
    private static Clothes[] items = new Clothes[0];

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
        System.out.println("Практична робота №6. Варіант 1");
        System.out.println("Виконавець: Полонський А. В., КНдн-41");
    }

    /**
     * Shows the menu until the user chooses exit.
     */
    private static void runMenu(ConsoleInput input) {
        while (true) {
            System.out.println("\n1. Створити новий об'єкт");
            System.out.println("2. Вивести інформацію про всі об'єкти");
            System.out.println("3. Скопіювати об'єкт");
            System.out.println("0. Завершити роботу");
            int choice = input.readInt("Ваш вибір: ", 0, 3);
            switch (choice) {
                case 1:
                    createObject(input);
                    break;
                case 2:
                    printAll();
                    break;
                case 3:
                    copyObject(input);
                    break;
                default:
                    System.out.println("Роботу завершено.");
                    return;
            }
        }
    }

    /**
     * Reads the data of a new object and adds it to the array.
     */
    private static void createObject(ConsoleInput input) {
        String name = input.readText("Назва: ");
        Size size = input.readSize("Розмір (XS-XXL): ");
        double price = input.readPrice("Ціна: ");
        String color = input.readText("Колір: ");
        String brand = input.readText("Виробник: ");
        String country = input.readText("Країна виробника: ");
        try {
            Clothes item = new Clothes(name, size, price, color,
                    new Manufacturer(brand, country));
            items = Arrays.copyOf(items, items.length + 1);
            items[items.length - 1] = item;
            System.out.println("Додано: " + item);
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    /**
     * Adds a copy of the chosen object.
     */
    private static void copyObject(ConsoleInput input) {
        if (items.length == 0) {
            System.out.println("Список порожній.");
            return;
        }
        int number = input.readInt("Номер об'єкта: ", 1, items.length);
        Clothes copy = new Clothes(items[number - 1]);
        items = Arrays.copyOf(items, items.length + 1);
        items[items.length - 1] = copy;
        System.out.println("Додано копію: " + copy);
    }

    /**
     * Prints all objects.
     */
    private static void printAll() {
        if (items.length == 0) {
            System.out.println("Список порожній.");
        }
        for (Clothes item : items) {
            System.out.println(item);
        }
        System.out.println("Створено об'єктів: " + Clothes.getCount());
    }
}
