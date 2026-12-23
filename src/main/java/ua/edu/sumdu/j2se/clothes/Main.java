package ua.edu.sumdu.j2se.clothes;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;
import java.util.UUID;

/**
 * Driver class with the console menu.
 */
public class Main {
    private static final Path FILE = Path.of("input.txt");
    private static final Store STORE = new Store("Мій одяг");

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
        System.out.println("Практична робота №18. Варіант 1");
        System.out.println("Виконавець: Полонський А. В., КНдн-41");
    }

    /**
     * Shows the main menu until the user chooses exit.
     */
    private static void runMenu(ConsoleInput input) {
        while (true) {
            System.out.println("\n1. Пошук об'єкта");
            System.out.println("2. Створити новий об'єкт");
            System.out.println("3. Модифікувати об'єкт");
            System.out.println("4. Вивести відсортовану інформацію про всі об'єкти");
            System.out.println("5. Видалити об'єкт");
            System.out.println("6. Вивести інформацію про всі об'єкти");
            System.out.println("0. Завершити роботу");
            int choice = input.readInt("Ваш вибір: ", 0, 6);
            switch (choice) {
                case 1:
                    search(input);
                    break;
                case 2:
                    createObject(input);
                    break;
                case 3:
                    modifyObject(input);
                    break;
                case 4:
                    printSorted(input);
                    break;
                case 5:
                    deleteObject(input);
                    break;
                case 6:
                    printAll();
                    break;
                default:
                    System.out.println("Роботу завершено.");
                    return;
            }
        }
    }

    /**
     * Lets the user pick a position by its number.
     *
     * @return the item, or null if the user returns or the list is empty
     */
    private static Clothes chooseObject(ConsoleInput input) {
        ArrayList<StoreItem> items = STORE.getItems();
        if (items.isEmpty()) {
            System.out.println("Список порожній.");
            return null;
        }
        for (int i = 0; i < items.size(); i++) {
            System.out.println((i + 1) + ") " + items.get(i));
        }
        int number = input.readInt("Номер об'єкта (0 - назад): ", 0, items.size());
        return number == 0 ? null : items.get(number - 1).getClothes();
    }

    /**
     * Changes one attribute of the chosen object.
     */
    private static void modifyObject(ConsoleInput input) {
        Clothes existing = chooseObject(input);
        if (existing == null) {
            return;
        }
        Clothes changed = existing.copy();
        if (!changeAttribute(input, changed)) {
            return;
        }
        try {
            STORE.update(existing, changed);
            System.out.println("Об'єкт змінено.");
        } catch (ObjectNotFoundException | DuplicateObjectException | InvalidFieldValueException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    /**
     * Asks which attribute to change and sets the new value.
     *
     * @return false if the user chose to return
     */
    private static boolean changeAttribute(ConsoleInput input, Clothes item) {
        String extra = item instanceof Pants ? "5 - довжина" : "5 - рукав";
        int last = 5;
        if (item instanceof Jeans) {
            extra += ", 6 - крій";
            last = 6;
        }
        if (item instanceof TShirt) {
            extra += ", 6 - принт";
            last = 6;
        }
        System.out.println("Атрибут: 1 - назва, 2 - розмір, 3 - ціна, 4 - колір, " + extra + ", 0 - назад");
        int attribute = input.readInt("Ваш вибір: ", 0, last);
        switch (attribute) {
            case 1:
                item.setName(input.readText("Нова назва: "));
                break;
            case 2:
                item.setSize(input.readSize("Новий розмір (XS-XXL): "));
                break;
            case 3:
                item.setPrice(input.readPrice("Нова ціна: "));
                break;
            case 4:
                item.setColor(input.readText("Новий колір: "));
                break;
            case 5:
                if (item instanceof Pants) {
                    ((Pants) item).setLength(readLength(input));
                } else {
                    ((Shirts) item).setSleeve(readSleeve(input));
                }
                break;
            case 6:
                if (item instanceof Jeans) {
                    int fit = input.readInt("Крій (1 - SLIM, 2 - REGULAR, 3 - LOOSE): ", 1, 3);
                    ((Jeans) item).setFit(Fit.values()[fit - 1]);
                } else {
                    ((TShirt) item).setPrinted(input.readInt("Принт (1 - є, 0 - немає): ", 0, 1) == 1);
                }
                break;
            default:
                return false;
        }
        return true;
    }

    /**
     * Removes the chosen object after confirmation.
     */
    private static void deleteObject(ConsoleInput input) {
        Clothes existing = chooseObject(input);
        if (existing == null) {
            return;
        }
        if (input.readInt("Видалити? (1 - так, 0 - ні): ", 0, 1) == 1) {
            try {
                STORE.delete(existing);
                System.out.println("Об'єкт видалено.");
            } catch (ObjectNotFoundException e) {
                System.out.println("Помилка: " + e.getMessage());
            }
        }
    }

    /**
     * Shows the search submenu.
     */
    private static void search(ConsoleInput input) {
        System.out.println("Пошук: 1 - за назвою, 2 - за розміром, 3 - за ціною, 4 - за UUID, 0 - назад");
        int criterion = input.readInt("Ваш вибір: ", 0, 4);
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
            case 4:
                findByUuid(input.readText("UUID: "));
                break;
            default:
                break;
        }
    }

    /**
     * Prints the position with the given identifier.
     */
    private static void findByUuid(String text) {
        try {
            StoreItem item = STORE.findByUuid(UUID.fromString(text));
            System.out.println(item == null ? "Не знайдено." : item.toString());
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: неправильний формат UUID.");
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
        System.out.println("Тип: 1 - Pants, 2 - Shirts, 3 - Jeans, 4 - TShirt, 0 - назад");
        int type = input.readInt("Ваш вибір: ", 0, 4);
        if (type == 0) {
            return;
        }
        String name = input.readText("Назва: ");
        Size size = input.readSize("Розмір (XS-XXL): ");
        double price = input.readPrice("Ціна: ");
        String color = input.readText("Колір: ");
        Clothes item;
        switch (type) {
            case 1:
                item = new Pants(name, size, price, color, readLength(input));
                break;
            case 2:
                item = new Shirts(name, size, price, color, readSleeve(input));
                break;
            case 3:
                int length = readLength(input);
                int fit = input.readInt("Крій (1 - SLIM, 2 - REGULAR, 3 - LOOSE): ", 1, 3);
                item = new Jeans(name, size, price, color, length, Fit.values()[fit - 1]);
                break;
            default:
                Sleeve sleeve = readSleeve(input);
                boolean printed = input.readInt("Принт (1 - є, 0 - немає): ", 0, 1) == 1;
                item = new TShirt(name, size, price, color, sleeve, printed);
                break;
        }
        int quantity = input.readInt("Кількість (1-10000): ", 1, 10000);
        try {
            StoreItem stored = STORE.addNewClothes(item, quantity);
            System.out.println("Додано: " + stored);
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

    /**
     * Asks for the criterion and prints a sorted copy of the positions.
     */
    private static void printSorted(ConsoleInput input) {
        System.out.println("Сортування: 1 - за назвою, 2 - за ціною, 3 - за розміром, 0 - назад");
        int criterion = input.readInt("Ваш вибір: ", 0, 3);
        if (criterion == 0) {
            return;
        }
        ArrayList<StoreItem> items = STORE.getItems();
        if (items.isEmpty()) {
            System.out.println("Список порожній.");
            return;
        }
        Collections.sort(items, comparator(criterion));
        for (StoreItem item : items) {
            System.out.println(item);
        }
    }

    /**
     * Creates the comparator for the chosen criterion.
     */
    private static Comparator<StoreItem> comparator(int criterion) {
        if (criterion == 1) {
            return (first, second) -> first.getClothes().compareTo(second.getClothes());
        }
        if (criterion == 2) {
            return (first, second) -> Double.compare(first.getClothes().getPrice(),
                    second.getClothes().getPrice());
        }
        return (first, second) -> first.getClothes().getSize().compareTo(second.getClothes().getSize());
    }
}
