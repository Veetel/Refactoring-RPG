package re.forestier.edu;

import static org.approvaltests.Approvals.verify;
import org.junit.jupiter.api.Test;

import re.forestier.edu.rpg.Affichage;
import re.forestier.edu.rpg.Player;
import re.forestier.edu.rpg.Inventory;
import re.forestier.edu.rpg.Item;
import re.forestier.edu.rpg.Adventurer;
import re.forestier.edu.rpg.Archer;

public class GlobalTest {

    private static final int TEST_MAX_WEIGHT = 10_000;

    @Test
    void testAffichageBase() {
        Player player = new Player("Florian", "Gnognak le Barbare", new Adventurer(1), 200, new Inventory(TEST_MAX_WEIGHT));
        player.addXp(20);
        for (Item item : player.inventory.getItems()) {
            player.inventory.removeItem(item);
        }

        verify(Affichage.afficherJoueur(player));
    }

    @Test
    void testAffichageWithInventory() {
        Player player = new Player("Florian", "Gnognak le Barbare", new Adventurer(1), 200, new Inventory(TEST_MAX_WEIGHT));
        player.addXp(20);
        for (Item item : player.inventory.getItems()) {
            player.inventory.removeItem(item);
        }
        player.addItem(new Item("Potion de soin", "", 250, 20));
        player.addItem(new Item("Epée en bois", "", 750, 30));

        verify(Affichage.afficherJoueur(player));
    }

    @Test
    void testAffichageMarkdownBase() {
        Player player = new Player(
                "Florian", "Gnognak le Barbare",
                new Archer(1), 200, new Inventory(TEST_MAX_WEIGHT));

        verify(Affichage.afficherJoueurMarkdown(player));
    }

    @Test
    void testAffichageMarkdownWithInventory() {
        Player player = new Player(
                "Florian", "Gnognak le Barbare",
                new Archer(1), 200, new Inventory(TEST_MAX_WEIGHT));
        player.addItem(new Item("Potion de soin", "", 250, 20));
        player.addItem(new Item("Epée en bois", "", 750, 30));

        verify(Affichage.afficherJoueurMarkdown(player));
    }

}