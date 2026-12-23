package ua.edu.sumdu.j2se.clothes;

import java.util.ArrayList;

/**
 * Clothing store.
 */
public class Store {
    private final String name;
    private final ArrayList<StoreItem> items = new ArrayList<StoreItem>();

    /**
     * Creates an empty store.
     *
     * @param name name of the store
     * @throws IllegalArgumentException if the name is empty
     */
    public Store(String name) {
        this.name = Clothes.checkText(name, "Назва магазину");
    }

    /** @return name of the store */
    public String getName() {
        return name;
    }

    /** @return copy of the list of positions */
    public ArrayList<StoreItem> getItems() {
        return new ArrayList<StoreItem>(items);
    }

    /**
     * Adds an item. For an existing item only the quantity is increased.
     *
     * @param cl       item
     * @param quantity quantity, positive
     * @throws IllegalArgumentException if a value is wrong
     */
    public void addNewClothes(Clothes cl, int quantity) {
        for (StoreItem item : items) {
            if (item.getClothes().equals(cl)) {
                item.add(quantity);
                return;
            }
        }
        items.add(new StoreItem(cl, quantity));
    }

    /**
     * Finds positions whose name contains the text, ignoring case.
     *
     * @param text part of the name
     * @return found positions
     */
    public ArrayList<StoreItem> findByName(String text) {
        ArrayList<StoreItem> found = new ArrayList<StoreItem>();
        for (StoreItem item : items) {
            if (item.getClothes().getName().toLowerCase().contains(text.toLowerCase())) {
                found.add(item);
            }
        }
        return found;
    }

    /**
     * Finds positions of the given size.
     *
     * @param size size
     * @return found positions
     */
    public ArrayList<StoreItem> findBySize(Size size) {
        ArrayList<StoreItem> found = new ArrayList<StoreItem>();
        for (StoreItem item : items) {
            if (item.getClothes().getSize() == size) {
                found.add(item);
            }
        }
        return found;
    }

    /**
     * Finds positions with the price in the range.
     *
     * @param min lower bound
     * @param max upper bound
     * @return found positions
     */
    public ArrayList<StoreItem> findByPrice(double min, double max) {
        ArrayList<StoreItem> found = new ArrayList<StoreItem>();
        for (StoreItem item : items) {
            double price = item.getClothes().getPrice();
            if (price >= min && price <= max) {
                found.add(item);
            }
        }
        return found;
    }
}
