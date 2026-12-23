package ua.edu.sumdu.j2se.clothes;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

/**
 * Saving and loading of the objects in a text file.
 * One line holds one position: quantity;TYPE;name;size;price;color and fields of the type.
 */
public class FileStorage {
    private int errors;

    /** @return number of wrong lines found by the last loading */
    public int getErrors() {
        return errors;
    }

    /**
     * Loads positions into the store; wrong lines are reported and skipped.
     *
     * @param path  file to read
     * @param store store to fill
     * @throws IOException if the file cannot be read
     */
    public void load(Path path, Store store) throws IOException {
        errors = 0;
        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line = reader.readLine();
            int number = 1;
            while (line != null) {
                String text = line.replace("\uFEFF", "").trim();
                if (!text.isEmpty()) {
                    try {
                        int separator = text.indexOf(';');
                        if (separator < 0) {
                            throw new IllegalArgumentException("неправильний формат");
                        }
                        int quantity = Integer.parseInt(text.substring(0, separator).trim());
                        store.addNewClothes(parse(text.substring(separator + 1)), quantity);
                    } catch (IllegalArgumentException e) {
                        errors++;
                        System.out.println("Рядок " + number + " пропущено: " + e.getMessage());
                    }
                }
                line = reader.readLine();
                number++;
            }
        }
    }

    /**
     * Writes all positions of the store to the file.
     *
     * @param path  file to write
     * @param store store
     * @throws IOException if the file cannot be written
     */
    public void save(Path path, Store store) throws IOException {
        try (PrintWriter writer = new PrintWriter(Files.newBufferedWriter(path, StandardCharsets.UTF_8))) {
            for (StoreItem item : store.getItems()) {
                writer.println(item.getQuantity() + ";" + format(item.getClothes()));
            }
        }
    }

    /**
     * Converts an object to a line of the file.
     *
     * @param item object
     * @return line
     */
    public String format(Clothes item) {
        return formatFields(item) + ";" + item.getUuid();
    }

    /**
     * Writes the type and the fields without the identifier.
     */
    private String formatFields(Clothes item) {
        String base = item.getName() + ";" + item.getSize() + ";" + item.getPrice() + ";" + item.getColor();
        if (item instanceof Jeans) {
            Jeans jeans = (Jeans) item;
            return "JEANS;" + base + ";" + jeans.getLength() + ";" + jeans.getFit();
        }
        if (item instanceof TShirt) {
            TShirt shirt = (TShirt) item;
            return "TSHIRT;" + base + ";" + shirt.getSleeve() + ";" + shirt.isPrinted();
        }
        if (item instanceof Pants) {
            return "PANTS;" + base + ";" + ((Pants) item).getLength();
        }
        if (item instanceof Shirts) {
            return "SHIRTS;" + base + ";" + ((Shirts) item).getSleeve();
        }
        throw new IllegalArgumentException("Непідтримуваний тип одягу.");
    }

    /**
     * Creates an object from a line of the file.
     *
     * @param line line
     * @return object
     * @throws IllegalArgumentException if the line is wrong
     */
    public Clothes parse(String line) {
        String[] parts = line.split(";", -1);
        String type = parts[0].trim();
        int expected;
        switch (type) {
            case "PANTS":
            case "SHIRTS":
                expected = 6;
                break;
            case "JEANS":
            case "TSHIRT":
                expected = 7;
                break;
            default:
                throw new IllegalArgumentException("невідомий тип \"" + type + "\"");
        }
        if (parts.length != expected && parts.length != expected + 1) {
            throw new IllegalArgumentException("неправильна кількість полів");
        }
        Clothes item = create(type, parts);
        if (parts.length == expected + 1) {
            item.restoreUuid(UUID.fromString(parts[expected].trim()));
        }
        return item;
    }

    /**
     * Creates an object of the given type from the fields of a line.
     */
    private Clothes create(String type, String[] parts) {
        String name = parts[1];
        Size size = Size.valueOf(parts[2].trim());
        double price = Double.parseDouble(parts[3].trim());
        String color = parts[4];
        switch (type) {
            case "PANTS":
                return new Pants(name, size, price, color, Integer.parseInt(parts[5].trim()));
            case "SHIRTS":
                return new Shirts(name, size, price, color, Sleeve.valueOf(parts[5].trim()));
            case "JEANS":
                return new Jeans(name, size, price, color, Integer.parseInt(parts[5].trim()),
                        Fit.valueOf(parts[6].trim()));
            case "TSHIRT":
                return new TShirt(name, size, price, color, Sleeve.valueOf(parts[5].trim()),
                        parseBoolean(parts[6].trim()));
            default:
                throw new IllegalArgumentException("невідомий тип");
        }
    }

    /**
     * Strict conversion of "true" or "false".
     */
    private boolean parseBoolean(String value) {
        if (!value.equals("true") && !value.equals("false")) {
            throw new IllegalArgumentException("очікується true або false");
        }
        return value.equals("true");
    }
}
