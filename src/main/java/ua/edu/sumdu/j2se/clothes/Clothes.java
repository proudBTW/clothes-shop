package ua.edu.sumdu.j2se.clothes;

import java.util.Objects;

/**
 * A piece of clothing.
 */
public class Clothes {
    private String name;
    private String size;
    private double price;
    private String color;

    /**
     * Creates a piece of clothing.
     *
     * @param name  name of the item
     * @param size  size
     * @param price price in hryvnias
     * @param color color
     */
    public Clothes(String name, String size, double price, String color) {
        this.name = name;
        this.size = size;
        this.price = price;
        this.color = color;
    }

    /** @return name of the item */
    public String getName() {
        return name;
    }

    /** @param name new name */
    public void setName(String name) {
        this.name = name;
    }

    /** @return size */
    public String getSize() {
        return size;
    }

    /** @param size new size */
    public void setSize(String size) {
        this.size = size;
    }

    /** @return price in hryvnias */
    public double getPrice() {
        return price;
    }

    /** @param price new price */
    public void setPrice(double price) {
        this.price = price;
    }

    /** @return color */
    public String getColor() {
        return color;
    }

    /** @param color new color */
    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String toString() {
        return "Clothes{name='" + name + "', size='" + size + "', price=" + price + ", color='" + color + "'}";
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
}
