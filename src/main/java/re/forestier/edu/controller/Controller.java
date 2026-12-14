package re.forestier.edu.controller;

import re.forestier.edu.player.Player;

/**
 * Coordinates player updates at the end of a turn.
 * this class keeps the legacy's logic of the game
 */
public final class Controller {

    /**
     * Applies the player's end-of-turn health recovery.
     *
     * @param player the player to update
     */
    public void updateAtEndOfTurn(Player player) {
        int currentHealth = player.getHealthPoints();
        if (currentHealth == 0 || currentHealth >= player.getMaxHealthPoints() / 2) {
            return;
        }

        switch (player.getAvatarClass()) {
            case "DWARF":
                if (hasItem(player, "Holy Elixir")) {
                    player.heal(1);
                }
                player.heal(1);
                break;
            case "ARCHER":
                player.heal(1);
                if (hasItem(player, "Magic Bow")) {
                    int bonus = Math.max(0, player.getHealthPoints() / 8 - 1);
                    player.heal(bonus);
                }
                break;
            case "ADVENTURER":
                player.heal(2);
                if (player.retrieveLevel() < 3) {
                    player.removeHealth(1);
                }
                break;
            default:
                break;
        }
    }

    private boolean hasItem(Player player, String itemName) {
        return player.inventory.getItems().stream()
                .anyMatch(item -> item.getName().equals(itemName));
    }
}
