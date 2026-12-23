package ua.edu.sumdu.j2se.clothes;

import java.util.ArrayList;
import java.util.UUID;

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
     * @return position that holds the item
     * @throws IllegalArgumentException if a value is wrong
     */
    public StoreItem addNewClothes(Clothes cl, int quantity) {
        for (StoreItem item : items) {
            if (item.getClothes().equals(cl)) {
                item.add(quantity);
                return item;
            }
        }
        StoreItem added = new StoreItem(cl, quantity);
        items.add(added);
        return added;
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

    /**
     * Finds a position by the identifier.
     *
     * @param uuid identifier
     * @return found position or null
     */
    public StoreItem findByUuid(UUID uuid) {
        for (StoreItem item : items) {
            if (item.getClothes().getUuid().equals(uuid)) {
                return item;
            }
        }
        return null;
    }

    /**
     * Replaces the data of an existing item; quantity and identifier are kept.
     *
     * @param existingObject item to change
     * @param newObject      new data
     * @return true if the item was changed
     * @throws ObjectNotFoundException  if the item is not in the store
     * @throws DuplicateObjectException if the new data equal another item
     */
    public boolean update(Clothes existingObject, Clothes newObject) {
        int index = indexOf(existingObject);
        if (index < 0) {
            throw new ObjectNotFoundException("Об'єкт для зміни не знайдено.");
        }
        if (newObject == null) {
            throw new InvalidFieldValueException("Нові дані не задано.");
        }
        int same = indexOf(newObject);
        if (same >= 0 && same != index) {
            throw new DuplicateObjectException("Такий товар уже є в магазині.");
        }
        StoreItem old = items.get(index);
        newObject.restoreUuid(old.getClothes().getUuid());
        items.set(index, new StoreItem(newObject, old.getQuantity()));
        return true;
    }

    /**
     * Removes the item with its whole quantity.
     *
     * @param existingObject item to remove
     * @return true if the item was removed
     * @throws ObjectNotFoundException if the item is not in the store
     */
    public boolean delete(Clothes existingObject) {
        int index = indexOf(existingObject);
        if (index < 0) {
            throw new ObjectNotFoundException("Об'єкт для видалення не знайдено.");
        }
        items.remove(index);
        return true;
    }

    private int indexOf(Clothes clothes) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getClothes().equals(clothes)) {
                return i;
            }
        }
        return -1;
    }
}
