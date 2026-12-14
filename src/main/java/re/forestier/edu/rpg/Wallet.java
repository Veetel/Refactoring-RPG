package re.forestier.edu.rpg;

/**
 * Handles changes to the player's money.
 */
final class Wallet {

    private int money;

    Wallet() {
        this.money = 0;
    }
    Wallet(int initialMoney) {
        if (initialMoney < 0) {
            throw new IllegalArgumentException("Initial money can't be negative!");
        }
        this.money = initialMoney;
    }

    /**
     * Removes money from player.
     *
     * @param player the player to update
     * @param amount the amount of money to remove
     * @throws IllegalArgumentException if the resulting balance is negative
     */
     void removeMoney(int amount) {
        if (this.money - amount < 0) {
            throw new IllegalArgumentException(
                    "Player can't have a negative money!"
            );
        }
        if (amount < 0) {
            throw new IllegalArgumentException("Amount can't be negative!");
        }

        this.money -= amount;
    }

    /**
     * Adds money to player.
     *
     * @param player the player to update
     * @param amount the amount of money to add; must be non-negative
     * @throws IllegalArgumentException if the amount is negative
     */
    void addMoney( int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount can't be negative!");
        }

        this.money += amount;
    }

    public int getAmount() {
        return this.money;
    }
}