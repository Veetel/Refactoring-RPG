package re.forestier.edu;

import java.util.ArrayList;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import java.util.Map;

import re.forestier.edu.rpg.UpdatePlayer;
import re.forestier.edu.rpg.Player;

public class UnitTests {

    private static final String[] CLASSES = { "ADVENTURER", "ARCHER", "DWARF" };

    private Player newPlayer(String avatarClass, int money) {
        return new Player("Florian", "Grognak le barbare", avatarClass, money, new ArrayList<>());
    }

    @Test
    @DisplayName("Sample test")
    void testPlayerName() {
        Player player = new Player("Florian", "Grognak le barbare", "ADVENTURER", 100, new ArrayList<>());
        assertThat(player.playerName, is("Florian"));
    }

    @Test
    @DisplayName("Impossible to have negative money")
    void testNegativeMoney() {
        Player p = new Player("Florian", "Grognak le barbare", "ADVENTURER", 100, new ArrayList<>());

        try {
            p.removeMoney(200);
        } catch (IllegalArgumentException e) {
            return;
        }
        fail();
    }

    @Test
    @DisplayName("Impossible to have negative health")
    void testNegativeHealth() {
        Player p = new Player("Florian", "Grognak le barbare", "ADVENTURER", 100, new ArrayList<>());
        try {
            p.removeHealth(200);
        } catch (IllegalArgumentException e) {
            return;
        }
        fail();
    }

    @Test
    @DisplayName("Impossible to have negative XP")
    void testNegativeXP() {
        Player p = new Player("Florian", "Grognak le barbare", "ADVENTURER", 100, new ArrayList<>());
        try {
            p.addXp(-20);
        } catch (IllegalArgumentException e) {
            return;
        }
        fail();
    }

    @Test
    @DisplayName("Impossible to have negative level")
    void testNegativeLevel() {
        Player p = new Player("Florian", "Grognak le barbare", "ADVENTURER", 100, new ArrayList<>());

    }

    @Test
    @DisplayName("Impossible to have negative inventory size")
    void testNegativeInventorySize() {
        Player p = new Player("Florian", "Grognak le barbare", "ADVENTURER", 100, new ArrayList<>());

    }

    @Test
    @DisplayName("Impossible to have negative stats")
    void testNegativeStats() {

        Player p = new Player("Florian", "Grognak le barbare", "ADVENTURER", 100, new ArrayList<>());
    }

    @Test
    @DisplayName("Impossible to have duplicate items in inventory")
    void testDuplicateItemsInInventory() {
        ArrayList<String> inventory = new ArrayList<>();
        inventory.add("Item 1");
        inventory.add("Item 1");
        try {
            Player p = new Player("Florian", "Grognak le barbare", "ADVENTURER", 100, inventory);
        } catch (IllegalArgumentException e) {
            return;
        }
        fail("Expected IllegalArgumentException to be thrown");
    }

    @Test
    @DisplayName("Impossible to have invalid player class")
    void testInvalidPlayerClass() {
        assertThrows(IllegalArgumentException.class,
                () -> new Player("Florian", "Grognak le barbare", null, 100, new ArrayList<>()));
    }

    @Test
    @DisplayName("Unsupported player class is rejected")
    void testUnsupportedPlayerClass() {
        assertThrows(IllegalArgumentException.class,
                () -> new Player("Florian", "Grognak le barbare", "INCONNUE", 100, new ArrayList<>()));
    }

    @Test
    @DisplayName("Impossible to have invalid player name")
    void testInvalidPlayerName() {
        try {
            Player p = new Player("", "Grognak le barbare", "ADVENTURER", 100, new ArrayList<>());
        } catch (IllegalArgumentException e) {
            return;
        }
        fail("Expected IllegalArgumentException to be thrown");
    }

    @Test
    @DisplayName("Addxp problem")
    void testAddXp() {
        Player p = new Player("Florian", "Grognak le barbare", "ADVENTURER", 100, new ArrayList<>());
        p.addXp(20);
        assertEquals(20, p.getXp());
    }

    @Test
    @DisplayName("Addxp negative problem")
    void testAddXpNegative() {
        Player p = new Player("Florian", "Grognak le barbare", "ADVENTURER", 100, new ArrayList<>());
        try {
            p.addXp(-20);

        } catch (IllegalArgumentException e) {
            assertEquals(0, p.getXp());
            return;
        }

        fail("Expected IllegalArgumentException to be thrown");

    }

    @Test
    @DisplayName("UpdatePlayer ArcherLevel")
    void testUpdatePlayerArcherLevel() {
        Player p = new Player("Florian", "Grognak le barbare", "ARCHER", 100, new ArrayList<>());
        p.healthpoints = 100;
        p.currenthealthpoints = 5;
        p.addXp(20);
        assertEquals(20, p.getXp());
        assertEquals("ARCHER", p.getAvatarClass());
        assertEquals(2, p.retrieveLevel());
        UpdatePlayer.majFinDeTour(p);
        assertEquals(6, p.currenthealthpoints);
    }

    @Test
    @DisplayName("Add money")
    void testAddMoney() {
        Player p = newPlayer("ARCHER", 100);
        p.addMoney(20);
        assertEquals(120, p.money.intValue());
    }

    @Test
    @DisplayName("Add zero money")
    void testAddZeroMoney() {
        Player p = newPlayer("ARCHER", 100);
        p.addMoney(0);
        assertEquals(100, p.money.intValue());
    }

    @Test
    @DisplayName("Impossible to add negative money")
    void testAddNegativeMoney() {
        Player p = newPlayer("ARCHER", 100);
        assertThrows(IllegalArgumentException.class, () -> p.addMoney(-1));
        assertEquals(100, p.money.intValue());
    }

    @Test
    @DisplayName("Remove money")
    void testRemoveMoney() {
        Player p = newPlayer("ARCHER", 100);
        p.removeMoney(20);
        assertEquals(80, p.money.intValue());
    }

    @Test
    @DisplayName("Remove all money")
    void testRemoveAllMoney() {
        Player p = newPlayer("ARCHER", 100);
        p.removeMoney(100);
        assertEquals(0, p.money.intValue());
    }

    @Test
    @DisplayName("Remove health")
    void testRemoveHealth() {
        Player p = newPlayer("ARCHER", 100);
        p.currenthealthpoints = 50;
        p.removeHealth(20);
        assertEquals(30, p.currenthealthpoints);
    }

    @Test
    @DisplayName("Remove all health")
    void testRemoveAllHealth() {
        Player p = newPlayer("ARCHER", 100);
        p.currenthealthpoints = 50;
        p.removeHealth(50);
        assertEquals(0, p.currenthealthpoints);
    }

    @Test
    @DisplayName("Add XP without leveling up")
    void testAddXpWithoutLevelUp() {
        Player p = newPlayer("ARCHER", 100);
        assertFalse(p.addXp(9));
        assertEquals(9, p.getXp());
        assertEquals(1, p.retrieveLevel());
        assertEquals(0, p.inventory.size());
    }

    @Test
    @DisplayName("Add zero XP")
    void testAddZeroXp() {
        Player p = newPlayer("ARCHER", 100);
        assertFalse(p.addXp(0));
        assertEquals(0, p.getXp());
        assertEquals(0, p.inventory.size());
    }

    @Test
    @DisplayName("Reach level 2 at exactly 10 XP")
    void testLevel2Threshold() {
        Player p = newPlayer("ARCHER", 100);
        assertEquals(true, p.addXp(10));
        assertEquals(2, p.retrieveLevel());
        assertEquals(1, p.inventory.size());
        assertEquals(1, p.abilities.get("DEF").intValue());
        assertEquals(2, p.abilities.get("CHA").intValue());
    }

    @Test
    @DisplayName("Reach level 3 at exactly 27 XP")
    void testLevel3Threshold() {
        Player p = newPlayer("ARCHER", 100);
        p.addXp(26);
        assertEquals(2, p.retrieveLevel());
        assertEquals(true, p.addXp(1));
        assertEquals(27, p.getXp());
        assertEquals(3, p.retrieveLevel());
    }

    @Test
    @DisplayName("Reach level 4 at exactly 57 XP")
    void testLevel4Threshold() {
        Player p = newPlayer("ARCHER", 100);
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
        Player p = newPlayer("ARCHER", 100);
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
        Player p = newPlayer("ARCHER", 100);
        p.addXp(111);
        assertFalse(p.addXp(20));
        assertEquals(131, p.getXp());
        assertEquals(5, p.retrieveLevel());
        assertEquals(1, p.inventory.size());
    }

    @Test
    @DisplayName("Impossible to start with negative money")
    void testNegativeInitialMoney() {
        assertThrows(IllegalArgumentException.class,
                () -> newPlayer("ARCHER", -1));
    }

    @Test
    @DisplayName("Starting with zero money is allowed")
    void testZeroInitialMoney() {
        Player p = newPlayer("ARCHER", 0);
        assertEquals(0, p.money.intValue());
    }

    @Test
    @DisplayName("Impossible to have a null inventory")
    void testNullInventory() {
        assertThrows(IllegalArgumentException.class, () -> new Player("Florian", "Grognak", "ARCHER", 100, null));
    }

    @Test
    @DisplayName("Impossible to have a null player name")
    void testNullPlayerName() {
        assertThrows(IllegalArgumentException.class,
                () -> new Player(null, "Grognak", "ARCHER", 100, new ArrayList<>()));
    }

    @Test
    @DisplayName("Impossible to have a null avatar name")
    void testNullAvatarName() {
        assertThrows(IllegalArgumentException.class,
                () -> new Player("Florian", null, "ARCHER", 100, new ArrayList<>()));
    }

    @Test
    @DisplayName("Impossible to have an empty avatar name")
    void testEmptyAvatarName() {
        assertThrows(IllegalArgumentException.class, () -> new Player("Florian", "", "ARCHER", 100, new ArrayList<>()));
    }

    @Test
    @DisplayName("Impossible to have an empty avatar class")
    void testEmptyAvatarClass() {
        assertThrows(IllegalArgumentException.class,
                () -> new Player("Florian", "Grognak", "", 100, new ArrayList<>()));
    }

    @Test
    @DisplayName("Create a Dwarf")
    void testDwarfClass() {
        Player p = newPlayer("DWARF", 100);
        assertEquals("DWARF", p.getAvatarClass());
        assertEquals(4, p.abilities.get("ALC").intValue());
    }

}
