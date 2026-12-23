package ua.edu.sumdu.j2se.clothes;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Driver class with the console menu.
 */
public class Main {
    private static final Path FILE = Path.of("input.txt");
    private static final Store STORE = new Store("Мій одяг");
    private static DatabaseManager database;

    /**
     * Program entry point.
     *
     * @param args path to the database configuration file
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in,
                System.console() == null ? "UTF-8" : System.console().charset().name());
        ConsoleInput input = new ConsoleInput(scanner);
        printHeader();
        connectDatabase(args);
        FileStorage storage = new FileStorage();
        if (!loadData(storage)) {
            return;
        }
        try {
            runMenu(input);
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
        saveData(storage);
    }

    /**
     * Reads the database configuration named in the first argument.
     */
    private static void connectDatabase(String[] args) {
        if (args.length == 0) {
            System.out.println("Не вказано файл конфігурації БД, записи в базу не виконуються.");
            return;
        }
        try {
            database = new DatabaseManager(Path.of(args[0]));
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Помилка конфігурації БД: " + e.getMessage());
        }
    }

    /**
     * Inserts a created object into the database.
     */
    private static void saveToDatabase(Clothes item) {
        if (database == null) {
            return;
        }
        try {
            database.insert(item);
            System.out.println("Запис додано в базу даних.");
        } catch (SQLException e) {
            System.out.println("Помилка бази даних: " + e.getMessage());
        }
    }

    /**
     * Loads the file at the program start. A file with wrong lines is copied
     * to input.txt.bak, so these lines are not lost after saving.
     *
     * @return false if the file exists but cannot be read
     */
    private static boolean loadData(FileStorage storage) {
        if (!Files.exists(FILE)) {
            System.out.println("Файл input.txt не знайдено, список порожній.");
            return true;
        }
        try {
            storage.load(FILE, STORE);
            if (storage.getErrors() > 0) {
                Files.copy(FILE, Path.of("input.txt.bak"), StandardCopyOption.REPLACE_EXISTING);
                System.out.println("Копію початкового файлу збережено в input.txt.bak.");
            }
            System.out.println("Завантажено позицій: " + STORE.getItems().size());
            return true;
        } catch (IOException e) {
            System.out.println("Не вдалося прочитати input.txt, роботу припинено: " + e);
            return false;
        }
    }

    /**
     * Saves the list at the end of the program.
     */
    private static void saveData(FileStorage storage) {
        try {
            storage.save(FILE, STORE);
            System.out.println("Дані збережено в input.txt.");
        } catch (IOException e) {
            System.out.println("Помилка запису input.txt: " + e);
        }
    }

    /**
     * Prints information about the program.
     */
    private static void printHeader() {
        System.out.println("Практична робота №12. Варіант 1");
        System.out.println("Виконавець: Полонський А. В., КНдн-41");
    }

    /**
     * Shows the main menu until the user chooses exit.
     */
    private static void runMenu(ConsoleInput input) {
        while (true) {
            System.out.println("\n1. Пошук об'єкта");
            System.out.println("2. Створити новий об'єкт");
            System.out.println("3. Вивести інформацію про всі об'єкти");
            System.out.println("0. Завершити роботу");
            int choice = input.readInt("Ваш вибір: ", 0, 3);
            if (choice == 0) {
                System.out.println("Роботу завершено.");
                return;
            }
            if (choice == 1) {
                search(input);
            } else if (choice == 2) {
                createObject(input);
            } else {
                printAll();
            }
        }
    }

    /**
     * Shows the search submenu.
     */
    private static void search(ConsoleInput input) {
        System.out.println("Пошук: 1 - за назвою, 2 - за розміром, 3 - за ціною, 0 - назад");
        int criterion = input.readInt("Ваш вибір: ", 0, 3);
        switch (criterion) {
            case 1:
                printFound(STORE.findByName(input.readText("Назва або її частина: ")));
                break;
            case 2:
                printFound(STORE.findBySize(input.readSize("Розмір (XS-XXL): ")));
                break;
            case 3:
                double min = input.readPrice("Ціна від: ");
                double max = input.readPrice("Ціна до: ");
                if (min > max) {
                    System.out.println("Помилка: нижня межа більша за верхню.");
                } else {
                    printFound(STORE.findByPrice(min, max));
                }
                break;
            default:
                break;
        }
    }

    /**
     * Prints the search result.
     */
    private static void printFound(ArrayList<StoreItem> found) {
        if (found.isEmpty()) {
            System.out.println("Жоден об'єкт не відповідає умовам пошуку.");
            return;
        }
        System.out.println("Знайдено: " + found.size());
        for (StoreItem item : found) {
            System.out.println(item);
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
        int quantity = input.readInt("Кількість (1-10000): ", 1, 10000);
        try {
            STORE.addNewClothes(item, quantity);
            System.out.println("Додано: " + item + " | " + quantity + " шт.");
            saveToDatabase(item);
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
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
     * Prints all positions of the store.
     */
    private static void printAll() {
        ArrayList<StoreItem> items = STORE.getItems();
        if (items.isEmpty()) {
            System.out.println("Список порожній.");
        }
        for (StoreItem item : items) {
            System.out.println(item);
        }
    }
}
