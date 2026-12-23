package ua.edu.sumdu.j2se.clothes;

import java.util.Objects;

/**
 * Pants.
 */
public class Pants extends Clothes {
    private int length;

    /**
     * Creates pants.
     *
     * @param name   name
     * @param size   size
     * @param price  price
     * @param color  color
     * @param length length in centimeters, from 20 to 150
     * @throws IllegalArgumentException if any value is incorrect
     */
    public Pants(String name, Size size, double price, String color, int length) {
        super(name, size, price, color);
        setLength(length);
    }

    /** @return length in centimeters */
    public int getLength() {
        return length;
    }

    /** @param length new length, from 20 to 150 */
    public void setLength(int length) {
        if (length < 20 || length > 150) {
            throw new InvalidFieldValueException("Довжина має бути від 20 до 150 см.");
        }
        this.length = length;
    }

    @Override
    public Clothes copy() {
        return new Pants(getName(), getSize(), getPrice(), getColor(), length);
    }

    @Override
    public String toString() {
        return "Pants: " + super.toString() + ", length=" + length;
    }

    @Override
    public boolean equals(Object other) {
        return super.equals(other) && length == ((Pants) other).length;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), length);
    }
}
