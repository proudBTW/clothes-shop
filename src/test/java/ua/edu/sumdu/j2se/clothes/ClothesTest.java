package ua.edu.sumdu.j2se.clothes;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClothesTest {
    private static Pants pants(String name, double price) {
        return new Pants(name, Size.M, price, "білий", 100);
    }

    @Test
    void shouldThrowWhenInvalidData() {
        Pants item = pants("Чинос", 900);
        assertThrows(IllegalArgumentException.class, () -> item.setPrice(-1));
        assertThrows(IllegalArgumentException.class, () -> pants("", 100));
        assertThrows(IllegalArgumentException.class, () -> new Jeans("Levi's", Size.M, 1, "синій", 104, null));
    }

    @Test
    void storageShouldRestoreTypeAndFields() {
        FileStorage storage = new FileStorage();
        Clothes shirt = new TShirt("Базова", Size.S, 300, "чорний", Sleeve.SHORT, false);
        assertEquals(shirt, storage.parse(storage.format(shirt)));
        assertThrows(IllegalArgumentException.class, () -> storage.parse("CLOTHES;a;M;1;b"));
    }

    @Test
    void storeShouldMergeEqualItemsAndSearch() {
        Store store = new Store("Тест");
        store.addNewClothes(pants("Чинос", 900), 2);
        store.addNewClothes(pants("Чинос", 900), 3);
        assertEquals(5, store.getItems().get(0).getQuantity());
        assertEquals(1, store.findByName("чин").size());
        assertEquals(0, store.findBySize(Size.XL).size());
        assertEquals(1, store.findByPrice(900, 900).size());
    }

    @Test
    void shouldSortByNameInUkrainianOrder() {
        assertTrue(pants("іній", 1).compareTo(pants("Яблуко", 1)) < 0);
        assertEquals(0, pants("Чинос", 1).compareTo(pants("чинос", 2)));
    }

    @Test
    void uuidShouldBeUniqueAndSavedInFile() {
        FileStorage storage = new FileStorage();
        Pants first = pants("Чинос", 900);
        assertNotEquals(first.getUuid(), pants("Чинос", 900).getUuid());
        assertEquals(first.getUuid(), storage.parse(storage.format(first)).getUuid());
        Store store = new Store("Тест");
        store.addNewClothes(first, 1);
        assertNotNull(store.findByUuid(first.getUuid()));
        assertNull(store.findByUuid(java.util.UUID.randomUUID()));
    }

    @Test
    void updateAndDeleteShouldWork() {
        Store store = new Store("Тест");
        Pants item = pants("Чинос", 900);
        store.addNewClothes(item, 4);
        Clothes changed = item.copy();
        changed.setPrice(950);
        assertTrue(store.update(item, changed));
        assertEquals(item.getUuid(), changed.getUuid());
        assertEquals(4, store.getItems().get(0).getQuantity());
        assertThrows(ObjectNotFoundException.class, () -> store.update(item, pants("Інше", 1)));
        assertTrue(store.delete(changed));
        assertThrows(ObjectNotFoundException.class, () -> store.delete(changed));
    }

    @Test
    void shouldThrowCustomExceptions() {
        Store store = new Store("Тест");
        store.addNewClothes(pants("Чинос", 900), 1);
        store.addNewClothes(pants("Бриджі", 900), 1);
        assertThrows(DuplicateObjectException.class,
                () -> store.update(pants("Бриджі", 900), pants("Чинос", 900)));
        assertThrows(ObjectNotFoundException.class, () -> store.delete(pants("Немає", 1)));
        assertThrows(InvalidFieldValueException.class, () -> pants("Чинос", -5));
    }
}
