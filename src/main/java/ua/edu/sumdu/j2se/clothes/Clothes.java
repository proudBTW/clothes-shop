package ua.edu.sumdu.j2se.clothes;

import java.util.Objects;

/**
 * A piece of clothing.
 */
public class Clothes {
    /** Maximal allowed price. */
    public static final double MAX_PRICE = 1_000_000;

    private static int count;

    private String name;
    private Size size;
    private double price;
    private String color;
    private Manufacturer manufacturer;

    /**
     * Creates a piece of clothing.
     *
     * @param name  name of the item
     * @param size  size
     * @param price price in hryvnias
     * @param color color
     * @param manufacturer manufacturer of the item
     * @throws IllegalArgumentException if any value is incorrect
     */
    public Clothes(String name, Size size, double price, String color, Manufacturer manufacturer) {
        setName(name);
        setSize(size);
        setPrice(price);
        setColor(color);
        setManufacturer(manufacturer);
        count++;
    }

    /**
     * Copy constructor.
     *
     * @param other object to copy
     * @throws IllegalArgumentException if the object is null
     */
    public Clothes(Clothes other) {
        if (other == null) {
            throw new IllegalArgumentException("Немає об'єкта для копіювання.");
        }
        name = other.name;
        size = other.size;
        price = other.price;
        color = other.color;
        manufacturer = other.manufacturer;
        count++;
    }

    /** @return number of objects created since the program start */
    public static int getCount() {
        return count;
    }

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
            throw new IllegalArgumentException("Розмір не задано.");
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
            throw new IllegalArgumentException("Ціна має бути більшою за 0 і не більшою за 1000000.");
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

    /** @return manufacturer */
    public Manufacturer getManufacturer() {
        return manufacturer;
    }

    /** @param manufacturer new manufacturer */
    public void setManufacturer(Manufacturer manufacturer) {
        if (manufacturer == null) {
            throw new IllegalArgumentException("Виробника не задано.");
        }
        this.manufacturer = manufacturer;
    }

    @Override
    public String toString() {
        return "Clothes{name='" + name + "', size=" + size + ", price=" + price + ", color='" + color + "', manufacturer=" + manufacturer + "}";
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
                && Objects.equals(color, clothes.color)
                && Objects.equals(manufacturer, clothes.manufacturer);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, size, price, color, manufacturer);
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
            throw new IllegalArgumentException(field + " не може бути порожнім значенням.");
        }
        if (value.indexOf(';') >= 0) {
            throw new IllegalArgumentException(field + " не може містити символ ';'.");
        }
        return value.trim();
    }
}
