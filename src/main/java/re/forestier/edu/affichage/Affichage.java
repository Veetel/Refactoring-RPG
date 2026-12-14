package re.forestier.edu.affichage;

import re.forestier.edu.player.Player;

public class Affichage {

    /**
     * Formats the player's details as plain text.
     *
     * @param player the player to display
     * @return the player's identity, level, abilities and inventory
     */
    public static String afficherJoueur(Player player) {
        StringBuilder result = new StringBuilder();

        result.append("Joueur ")
                .append(player.Avatar_name)
                .append(" joué par ")
                .append(player.playerName);

        result.append("\nNiveau : ")
                .append(player.retrieveLevel())
                .append(" (XP totale : ")
                .append(player.getXp())
                .append(")");

        result.append("\n\nCapacités :");
        player.abilities.forEach((name, level) -> result.append("\n   ")
                .append(name)
                .append(" : ")
                .append(level));

        result.append("\n\nInventaire :");
        player.inventory.getItems().forEach(item -> result.append("\n   ").append(item.getName()));

        return result.toString();
    }

    /**
     * Formats the player's details as Markdown.
     *
     * @param player the player to display
     * @return the player's identity, level, abilities and inventory in Markdown
     */
    public static String afficherJoueurMarkdown(Player player) {
        StringBuilder result = new StringBuilder();

        result.append("# Joueur ").append(player.Avatar_name);
        result.append("\n\nJoué par **").append(player.playerName).append("**");

        result.append("\n\n## Progression\n");
        result.append("\n* **Niveau :** ").append(player.retrieveLevel());
        result.append("\n* **XP totale :** ").append(player.getXp());

        result.append("\n\n## Capacités\n");
        player.abilities.forEach((name, level) -> result.append("\n* **")
                .append(name)
                .append(" :** ")
                .append(level));

        result.append("\n\n## Inventaire\n");
        player.inventory.getItems().forEach(item -> result.append("\n* ").append(item.getName()));

        return result.toString();
    }
}