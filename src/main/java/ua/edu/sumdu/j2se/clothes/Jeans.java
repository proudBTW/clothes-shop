package ua.edu.sumdu.j2se.clothes;

import java.util.Objects;

/**
 * Jeans: pants with a certain fit.
 */
public class Jeans extends Pants {
    private Fit fit;

    /**
     * Creates jeans.
     *
     * @param name   name
     * @param size   size
     * @param price  price
     * @param color  color
     * @param length length in centimeters
     * @param fit    fit type
     * @throws IllegalArgumentException if any value is incorrect
     */
    public Jeans(String name, Size size, double price, String color, int length, Fit fit) {
        super(name, size, price, color, length);
        setFit(fit);
    }

    /** @return fit type */
    public Fit getFit() {
        return fit;
    }

    /** @param fit new fit type */
    public void setFit(Fit fit) {
        if (fit == null) {
            throw new InvalidFieldValueException("Крій не задано.");
        }
        this.fit = fit;
    }

    @Override
    public Clothes copy() {
        return new Jeans(getName(), getSize(), getPrice(), getColor(), getLength(), fit);
    }

    @Override
    public String toString() {
        return "Jeans, " + super.toString() + ", fit=" + fit;
    }

    @Override
    public boolean equals(Object other) {
        return super.equals(other) && fit == ((Jeans) other).fit;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), fit);
    }
}
