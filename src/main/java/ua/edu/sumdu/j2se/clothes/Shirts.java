package ua.edu.sumdu.j2se.clothes;

import java.util.Objects;

/**
 * Shirt.
 */
public class Shirts extends Clothes {
    private Sleeve sleeve;

    /**
     * Creates a shirt.
     *
     * @param name   name
     * @param size   size
     * @param price  price
     * @param color  color
     * @param sleeve sleeve type
     * @throws IllegalArgumentException if any value is incorrect
     */
    public Shirts(String name, Size size, double price, String color, Sleeve sleeve) {
        super(name, size, price, color);
        setSleeve(sleeve);
    }

    /** @return sleeve type */
    public Sleeve getSleeve() {
        return sleeve;
    }

    /** @param sleeve new sleeve type */
    public void setSleeve(Sleeve sleeve) {
        if (sleeve == null) {
            throw new InvalidFieldValueException("Тип рукава не задано.");
        }
        this.sleeve = sleeve;
    }

    @Override
    public Clothes copy() {
        return new Shirts(getName(), getSize(), getPrice(), getColor(), sleeve);
    }

    @Override
    public String toString() {
        return "Shirts: " + super.toString() + ", sleeve=" + sleeve;
    }

    @Override
    public boolean equals(Object other) {
        return super.equals(other) && sleeve == ((Shirts) other).sleeve;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), sleeve);
    }
}
