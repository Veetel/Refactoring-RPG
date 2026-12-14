package re.forestier.edu.inventory;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import re.forestier.edu.inventory.Item;

public class ItemTest {

    @Test
    @DisplayName("Create an item")
    void testItemConstruction() {
        Item item = new Item("Potion", "Restores health", 250, 20);

        assertEquals("Potion", item.getName());
        assertEquals("Restores health", item.getDescription());
        assertEquals(250, item.getWeight());
        assertEquals(20, item.getValue());
    }

    @Test
    @DisplayName("An item can have zero weight and value")
    void testZeroWeightAndValue() {
        Item item = new Item("Note", "", 0, 0);

        assertEquals("", item.getDescription());
        assertEquals(0, item.getWeight());
        assertEquals(0, item.getValue());
    }

    @Test
    @DisplayName("Impossible to have a null item name")
    void testNullName() {
        assertThrows(IllegalArgumentException.class,
                () -> new Item(null, "Description", 100, 10));
    }

    @Test
    @DisplayName("Impossible to have an empty item name")
    void testEmptyName() {
        assertThrows(IllegalArgumentException.class,
                () -> new Item("", "Description", 100, 10));
    }

    @Test
    @DisplayName("Impossible to have a null description")
    void testNullDescription() {
        assertThrows(IllegalArgumentException.class,
                () -> new Item("Potion", null, 100, 10));
    }

    @Test
    @DisplayName("Impossible to have negative weight")
    void testNegativeWeight() {
        assertThrows(IllegalArgumentException.class,
                () -> new Item("Potion", "Description", -1, 10));
    }

    @Test
    @DisplayName("Impossible to have negative value")
    void testNegativeValue() {
        assertThrows(IllegalArgumentException.class,
                () -> new Item("Potion", "Description", 100, -1));
    }
}