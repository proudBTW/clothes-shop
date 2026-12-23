package ua.edu.sumdu.j2se.clothes;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClothesTest {
    @Test
    void shouldThrowWhenInvalidValueInSetter() {
        Clothes item = new Clothes("Футболка", Size.M, 350, "білий", new Manufacturer("Бренд", "Україна"));
        assertThrows(IllegalArgumentException.class, () -> item.setPrice(-1));
        assertThrows(IllegalArgumentException.class, () -> item.setName("  "));
        assertEquals(350, item.getPrice());
    }

    @Test
    void shouldThrowWhenInvalidConstructorData() {
        assertThrows(IllegalArgumentException.class, () -> new Clothes("", Size.M, 100, "білий", new Manufacturer("Бренд", "Україна")));
        assertThrows(IllegalArgumentException.class, () -> new Clothes("Шорти", Size.M, Double.NaN, "білий", new Manufacturer("Бренд", "Україна")));
        assertThrows(IllegalArgumentException.class, () -> new Clothes("Шорти", Size.M, 100, null, new Manufacturer("Бренд", "Україна")));
    }

    @Test
    void copyConstructorShouldCopyAndIncreaseCounter() {
        Clothes item = new Clothes("Футболка", Size.M, 350, "білий", new Manufacturer("Бренд", "Україна"));
        int before = Clothes.getCount();
        Clothes copy = new Clothes(item);
        assertEquals(item, copy);
        assertNotSame(item, copy);
        assertEquals(before + 1, Clothes.getCount());
    }
}
