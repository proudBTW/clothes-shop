package ua.edu.sumdu.j2se.clothes;

import java.text.Collator;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;

/**
 * A piece of clothing.
 */
public abstract class Clothes implements Comparable<Clothes>, Identifiable {
    private static final Collator COLLATOR = Collator.getInstance(Locale.forLanguageTag("uk-UA"));

    /** Maximal allowed price. */
    public static final double MAX_PRICE = 1_000_000;

    private UUID uuid = UUID.randomUUID();
    private String name;
    private Size size;
    private double price;
    private String color;

    /**
     * Creates a piece of clothing.
     *
     * @param name  name of the item
     * @param size  size
     * @param price price in hryvnias
     * @param color color
     * @throws IllegalArgumentException if any value is incorrect
     */
    public Clothes(String name, Size size, double price, String color) {
        setName(name);
        setSize(size);
        setPrice(price);
        setColor(color);
    }

    /**
     * Copy constructor.
     *
     * @param other object to copy
     * @throws IllegalArgumentException if the object is null
     */
    public Clothes(Clothes other) {
        if (other == null) {
            throw new InvalidFieldValueException("Немає об'єкта для копіювання.");
        }
        name = other.name;
        size = other.size;
        price = other.price;
        color = other.color;
    }

    @Override
    public UUID getUuid() {
        return uuid;
    }

    /**
     * Sets the identifier that was saved earlier.
     *
     * @param saved identifier
     */
    void restoreUuid(UUID saved) {
        if (saved == null) {
            throw new InvalidFieldValueException("UUID не задано.");
        }
        uuid = saved;
    }

    /**
     * Creates a copy of the object with a new identifier.
     *
     * @return copy of the same class
     */
    public abstract Clothes copy();

    /** @return name of the item */
    public String getName() {
        return name;
    }

    /** @param name new name */
    public void setName(String name) {
        this.name = checkText(name, "Назва");
    }

    /** @return size */
    public Size getSize() {
        return size;
    }

    /** @param size new size */
    public void setSize(Size size) {
        if (size == null) {
            throw new InvalidFieldValueException("Розмір не задано.");
        }
        this.size = size;
    }

    /** @return price in hryvnias */
    public double getPrice() {
        return price;
    }

    /** @param price new price */
    public void setPrice(double price) {
        if (!(price > 0 && price <= MAX_PRICE)) {
            throw new InvalidFieldValueException("Ціна має бути більшою за 0 і не більшою за 1000000.");
        }
        this.price = price;
    }

    /** @return color */
    public String getColor() {
        return color;
    }

    /** @param color new color */
    public void setColor(String color) {
        this.color = checkText(color, "Колір");
    }

    /**
     * Compares clothes by name in Ukrainian alphabetical order, ignoring case.
     */
    @Override
    public int compareTo(Clothes other) {
        return COLLATOR.compare(name.toLowerCase(), other.name.toLowerCase());
    }

    @Override
    public String toString() {
        return "Clothes{name='" + name + "', size=" + size + ", price=" + price + ", color='" + color + "', uuid=" + uuid + "}";
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Clothes clothes = (Clothes) other;
        return Double.compare(price, clothes.price) == 0
                && Objects.equals(name, clothes.name)
                && Objects.equals(size, clothes.size)
                && Objects.equals(color, clothes.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, size, price, color);
    }

    /**
     * Checks a text value and removes outer spaces.
     *
     * @param value value to check
     * @param field name of the field for the message
     * @return trimmed value
     * @throws IllegalArgumentException if the value is empty or contains ';'
     */
    protected static String checkText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new InvalidFieldValueException(field + " не може бути порожнім значенням.");
        }
        if (value.indexOf(';') >= 0) {
            throw new InvalidFieldValueException(field + " не може містити символ ';'.");
        }
        return value.trim();
    }
}
