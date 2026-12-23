package ua.edu.sumdu.j2se.clothes;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClothesTest {
    @Test
    void shouldThrowWhenInvalidValueInSetter() {
        Clothes item = new Clothes("Футболка", Size.M, 350, "білий");
        assertThrows(IllegalArgumentException.class, () -> item.setPrice(-1));
        assertThrows(IllegalArgumentException.class, () -> item.setName("  "));
        assertEquals(350, item.getPrice());
    }

    @Test
    void shouldThrowWhenInvalidConstructorData() {
        assertThrows(IllegalArgumentException.class, () -> new Clothes("", Size.M, 100, "білий"));
        assertThrows(IllegalArgumentException.class, () -> new Clothes("Шорти", Size.M, Double.NaN, "білий"));
        assertThrows(IllegalArgumentException.class, () -> new Clothes("Шорти", Size.M, 100, null));
    }

    @Test
    void copyConstructorShouldCopy() {
        Clothes item = new Clothes("Футболка", Size.M, 350, "білий");
        Clothes copy = new Clothes(item);
        assertEquals(item, copy);
        assertNotSame(item, copy);
    }

    @Test
    void derivedObjectsShouldWorkAsClothes() {
        Clothes pants = new Pants("Чинос", Size.L, 900, "сірий", 100);
        Clothes shirt = new Shirts("Оксфорд", Size.M, 700, "білий", Sleeve.LONG);
        assertTrue(pants.toString().startsWith("Pants: "));
        assertTrue(shirt.toString().startsWith("Shirts: "));
        assertThrows(IllegalArgumentException.class,
                () -> new Pants("Чинос", Size.L, 900, "сірий", 0));
    }

    @Test
    void newClassesShouldExtendHierarchy() {
        Clothes jeans = new Jeans("Levi's", Size.M, 1800, "синій", 104, Fit.SLIM);
        Clothes shirt = new TShirt("Basic", Size.S, 300, "чорний", Sleeve.SHORT, true);
        assertTrue(jeans instanceof Pants);
        assertTrue(shirt instanceof Shirts);
        assertNotEquals(jeans, new Pants("Levi's", Size.M, 1800, "синій", 104));
        assertThrows(IllegalArgumentException.class,
                () -> new Jeans("Levi's", Size.M, 1800, "синій", 104, null));
    }

    @Test
    void storageShouldRestoreTypeAndFields() {
        FileStorage storage = new FileStorage();
        Clothes jeans = new Jeans("Levi's", Size.M, 1800, "синій", 104, Fit.SLIM);
        Clothes shirt = new TShirt("Basic", Size.S, 300, "чорний", Sleeve.SHORT, false);
        assertEquals(jeans, storage.parse(storage.format(jeans)));
        assertEquals(shirt, storage.parse(storage.format(shirt)));
    }

    @Test
    void storageShouldRejectWrongLines() {
        FileStorage storage = new FileStorage();
        assertThrows(IllegalArgumentException.class, () -> storage.parse("HAT;a;M;1;b"));
        assertThrows(IllegalArgumentException.class, () -> storage.parse("PANTS;a;M;1;b"));
        assertThrows(IllegalArgumentException.class, () -> storage.parse("CLOTHES;a;M;abc;b"));
        assertThrows(IllegalArgumentException.class, () -> storage.parse("TSHIRT;a;M;1;b;LONG;yes"));
    }

    @Test
    void storeShouldIncreaseQuantityOfExistingItem() {
        Store store = new Store("Тест");
        store.addNewClothes(new Clothes("Шарф", Size.S, 200, "синій"), 2);
        store.addNewClothes(new Clothes("Шарф", Size.S, 200, "синій"), 3);
        assertEquals(1, store.getItems().size());
        assertEquals(5, store.getItems().get(0).getQuantity());
        assertThrows(IllegalArgumentException.class,
                () -> store.addNewClothes(new Clothes("Шарф", Size.S, 200, "синій"), 0));
    }

    @Test
    void storeShouldSearchByThreeCriteria() {
        Store store = new Store("Тест");
        store.addNewClothes(new Clothes("Шарф", Size.S, 200, "синій"), 1);
        assertEquals(1, store.findByName("шар").size());
        assertEquals(0, store.findBySize(Size.XL).size());
        assertEquals(1, store.findByPrice(200, 200).size());
    }
}
