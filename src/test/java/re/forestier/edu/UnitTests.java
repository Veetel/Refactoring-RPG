package re.forestier.edu;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;

import re.forestier.edu.rpg.UpdatePlayer;
import re.forestier.edu.rpg.Player;
import re.forestier.edu.rpg.Inventory;
import re.forestier.edu.rpg.Item;
import re.forestier.edu.rpg.Archer;
import re.forestier.edu.rpg.Adventurer;
import re.forestier.edu.rpg.Dwarf;
import re.forestier.edu.rpg.RPGClass;

public class UnitTests {

    // Maximum carrying weight used by these tests, in grams (10 kg).
    private static final int TEST_MAX_WEIGHT = 10_000;

    private static final String[] CLASSES = { "ADVENTURER", "ARCHER", "DWARF" };

    private Player newPlayer(RPGClass avatarClass, int money) {
        return new Player("Florian", "Grognak le barbare", avatarClass, money, new Inventory(TEST_MAX_WEIGHT));
    }

    @Nested
    @DisplayName("Player creation and validation")
    class PlayerValidationTests {
        @Test
        @DisplayName("Sample test")
        void testPlayerName() {
            Player player = new Player("Florian", "Grognak le barbare",new Adventurer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            assertThat(player.playerName, is("Florian"));
        }

        @Test
        @DisplayName("Impossible to start with negative money")
        void testNegativeInitialMoney() {
            assertThrows(IllegalArgumentException.class,
                    () ->  new Player("Florian", "Grognak le barbare", new Archer(1), -1, new Inventory(TEST_MAX_WEIGHT)));
        }

        @Test
        @DisplayName("Starting with zero money is allowed")
        void testZeroInitialMoney() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 0, new Inventory(TEST_MAX_WEIGHT));
            assertEquals(0, p.money.intValue());
        }

        @Test
        @DisplayName("Impossible to have a null inventory")
        void testNullInventory() {
            assertThrows(IllegalArgumentException.class, () -> new Player("Florian", "Grognak", new Archer(1), 100, null));
        }

        @Test
        @DisplayName("Impossible to have a null player name")
        void testNullPlayerName() {
            assertThrows(IllegalArgumentException.class,
                    () -> new Player(null, "Grognak", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT)));
        }

        @Test
        @DisplayName("Impossible to have a null avatar name")
        void testNullAvatarName() {
            assertThrows(IllegalArgumentException.class,
                    () -> new Player("Florian", null, new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT)));
        }

        @Test
        @DisplayName("Impossible to have an empty avatar name")
        void testEmptyAvatarName() {
            assertThrows(IllegalArgumentException.class,
                    () -> new Player("Florian", "", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT)));
        }

        @Test
        @DisplayName("Impossible to have an empty avatar class")
        void testEmptyAvatarClass() {
            assertThrows(IllegalArgumentException.class,
                    () -> new Player("Florian", "Grognak", null, 100, new Inventory(TEST_MAX_WEIGHT)));
        }

        @Test
        @DisplayName("Impossible to have invalid player class")
        void testInvalidPlayerClass() {
            assertThrows(IllegalArgumentException.class,
                    () -> new Player("Florian", "Grognak le barbare", null, 100, new Inventory(TEST_MAX_WEIGHT)));
        }

        @Test
        @DisplayName("Unsupported player class is rejected")
        void testUnsupportedPlayerClass() {
            assertThrows(IllegalArgumentException.class,
                    () -> new Player("Florian", "Grognak le barbare", null, 100, new Inventory(TEST_MAX_WEIGHT)));
        }

        @Test
        @DisplayName("Impossible to have invalid player name")
        void testInvalidPlayerName() {
            try {
                new Player("", "Grognak le barbare", new Adventurer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            } catch (IllegalArgumentException e) {
                return;
            }
            fail("Expected IllegalArgumentException to be thrown");
        }

    }

    @Nested
    @DisplayName("Money operations")
    class MoneyTests {
        @Test
        @DisplayName("Impossible to have negative money")
        void testNegativeMoney() {
            Player p = new Player("Florian", "Grognak le barbare", new Adventurer(1), 100, new Inventory(TEST_MAX_WEIGHT));

            try {
                p.removeMoney(200);
            } catch (IllegalArgumentException e) {
                return;
            }
            fail();
        }

        @Test
        @DisplayName("Add money")
        void testAddMoney() {
            Player p = newPlayer(new Archer(1), 100);
            p.addMoney(20);
            assertEquals(120, p.money.intValue());
        }

        @Test
        @DisplayName("Add zero money")
        void testAddZeroMoney() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            p.addMoney(0);
            assertEquals(100, p.money.intValue());
        }

        @Test
        @DisplayName("Impossible to add negative money")
        void testAddNegativeMoney() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            assertThrows(IllegalArgumentException.class, () -> p.addMoney(-1));
            assertEquals(100, p.money.intValue());
        }

        @Test
        @DisplayName("Remove money")
        void testRemoveMoney() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            p.removeMoney(20);
            assertEquals(80, p.money.intValue());
        }

        @Test
        @DisplayName("Remove all money")
        void testRemoveAllMoney() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            p.removeMoney(100);
            assertEquals(0, p.money.intValue());
        }

    }

    @Nested
    @DisplayName("Health operations")
    class HealthTests {
        @Test
        @DisplayName("Impossible to have negative health")
        void testNegativeHealth() {
            Player p = new Player("Florian", "Grognak le barbare", new Adventurer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            try {
                p.removeHealth(200);
            } catch (IllegalArgumentException e) {
                return;
            }
            fail();
        }

        @Test
        @DisplayName("Remove health")
        void testRemoveHealth() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            p.currenthealthpoints = 50;
            p.removeHealth(20);
            assertEquals(30, p.currenthealthpoints);
        }

        @Test
        @DisplayName("Remove all health")
        void testRemoveAllHealth() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            p.currenthealthpoints = 50;
            p.removeHealth(50);
            assertEquals(0, p.currenthealthpoints);
        }

    }

    @Nested
    @DisplayName("Experience and progression")
    class ProgressionTests {
        @Test
        @DisplayName("Impossible to have negative XP")
        void testNegativeXP() {
            Player p = new Player("Florian", "Grognak le barbare", new Adventurer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            try {
                p.addXp(-20);
            } catch (IllegalArgumentException e) {
                return;
            }
            fail();
        }

        @Test
        @DisplayName("Addxp problem")
        void testAddXp() {
            Player p = new Player("Florian", "Grognak le barbare", new Adventurer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            p.addXp(20);
            assertEquals(20, p.getXp());
        }

        @Test
        @DisplayName("Addxp negative problem")
        void testAddXpNegative() {
            Player p = new Player("Florian", "Grognak le barbare", new Adventurer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            try {
                p.addXp(-20);

            } catch (IllegalArgumentException e) {
                assertEquals(0, p.getXp());
                return;
            }

            fail("Expected IllegalArgumentException to be thrown");

        }

        @Test
        @DisplayName("Impossible to have negative level")
        void testNegativeLevel() {
            Player p = new Player("Florian", "Grognak le barbare", new Adventurer(1), 100, new Inventory(TEST_MAX_WEIGHT));

        }

        @Test
        @DisplayName("Add XP without leveling up")
        void testAddXpWithoutLevelUp() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            assertFalse(p.addXp(9));
            assertEquals(9, p.getXp());
            assertEquals(1, p.retrieveLevel());
            assertEquals(0, p.inventory.getItems().size());
        }

        @Test
        @DisplayName("Add zero XP")
        void testAddZeroXp() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            assertFalse(p.addXp(0));
            assertEquals(0, p.getXp());
            assertEquals(0, p.inventory.getItems().size());
        }

        @Test
        @DisplayName("Reach level 2 at exactly 10 XP")
        void testLevel2Threshold() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            assertEquals(true, p.addXp(10));
            assertEquals(2, p.retrieveLevel());
            assertEquals(1, p.inventory.getItems().size());
            assertEquals(1, p.abilities.get("DEF").intValue());
            assertEquals(2, p.abilities.get("CHA").intValue());
        }

        @Test
        @DisplayName("Reach level 3 at exactly 27 XP")
        void testLevel3Threshold() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            p.addXp(26);
            assertEquals(2, p.retrieveLevel());
            assertEquals(true, p.addXp(1));
            assertEquals(27, p.getXp());
            assertEquals(3, p.retrieveLevel());
        }

        @Test
        @DisplayName("Reach level 4 at exactly 57 XP")
        void testLevel4Threshold() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            p.addXp(56);
            assertEquals(3, p.retrieveLevel());
            assertEquals(true, p.addXp(1));
            assertEquals(57, p.getXp());
            assertEquals(4, p.retrieveLevel());
            assertEquals(2, p.abilities.get("DEF").intValue());
        }

        @Test
        @DisplayName("Reach level 5 at exactly 111 XP")
        void testLevel5Threshold() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            p.addXp(110);
            assertEquals(4, p.retrieveLevel());
            assertEquals(true, p.addXp(1));
            assertEquals(111, p.getXp());
            assertEquals(5, p.retrieveLevel());
            assertEquals(4, p.abilities.get("ATK").intValue());
        }

        @Test
        @DisplayName("Maximum level stays at 5")
        void testMaximumLevel() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            p.addXp(111);
            assertFalse(p.addXp(20));
            assertEquals(131, p.getXp());
            assertEquals(5, p.retrieveLevel());
            assertEquals(1, p.inventory.getItems().size());
        }

        @Test
        @DisplayName("Leveling up with a full inventory preserves progression")
        void testLevelUpWithFullInventory() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(0));

            assertEquals(true, p.addXp(10));
            assertEquals(10, p.getXp());
            assertEquals(2, p.retrieveLevel());
            assertEquals(1, p.abilities.get("DEF").intValue());
            assertEquals(2, p.abilities.get("CHA").intValue());
            assertEquals(0, p.inventory.getItems().size());
        }

    }

    @Nested
    @DisplayName("Inventory and sales")
    class InventoryTests {
        @Test
        @DisplayName("Impossible to have negative inventory size")
        void testNegativeInventorySize() {
            Player p = new Player("Florian", "Grognak le barbare", new Adventurer(1), 100, new Inventory(TEST_MAX_WEIGHT));

        }

        @Test
        @DisplayName("Impossible to have duplicate items in inventory")
        void testDuplicateItemsInInventory() {
            Inventory inventory = new Inventory(TEST_MAX_WEIGHT);
            inventory.addItem(new Item("Item 1", "", 100, 10));
            inventory.addItem(new Item("Item 1", "", 100, 10));
            try {
                new Player("Florian", "Grognak le barbare", new Adventurer(1), 100, inventory);
            } catch (IllegalArgumentException e) {
                return;
            }
            fail("Expected IllegalArgumentException to be thrown");
        }

        @Test
        @DisplayName("Player rejects an item exceeding inventory capacity")
        void testPlayerInventoryCapacity() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(100));
            Item item = new Item("Sword", "", 101, 20);

            assertFalse(p.addItem(item));
            assertEquals(0, p.inventory.getItems().size());
        }

        @Test
        @DisplayName("Sell an inventory item")
        void testSellItem() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            Item item = new Item("Potion", "", 250, 20);
            p.addItem(item);

            assertEquals(true, p.sell(item));
            assertEquals(120, p.money.intValue());
            assertEquals(0, p.inventory.getItems().size());
            assertEquals(0, p.inventory.getCurrentWeight());
        }

        @Test
        @DisplayName("Selling an absent item leaves the player unchanged")
        void testSellAbsentItem() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(0));
            Item ownedItem = new Item("Sword", "", 750, 30);
            p.addItem(ownedItem);

            assertFalse(p.sell(new Item("Potion", "", 250, 20)));
            assertEquals(100, p.money.intValue());
            assertEquals(1, p.inventory.getItems().size());
            assertEquals(ownedItem, p.inventory.getItems().get(0));
            assertEquals(750, p.inventory.getCurrentWeight());
        }

        @Test
        @DisplayName("An item cannot be sold twice after removal")
        void testSellItemTwice() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            Item item = new Item("Potion", "", 250, 20);
            p.addItem(item);

            assertEquals(true, p.sell(item));
            assertFalse(p.sell(item));
            assertEquals(120, p.money.intValue());
            assertEquals(0, p.inventory.getItems().size());
        }

        @Test
        @DisplayName("Impossible to sell a null item")
        void testSellNullItem() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));

            assertThrows(IllegalArgumentException.class, () -> p.sell(null));
            assertEquals(100, p.money.intValue());
        }

        @Test
        @DisplayName("An overflowing sale preserves money and inventory")
        void testSellMoneyOverflow() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(0));
            Item item = new Item("Potion", "", 250, 20);
            p.addItem(item);

            assertThrows(ArithmeticException.class, () -> p.sell(item));
            assertEquals(Integer.MAX_VALUE, p.money.intValue());
            assertEquals(1, p.inventory.getItems().size());
            assertEquals(item, p.inventory.getItems().get(0));
        }

    }

    @Nested
    @DisplayName("RPG classes and stats")
    class RpgClassTests {
        @Test
        @DisplayName("Impossible to have negative stats")
        void testNegativeStats() {

            Player p = new Player("Florian", "Grognak le barbare", new Adventurer(1), 100, new Inventory(TEST_MAX_WEIGHT));
        }

        @Test
        @DisplayName("Create a Dwarf")
        void testDwarfClass() {
            Player p = new Player("Florian", "Grognak", new Dwarf(1), 100, new Inventory(TEST_MAX_WEIGHT));
            assertEquals("DWARF", p.getAvatarClass());
            assertEquals(4, p.abilities.get("ALC").intValue());
        }

    }

    @Nested
    @DisplayName("End-of-turn update")
    class EndOfTurnTests {
        @Test
        @DisplayName("UpdatePlayer ArcherLevel")
        void testUpdatePlayerArcherLevel() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            p.healthpoints = 100;
            p.currenthealthpoints = 5;
            p.addXp(20);
            assertEquals(20, p.getXp());
            assertEquals("ARCHER", p.getAvatarClass());
            assertEquals(2, p.retrieveLevel());
            UpdatePlayer.majFinDeTour(p);
            assertEquals(6, p.currenthealthpoints);
        }

    }

}
