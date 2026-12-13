package re.forestier.edu.rpg;

/**
 * Handles changes to the player's money.
 */
final class PlayerMoney {

    private PlayerMoney() {
    }

    /**
     * Removes money from player.
     *
     * @param player the player to update
     * @param amount the amount of money to remove
     * @throws IllegalArgumentException if the resulting balance is negative
     */
    static void removeMoney(Player player, int amount) {
        if (player.money - amount < 0) {
            throw new IllegalArgumentException(
                    "Player can't have a negative money!"
            );
        }
        if (amount < 0) {
            throw new IllegalArgumentException("Amount can't be negative!");
        }

        player.money -= amount;
    }

    /**
     * Adds money to player.
     *
     * @param player the player to update
     * @param amount the amount of money to add; must be non-negative
     * @throws IllegalArgumentException if the amount is negative
     */
    static void addMoney(Player player, int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount can't be negative!");
        }

        player.money += amount;
    }
}