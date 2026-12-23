package ua.edu.sumdu.j2se.clothes;

import java.util.Objects;

/**
 * Manufacturer of clothing.
 */
public class Manufacturer {
    private final String name;
    private final String country;

    /**
     * Creates a manufacturer.
     *
     * @param name    brand name
     * @param country country
     * @throws IllegalArgumentException if a value is empty
     */
    public Manufacturer(String name, String country) {
        this.name = Clothes.checkText(name, "Виробник");
        this.country = Clothes.checkText(country, "Країна");
    }

    /** @return brand name */
    public String getName() {
        return name;
    }

    /** @return country */
    public String getCountry() {
        return country;
    }

    @Override
    public String toString() {
        return name + " (" + country + ")";
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Manufacturer)) {
            return false;
        }
        Manufacturer manufacturer = (Manufacturer) other;
        return name.equals(manufacturer.name) && country.equals(manufacturer.country);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, country);
    }
}
