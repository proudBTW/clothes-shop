package ua.edu.sumdu.j2se.clothes;

/**
 * A piece of clothing.
 */
public class Clothes {
    private String name;
    private String size;
    private double price;

    /**
     * Creates a piece of clothing.
     *
     * @param name  name of the item
     * @param size  size
     * @param price price in hryvnias
     */
    public Clothes(String name, String size, double price) {
        this.name = name;
        this.size = size;
        this.price = price;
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
}
