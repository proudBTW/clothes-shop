package ua.edu.sumdu.j2se.clothes;

import java.util.Objects;

/**
 * T-shirt: a shirt that may have a print.
 */
public class TShirt extends Shirts {
    private boolean printed;

    /**
     * Creates a T-shirt.
     *
     * @param name    name
     * @param size    size
     * @param price   price
     * @param color   color
     * @param sleeve  sleeve type
     * @param printed true if there is a print
     * @throws IllegalArgumentException if any value is incorrect
     */
    public TShirt(String name, Size size, double price, String color, Sleeve sleeve, boolean printed) {
        super(name, size, price, color, sleeve);
        this.printed = printed;
    }

    /** @return true if there is a print */
    public boolean isPrinted() {
        return printed;
    }

    /** @param printed new value */
    public void setPrinted(boolean printed) {
        this.printed = printed;
    }

    @Override
    public Clothes copy() {
        return new TShirt(getName(), getSize(), getPrice(), getColor(), getSleeve(), printed);
    }

    @Override
    public String toString() {
        return "TShirt, " + super.toString() + ", printed=" + printed;
    }

    @Override
    public boolean equals(Object other) {
        return super.equals(other) && printed == ((TShirt) other).printed;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), printed);
    }
}
