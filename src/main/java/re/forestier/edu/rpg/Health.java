package re.forestier.edu.rpg;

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

    boolean isKO() {
        return this.currenthealthpoints == 0;
    }

    void heal(int amount) {
        if (this.currenthealthpoints + amount > this.healthpointsMax) {
            this.currenthealthpoints = this.healthpointsMax;
        } else {
            this.currenthealthpoints += amount;
        }
    }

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

    int getMaxHP(){
        return this.healthpointsMax;
    }
}