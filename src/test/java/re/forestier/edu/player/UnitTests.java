package re.forestier.edu.player;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;

import re.forestier.edu.controller.Controller;
import re.forestier.edu.inventory.Inventory;
import re.forestier.edu.inventory.Item;
import re.forestier.edu.rpgclasses.Adventurer;
import re.forestier.edu.rpgclasses.Archer;
import re.forestier.edu.rpgclasses.Dwarf;
import re.forestier.edu.rpgclasses.Goblin;
import re.forestier.edu.rpgclasses.RPGClass;
import re.forestier.edu.player.Player;

/**
 * 
 * UnitTests use the engineering software lesson (of Fichant Gwendoline) convention
 * assertThrow = cannot name
 * assertEquals = must name
 */
public class UnitTests {

    // Maximum carrying weight used by these tests, in grams (10 kg).
    private static final int TEST_MAX_WEIGHT = 10_000;


    private Player newPlayer(RPGClass avatarClass, int money) {
        return new Player("Florian", "Grognak le barbare", avatarClass, money, new Inventory(TEST_MAX_WEIGHT));
    }

    @Nested
    @DisplayName("Player creation and validation")
    class PlayerValidationTests {
        @Test
        @DisplayName("Must create a player with the provided name")
        void mustCreatePlayerWithName() {
            Player player = new Player("Florian", "Grognak le barbare",new Adventurer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            assertThat(player.playerName, is("Florian"));
        }
        @Test
        void cannotCreatePlayerWithNegativeMoney() {
            assertThrows(IllegalArgumentException.class, () -> new Player("Florian", "Grognak le barbare", new Adventurer(1), -1, new Inventory(TEST_MAX_WEIGHT)));
        }
        @Test
        void mustCreateWalletWithZeroMoney() {
            Wallet wallet = new Wallet();
            assertEquals(0, wallet.getAmount());
        }


        @Test
        void mustCreatePlayerWithAvatarClass() {
            Player player = new Player("Florian", "Grognak le barbare", new Adventurer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            Player player2 = new Player("Florian", "Grognak le barbare", new Dwarf(1), 100, new Inventory(TEST_MAX_WEIGHT));
            Player player3 = new Player("Florian", "Grognak le barbare", new Goblin(1), 100, new Inventory(TEST_MAX_WEIGHT));
            Player player4 = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            assertThat("Adventurer failed",player.getAvatarClass(), is("ADVENTURER"));
            assertThat("Dwarf failed",player2.getAvatarClass(), is("DWARF"));
            assertThat("Goblin failed",player3.getAvatarClass(), is("GOBLIN"));
            assertThat("Archer failed",player4.getAvatarClass(), is("ARCHER"));
        }

        @Test
        @DisplayName("Cannot create a player with negative initial money")
        void cannotCreatePlayerWithNegativeInitialMoney() {
            assertThrows(IllegalArgumentException.class,
                    () ->  new Player("Florian", "Grognak le barbare", new Archer(1), -1, new Inventory(TEST_MAX_WEIGHT)));
        }

        @Test
        @DisplayName("Must allow zero initial money")
        void mustAllowZeroInitialMoney() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 0, new Inventory(TEST_MAX_WEIGHT));
            assertEquals(0, p.getAmount());
        }

        @Test
        @DisplayName("Cannot create a player with a null inventory")
        void cannotCreatePlayerWithNullInventory() {
            assertThrows(IllegalArgumentException.class, () -> new Player("Florian", "Grognak", new Archer(1), 100, null));
        }

        @Test
        @DisplayName("Cannot create a player with a null player name")
        void cannotCreatePlayerWithNullPlayerName() {
            assertThrows(IllegalArgumentException.class,
                    () -> new Player(null, "Grognak", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT)));
        }

        @Test
        @DisplayName("Cannot create a player with a null avatar name")
        void cannotCreatePlayerWithNullAvatarName() {
            assertThrows(IllegalArgumentException.class,
                    () -> new Player("Florian", null, new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT)));
        }

        @Test
        @DisplayName("Cannot create a player with an empty avatar name")
        void cannotCreatePlayerWithEmptyAvatarName() {
            assertThrows(IllegalArgumentException.class,
                    () -> new Player("Florian", "", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT)));
        }

        @Test
        @DisplayName("Cannot create a player with a null avatar class")
        void cannotCreatePlayerWithNullAvatarClass() {
            assertThrows(IllegalArgumentException.class,
                    () -> new Player("Florian", "Grognak", null, 100, new Inventory(TEST_MAX_WEIGHT)));
        }

        @Test
        @DisplayName("Cannot create a player with a null class")
        void cannotCreatePlayerWithNullClass() {
            assertThrows(IllegalArgumentException.class,
                    () -> new Player("Florian", "Grognak le barbare", null, 100, new Inventory(TEST_MAX_WEIGHT)));
        }

        @Test
        @DisplayName("Cannot create a player with an unsupported class")
        void cannotCreatePlayerWithUnsupportedClass() {
            assertThrows(IllegalArgumentException.class,
                    () -> new Player("Florian", "Grognak le barbare", null, 100, new Inventory(TEST_MAX_WEIGHT)));
        }

        @Test
        @DisplayName("Must reject an invalid player name")
        void mustRejectInvalidPlayerName() {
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
        @DisplayName("Cannot remove money with a negative amount")
        void cannotRemoveMoneyWithNegativeAmount() {
            Player p = new Player("Florian", "Grognak le barbare", new Adventurer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            assertThrows(IllegalArgumentException.class, () -> p.removeMoney(-1));
        }

        @Test
        @DisplayName("Must reject removing more money than available")
        void mustRejectExcessiveMoneyRemoval() {
            Player p = new Player("Florian", "Grognak le barbare", new Adventurer(1), 100, new Inventory(TEST_MAX_WEIGHT));

            try {
                p.removeMoney(200);
            } catch (IllegalArgumentException e) {
                return;
            }
            fail();
        }

        @Test
        @DisplayName("Must add money")
        void mustAddMoney() {
            Player p = newPlayer(new Archer(1), 100);
            p.addMoney(20);
            assertEquals(120, p.getAmount());
        }

        @Test
        @DisplayName("Must keep the balance unchanged when adding zero money")
        void mustKeepBalanceWhenAddingZeroMoney() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            p.addMoney(0);
            assertEquals(100, p.getAmount());
        }

        @Test
        @DisplayName("Cannot add negative money")
        void cannotAddNegativeMoney() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            assertThrows(IllegalArgumentException.class, () -> p.addMoney(-1));
            assertEquals(100, p.getAmount());
        }

        @Test
        @DisplayName("Must remove money")
        void mustRemoveMoney() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            p.removeMoney(20);
            assertEquals(80, p.getAmount());
        }

        @Test
        @DisplayName("Must allow removing the full balance")
        void mustAllowRemovingFullBalance() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            p.removeMoney(100);
            assertEquals(0, p.getAmount());
        }

    }

    @Nested
    @DisplayName("Health operations")
    class HealthTests {

        @Test
        @DisplayName("Cannot remove health with a negative amount")
        void cannotRemoveHealthWithNegativeAmount() {
            Player p = new Player("Florian", "Grognak le barbare", new Adventurer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            assertThrows(IllegalArgumentException.class, () -> p.removeHealth(-1));
        }

        @Test
        @DisplayName("Must reject removing more health than current")
        void mustRejectExcessiveHealthRemoval() {
            Player p = new Player("Florian", "Grognak le barbare", new Adventurer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            try {
                p.removeHealth(200);
            } catch (IllegalArgumentException e) {
                return;
            }
            fail();
        }

        @Test
        @DisplayName("Must remove health")
        void mustRemoveHealth() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            p.heal();
            p.removeHealth(50);

            p.removeHealth(20);
            assertEquals(30, p.getHealthPoints());
        }

        @Test
        @DisplayName("Must allow removing all health")
        void mustAllowRemovingAllHealth() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            p.removeHealth(50);
            p.removeHealth(50);
            assertEquals(0, p.getHealthPoints());
        }

    }

    @Nested
    @DisplayName("Experience and progression")
    class ProgressionTests {
        @Test
        @DisplayName("Must reject negative XP")
        void mustRejectNegativeXp() {
            Player p = new Player("Florian", "Grognak le barbare", new Adventurer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            try {
                p.addXp(-20);
            } catch (IllegalArgumentException e) {
                return;
            }
            fail();
        }

        @Test
        @DisplayName("Must add XP")
        void mustAddXp() {
            Player p = new Player("Florian", "Grognak le barbare", new Adventurer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            p.addXp(20);
            assertEquals(20, p.getXp());
        }

        @Test
        @DisplayName("Must reject a negative XP gain")
        void mustRejectNegativeXpGain() {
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
        @DisplayName("Must reject a negative level")
        void cannotCreateWithNegativeLevel() {
            assertThrows(IllegalArgumentException.class ,()-> new Player("Florian", "Grognak le barbare", new Adventurer(-1), 100, new Inventory(TEST_MAX_WEIGHT)));
            assertThrows(IllegalArgumentException.class ,()-> new Player("Florian", "Grognak le barbare", new Archer(-1), 100, new Inventory(TEST_MAX_WEIGHT)));
            assertThrows(IllegalArgumentException.class ,()-> new Player("Florian", "Grognak le barbare", new Dwarf(-1), 100, new Inventory(TEST_MAX_WEIGHT)));
        }

        @Test
        @DisplayName("Must not level up below the XP threshold")
        void mustNotLevelUpBelowThreshold() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            assertFalse(p.addXp(9));
            assertEquals(9, p.getXp());
            assertEquals(1, p.retrieveLevel());
            assertEquals(0, p.inventory.getItems().size());
        }

        @Test
        @DisplayName("Must not level up when adding zero XP")
        void mustNotLevelUpWhenAddingZeroXp() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            assertFalse(p.addXp(0));
            assertEquals(0, p.getXp());
            assertEquals(0, p.inventory.getItems().size());
        }

        @Test
        @DisplayName("Must reach level 2 at exactly 10 XP")
        void mustReachLevel2At10Xp() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            assertEquals(true, p.addXp(10));
            assertEquals(2, p.retrieveLevel());
            assertEquals(1, p.inventory.getItems().size());
            assertEquals(1, p.abilities.get("DEF").intValue());
            assertEquals(2, p.abilities.get("CHA").intValue());
        }

        @Test
        @DisplayName("Must reach level 3 at exactly 27 XP")
        void mustReachLevel3At27Xp() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            p.addXp(26);
            assertEquals(2, p.retrieveLevel());
            assertEquals(true, p.addXp(1));
            assertEquals(27, p.getXp());
            assertEquals(3, p.retrieveLevel());
        }

        @Test
        @DisplayName("Must reach level 4 at exactly 57 XP")
        void mustReachLevel4At57Xp() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            p.addXp(56);
            assertEquals(3, p.retrieveLevel());
            assertEquals(true, p.addXp(1));
            assertEquals(57, p.getXp());
            assertEquals(4, p.retrieveLevel());
            assertEquals(2, p.abilities.get("DEF").intValue());
        }

        @Test
        @DisplayName("Must reach level 5 at exactly 111 XP")
        void mustReachLevel5At111Xp() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            p.addXp(110);
            assertEquals(4, p.retrieveLevel());
            assertEquals(true, p.addXp(1));
            assertEquals(111, p.getXp());
            assertEquals(5, p.retrieveLevel());
            assertEquals(4, p.abilities.get("ATK").intValue());
        }

        @Test
        @DisplayName("Must remain at level 5 after further XP")
        void mustRemainAtLevel5AfterFurtherXp() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            p.addXp(111);
            assertFalse(p.addXp(20));
            assertEquals(131, p.getXp());
            assertEquals(5, p.retrieveLevel());
            assertEquals(1, p.inventory.getItems().size());
        }

        @Test
        @DisplayName("Must preserve progression with a full inventory")
        void mustProgressWithFullInventory() {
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
        @DisplayName("Must reject a negative inventory capacity")
        void cannotHavetNegativeInventoryCapacity() {
            assertThrows(IllegalArgumentException.class , () ->  new Player("Florian", "Grognak le barbare", new Adventurer(1), 100, new Inventory(-1)));

        }

        @Test
        @DisplayName("Must reject duplicate items in inventory")
        void mustRejectDuplicateInventoryItems() {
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
        @DisplayName("Must accept items that differ in any duplicate property")
        void mustAcceptNonDuplicateItemsWithMatchingProperties() {
            Inventory inventory = new Inventory(TEST_MAX_WEIGHT);
            inventory.addItem(new Item("Potion", "Health", 10, 5));
            inventory.addItem(new Item("Sword", "Health", 10, 5));
            Player player = new Player("Florian", "Grognak le barbare", new Adventurer(1), 100, inventory);
            assertEquals("Florian", player.playerName);

            inventory = new Inventory(TEST_MAX_WEIGHT);
            inventory.addItem(new Item("Potion", "Health", 10, 5));
            inventory.addItem(new Item("Potion", "Mana", 10, 5));
            player = new Player("Florian", "Grognak le barbare", new Adventurer(1), 100, inventory);
            assertEquals("Florian", player.playerName);

            inventory = new Inventory(TEST_MAX_WEIGHT);
            inventory.addItem(new Item("Potion", "Health", 10, 5));
            inventory.addItem(new Item("Potion", "Health", 11, 5));
            player = new Player("Florian", "Grognak le barbare", new Adventurer(1), 100, inventory);
            assertEquals("Florian", player.playerName);

            inventory = new Inventory(TEST_MAX_WEIGHT);
            inventory.addItem(new Item("Potion", "Health", 10, 5));
            inventory.addItem(new Item("Potion", "Health", 10, 6));
            player = new Player("Florian", "Grognak le barbare", new Adventurer(1), 100, inventory);
            assertEquals("Florian", player.playerName);
        }

        @Test
        @DisplayName("Must reject an item exceeding inventory capacity")
        void mustRejectItemAboveInventoryCapacity() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(100));
            Item item = new Item("Sword", "", 101, 20);

            assertFalse(p.addItem(item));
            assertEquals(0, p.inventory.getItems().size());
        }

        @Test
        @DisplayName("Must sell an item from the inventory")
        void mustSellInventoryItem() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            Item item = new Item("Potion", "", 250, 20);
            p.addItem(item);

            assertEquals(true, p.sell(item));
            assertEquals(120, p.getAmount());
            assertEquals(0, p.inventory.getItems().size());
            assertEquals(0, p.inventory.getCurrentWeight());
        }

        @Test
        @DisplayName("Must leave the player unchanged when selling an absent item")
        void mustLeavePlayerUnchangedWhenSellingAbsentItem() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(750));
            Item ownedItem = new Item("Sword", "", 750, 30);
            assertTrue(p.addItem(ownedItem));

            assertFalse(p.sell(new Item("Potion", "", 250, 20)));
            assertEquals(100, p.getAmount());
            assertEquals(1, p.inventory.getItems().size());
            assertEquals(ownedItem, p.inventory.getItems().get(0));
            assertEquals(750, p.inventory.getCurrentWeight());
        }

        @Test
        @DisplayName("Must not sell an item twice")
        void mustNotSellAnItemTwice() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            Item item = new Item("Potion", "", 250, 20);
            p.addItem(item);

            assertEquals(true, p.sell(item));
            assertFalse(p.sell(item));
            assertEquals(120, p.getAmount());
            assertEquals(0, p.inventory.getItems().size());
        }

        @Test
        @DisplayName("Cannot sell a null item")
        void cannotSellNullItem() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));

            assertThrows(IllegalArgumentException.class, () -> p.sell(null));
            assertEquals(100, p.getAmount());
        }

        @Test
        @DisplayName("Cannot sell an item when credit would overflow")
        void cannotSellWhenCreditWouldOverflow() {
            int initialBalance = Integer.MAX_VALUE - 10;
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), initialBalance, new Inventory(250));
            Item item = new Item("Potion", "", 250, 20);
            assertTrue(p.addItem(item));

            assertThrows(ArithmeticException.class, () -> p.sell(item));
            assertEquals(initialBalance, p.getAmount());
            assertEquals(1, p.inventory.getItems().size());
            assertEquals(item, p.inventory.getItems().get(0));
        }

    }

    @Nested
    @DisplayName("RPG classes and stats")
    class RpgClassTests {


        @Test
        @DisplayName("Must create a player with the Dwarf class")
        void mustCreatePlayerWithDwarfClass() {
            Player p = new Player("Florian", "Grognak", new Dwarf(1), 100, new Inventory(TEST_MAX_WEIGHT));
            assertEquals("DWARF", p.getAvatarClass());
            assertEquals(4, p.abilities.get("ALC").intValue());
        }

    }

    @Nested
    @DisplayName("End-of-turn update")
    class EndOfTurnTests {
        @Test
        @DisplayName("Must update Archer health at end of turn")
        void mustUpdateArcherAtEndOfTurn() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            p.removeHealth(95);
            p.addXp(20);
            assertEquals(20, p.getXp());
            assertEquals("ARCHER", p.getAvatarClass());
            assertEquals(2, p.retrieveLevel());
            new Controller().updateAtEndOfTurn(p);
            assertEquals(6, p.getHealthPoints());
        }

    }
    @Nested
    class PlayerStatus{
        @Test
        void mustBeKO() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            p.removeHealth(100);
            assertTrue(p.isKO());
        }
        @Test
        void mustNotBeKO() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            p.removeHealth(50);
            assertFalse(p.isKO()); 
        }
        @Test
        void mustReturnRPGClass() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            assertTrue(p.getRPGClass() instanceof Archer);
        }

        @Test
        void mustReturnMaxHealthPointsAfterHealingMuchThanMaxHealthPoints() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            p.heal(1000);
            assertEquals(p.getMaxHealthPoints(), p.getHealthPoints());
        }
        
        @Test
        void mustReturnMaxHealthPointsAfterHealing() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            p.removeHealth(50);
            p.heal(30);
            assertEquals(80, p.getHealthPoints());
        }
        @Test
        void cannotHealWithNegativeAmount() {
            Player p = new Player("Florian", "Grognak le barbare", new Archer(1), 100, new Inventory(TEST_MAX_WEIGHT));
            assertThrows(IllegalArgumentException.class, () -> p.heal(-10));
        }
    }

}
