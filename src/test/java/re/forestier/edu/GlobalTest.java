package re.forestier.edu;

import static org.approvaltests.Approvals.verify;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import re.forestier.edu.affichage.Affichage;
import re.forestier.edu.inventory.Inventory;
import re.forestier.edu.inventory.Item;
import re.forestier.edu.player.Player;
import re.forestier.edu.rpgclasses.Adventurer;
import re.forestier.edu.rpgclasses.Archer;

public class GlobalTest {

    private static final int TEST_MAX_WEIGHT = 10_000;

    @Test
    @DisplayName("Must display a player as text")
    void mustDisplayPlayerAsText() {
        Player player = new Player("Florian", "Gnognak le Barbare", new Adventurer(1), 200, new Inventory(TEST_MAX_WEIGHT));
        player.addXp(20);
        for (Item item : player.inventory.getItems()) {
            player.inventory.removeItem(item);
        }

        verify(Affichage.afficherJoueur(player));
    }

    @Test
    @DisplayName("Must display a player with inventory as text")
    void mustDisplayPlayerWithInventoryAsText() {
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
    @DisplayName("Must display a player as Markdown")
    void mustDisplayPlayerAsMarkdown() {
        Player player = new Player(
                "Florian", "Gnognak le Barbare",
                new Archer(1), 200, new Inventory(TEST_MAX_WEIGHT));

        verify(Affichage.afficherJoueurMarkdown(player));
    }

    @Test
    @DisplayName("Must display a player with inventory as Markdown")
    void mustDisplayPlayerWithInventoryAsMarkdown() {
        Player player = new Player(
                "Florian", "Gnognak le Barbare",
                new Archer(1), 200, new Inventory(TEST_MAX_WEIGHT));
        player.addItem(new Item("Potion de soin", "", 250, 20));
        player.addItem(new Item("Epée en bois", "", 750, 30));

        verify(Affichage.afficherJoueurMarkdown(player));
    }

}