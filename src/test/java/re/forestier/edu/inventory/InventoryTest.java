package re.forestier.edu.inventory;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import re.forestier.edu.inventory.Inventory;
import re.forestier.edu.inventory.Item;

public class InventoryTest {

    @Test
    @DisplayName("Create an empty inventory")
    void testInventoryConstruction() {
        Inventory inventory = new Inventory(1000);

        assertEquals(1000, inventory.getMaxWeight());
        assertEquals(0, inventory.getCurrentWeight());
        assertTrue(inventory.getItems().isEmpty());
    }

    @Test
    @DisplayName("Impossible to have a negative maximum weight")
    void testNegativeMaxWeight() {
        assertThrows(IllegalArgumentException.class,
                () -> new Inventory(-1));
    }

    @Test
    @DisplayName("Add an item")
    void testAddItem() {
        Inventory inventory = new Inventory(1000);
        Item potion = new Item("Potion", "Restores health", 250, 20);

        assertTrue(inventory.addItem(potion));

        assertEquals(250, inventory.getCurrentWeight());
        assertEquals(1, inventory.getItems().size());
        assertEquals(potion, inventory.getItems().get(0));
    }

    @Test
    @DisplayName("Reach the exact maximum weight")
    void testExactMaxWeight() {
        Inventory inventory = new Inventory(1000);

        assertTrue(inventory.addItem(new Item("Potion", "", 250, 20)));
        assertTrue(inventory.addItem(new Item("Sword", "", 750, 50)));

        assertEquals(1000, inventory.getCurrentWeight());
        assertEquals(2, inventory.getItems().size());
    }

    @Test
    @DisplayName("Reject an item exceeding the maximum weight")
    void testExcessiveWeight() {
        Inventory inventory = new Inventory(1000);
        Item potion = new Item("Potion", "", 250, 20);
        inventory.addItem(potion);

        assertFalse(inventory.addItem(new Item("Sword", "", 751, 50)));

        assertEquals(250, inventory.getCurrentWeight());
        assertEquals(1, inventory.getItems().size());
        assertEquals(potion, inventory.getItems().get(0));
    }

    @Test
    @DisplayName("Impossible to add a null item")
    void testAddNullItem() {
        Inventory inventory = new Inventory(1000);

        assertThrows(IllegalArgumentException.class,
                () -> inventory.addItem(null));

        assertTrue(inventory.getItems().isEmpty());
    }

    @Test
    @DisplayName("Remove an item and free its weight")
    void testRemoveItem() {
        Inventory inventory = new Inventory(1000);
        Item potion = new Item("Potion", "", 250, 20);
        Item sword = new Item("Sword", "", 750, 50);
        inventory.addItem(potion);
        inventory.addItem(sword);

        assertTrue(inventory.removeItem(potion));

        assertEquals(750, inventory.getCurrentWeight());
        assertEquals(1, inventory.getItems().size());
        assertEquals(sword, inventory.getItems().get(0));
        assertTrue(inventory.addItem(potion));
    }

    @Test
    @DisplayName("Removing an absent item leaves inventory unchanged")
    void testRemoveAbsentItem() {
        Inventory inventory = new Inventory(1000);
        Item potion = new Item("Potion", "", 250, 20);
        inventory.addItem(potion);

        assertFalse(inventory.removeItem(new Item("Sword", "", 750, 50)));

        assertEquals(250, inventory.getCurrentWeight());
        assertEquals(1, inventory.getItems().size());
    }
}