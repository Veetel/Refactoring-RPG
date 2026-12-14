package re.forestier.edu;

import re.forestier.edu.affichage.Affichage;
import re.forestier.edu.inventory.Inventory;
import re.forestier.edu.player.Player;
import re.forestier.edu.rpgclasses.Dwarf;


public class Main {
    // Maximum carrying weight for the example player, in grams (10 kg).
    private static final int EXAMPLE_MAX_WEIGHT = 10_000;
    public static void main(String[] args) {
        Player firstPlayer = new Player("Florian", "Ruzberg de Rivehaute", new Dwarf(1), 200, new Inventory(EXAMPLE_MAX_WEIGHT));
        firstPlayer.addMoney(400);

        firstPlayer.addXp( 15);
        System.out.println(Affichage.afficherJoueur(firstPlayer));
        System.out.println("------------------");
        firstPlayer.addXp( 20);
        System.out.println(Affichage.afficherJoueur(firstPlayer));
    }
}