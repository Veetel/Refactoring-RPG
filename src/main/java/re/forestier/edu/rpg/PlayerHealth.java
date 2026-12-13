package re.forestier.edu.rpg;

/**
 * Handles changes to the player's health points.
 */
final class PlayerHealth {

    private PlayerHealth() {
    }

    /**
     * Removes health points from player.
     *
     * @param player the player to update
     * @param amount the number of health points to remove
     * @throws IllegalArgumentException if the resulting health is negative
     */
    static void removeHealth(Player player, int amount) {
        if (player.currenthealthpoints - amount < 0) {
            throw new IllegalArgumentException(
                    "Player can't have a negative health!"
            );
        }
        if (amount < 0) {
            throw new IllegalArgumentException("Amount can't be negative!");
        }

        player.currenthealthpoints -= amount;
    }
}