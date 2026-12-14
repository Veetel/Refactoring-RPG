package re.forestier.edu.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import re.forestier.edu.inventory.Inventory;
import re.forestier.edu.inventory.Item;
import re.forestier.edu.player.Player;
import re.forestier.edu.rpgclasses.Adventurer;
import re.forestier.edu.rpgclasses.Archer;
import re.forestier.edu.rpgclasses.Dwarf;
import re.forestier.edu.rpgclasses.Goblin;
import re.forestier.edu.rpgclasses.RPGClass;

class ControllerTest {

    private static final int MAX_WEIGHT = 10_000;

    private final Controller controller = new Controller();

    private Player newPlayer(RPGClass avatarClass, int health) {
        Player player = new Player(
                "Florian", "Grognak le barbare", avatarClass, 100, new Inventory(MAX_WEIGHT));
        player.removeHealth(100 - health);
        return player;
    }

    @Test
    void archerRecoversOneHealthBelowHalf() {
        Player player = newPlayer(new Archer(1), 49);

        controller.updateAtEndOfTurn(player);

        assertEquals(50, player.getHealthPoints());
    }

    @Test
    void doesNotHealAtHalfHealth() {
        Player player = newPlayer(new Archer(1), 50);

        controller.updateAtEndOfTurn(player);

        assertEquals(50, player.getHealthPoints());
    }

    @Test
    void doesNotHealKnockedOutPlayer() {
        Player player = newPlayer(new Archer(1), 0);

        controller.updateAtEndOfTurn(player);

        assertEquals(0, player.getHealthPoints());
    }

    @Test
    void dwarfRecoversOneHealthWithoutHolyElixir() {
        Player player = newPlayer(new Dwarf(1), 20);

        controller.updateAtEndOfTurn(player);

        assertEquals(21, player.getHealthPoints());
    }

    @Test
    void dwarfGetsAdditionalHealthFromHolyElixir() {
        Player player = newPlayer(new Dwarf(1), 20);
        player.addItem(new Item("Holy Elixir", "", 0, 0));

        controller.updateAtEndOfTurn(player);

        assertEquals(22, player.getHealthPoints());
    }

    @Test
    void adventurerBelowLevelThreeRecoversOneHealth() {
        Player player = newPlayer(new Adventurer(1), 20);

        controller.updateAtEndOfTurn(player);

        assertEquals(21, player.getHealthPoints());
    }

    @Test
    void adventurerAtLevelThreeRecoversTwoHealth() {
        Player player = newPlayer(new Adventurer(1), 20);
        player.addXp(27);

        controller.updateAtEndOfTurn(player);

        assertEquals(22, player.getHealthPoints());
    }

    @Test
    void goblinDoesNotRecoverHealth() {
        Player player = newPlayer(new Goblin(1), 20);

        controller.updateAtEndOfTurn(player);

        assertEquals(20, player.getHealthPoints());
    }

    @Test
    void magicBowAddsItsHealthBasedBonusToArcherRecovery() {
        Player player = newPlayer(new Archer(1), 23);
        player.addItem(new Item("Magic Bow", "", 0, 0));

        controller.updateAtEndOfTurn(player);

        assertEquals(26, player.getHealthPoints());
    }

    @Test
    void magicBowNeverTurnsArcherRecoveryIntoHealthLoss() {
        Player player = newPlayer(new Archer(1), 5);
        player.addItem(new Item("Magic Bow", "", 0, 0));

        controller.updateAtEndOfTurn(player);

        assertEquals(6, player.getHealthPoints());
    }
}
