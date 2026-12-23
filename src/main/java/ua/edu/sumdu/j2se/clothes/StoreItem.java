package ua.edu.sumdu.j2se.clothes;

/**
 * A piece of clothing together with its quantity in the store.
 */
public class StoreItem implements Comparable<StoreItem> {
    private final Clothes clothes;
    private int quantity;

    /**
     * Creates a position of the store.
     *
     * @param clothes  item
     * @param quantity quantity, positive
     * @throws IllegalArgumentException if a value is wrong
     */
    public StoreItem(Clothes clothes, int quantity) {
        if (clothes == null) {
            throw new InvalidFieldValueException("Товар не задано.");
        }
        this.clothes = clothes;
        add(quantity);
    }

    /**
     * Increases the quantity.
     *
     * @param amount positive number
     * @throws IllegalArgumentException if the amount is wrong or too big
     */
    public void add(int amount) {
        if (amount <= 0 || amount > Integer.MAX_VALUE - quantity) {
            throw new InvalidFieldValueException("Неправильна кількість товару.");
        }
        quantity += amount;
    }

    /** @return item */
    public Clothes getClothes() {
        return clothes;
    }

    /** @return quantity */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Orders positions in the natural order of the clothes.
     */
    @Override
    public int compareTo(StoreItem other) {
        return clothes.compareTo(other.clothes);
    }

    @Override
    public String toString() {
        return clothes + " | кількість: " + quantity;
    }
}
