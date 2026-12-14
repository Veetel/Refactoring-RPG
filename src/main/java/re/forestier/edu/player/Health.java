package re.forestier.edu.player;

/**
 * Handles changes to the player's health points.
 */
final class Health {
    int healthpointsMax;
    int currenthealthpoints;

    private Health() {
    }

    public Health(int hpmax) {
        this.healthpointsMax = hpmax;
        this.currenthealthpoints = hpmax;
    }

    /**
     * Removes health points from player.
     *
     * @param amount the number of health points to remove
     * @throws IllegalArgumentException if the resulting health is negative
     */
    void removeHealth(int amount) throws IllegalArgumentException {
        if (this.currenthealthpoints - amount < 0) {
            throw new IllegalArgumentException(
                    "Player can't have a negative health!"
            );
        }
        if (amount < 0) {
            throw new IllegalArgumentException("Amount can't be negative!");
        }

        this.currenthealthpoints -= amount;
    }

    /**
     * Checks if the player is knocked out (health points are zero).
     * @return true if the player is knocked out, false otherwise
     */
    boolean isKO() {
        return this.currenthealthpoints == 0;
    }

    /**
     * Heals the player by a specified amount, ensuring that health does not exceed the maximum.
     * If the healing amount would exceed the maximum health, the player's health is set to the maximum.
     * @param amount the number of health points to heal
     * @throws IllegalArgumentException if the healing amount is negative
     */
    void heal(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount can't be negative!");
        }
        if (this.currenthealthpoints + amount > this.healthpointsMax) {
            this.currenthealthpoints = this.healthpointsMax;
        } else {
            this.currenthealthpoints += amount;
        }
    }

    /**
     * Heals the player to full health.
     */
    void heal() {
        this.currenthealthpoints = this.healthpointsMax;
    }

    /**
     *
     * @return the current health points of the player without side effects
     */
    int getHP(){
        return this.currenthealthpoints;
    }

    /**
     *
     * @return the maximum health points of the player without side effects
     */
    int getMaxHP(){
        return this.healthpointsMax;
    }
}