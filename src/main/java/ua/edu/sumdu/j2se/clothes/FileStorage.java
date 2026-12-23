package ua.edu.sumdu.j2se.clothes;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

/**
 * Saving and loading of the objects in a text file.
 * One line holds one object: TYPE;name;size;price;color and fields of the type.
 */
public class FileStorage {
    private int errors;

    /** @return number of wrong lines found by the last loading */
    public int getErrors() {
        return errors;
    }

    /**
     * Loads objects; wrong lines are reported and skipped.
     *
     * @param path file to read
     * @return loaded objects
     * @throws IOException if the file cannot be read
     */
    public ArrayList<Clothes> load(Path path) throws IOException {
        ArrayList<Clothes> result = new ArrayList<Clothes>();
        errors = 0;
        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line = reader.readLine();
            int number = 1;
            while (line != null) {
                String text = line.replace("\uFEFF", "").trim();
                if (!text.isEmpty()) {
                    try {
                        result.add(parse(text));
                    } catch (IllegalArgumentException e) {
                        errors++;
                        System.out.println("Рядок " + number + " пропущено: " + e.getMessage());
                    }
                }
                line = reader.readLine();
                number++;
            }
        }
        return result;
    }

    /**
     * Writes all objects to the file.
     *
     * @param path  file to write
     * @param items objects
     * @throws IOException if the file cannot be written
     */
    public void save(Path path, ArrayList<Clothes> items) throws IOException {
        try (PrintWriter writer = new PrintWriter(Files.newBufferedWriter(path, StandardCharsets.UTF_8))) {
            for (Clothes item : items) {
                writer.println(format(item));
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
        return "CLOTHES;" + base;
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
            case "CLOTHES":
                expected = 5;
                break;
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
        if (parts.length != expected) {
            throw new IllegalArgumentException("неправильна кількість полів");
        }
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
                return new Clothes(name, size, price, color);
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
