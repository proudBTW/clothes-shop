package ua.edu.sumdu.j2se.clothes;

/**
 * A piece of clothing together with its quantity in the store.
 */
public class StoreItem {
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
            throw new IllegalArgumentException("Товар не задано.");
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
            throw new IllegalArgumentException("Неправильна кількість товару.");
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

    @Override
    public String toString() {
        return clothes + " | кількість: " + quantity;
    }
}
