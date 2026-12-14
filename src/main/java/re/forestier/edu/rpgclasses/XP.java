package re.forestier.edu.rpgclasses;

import java.util.Random;

import re.forestier.edu.inventory.Item;
import re.forestier.edu.inventory.ItemCatalog;

/**
 * Handles the player's experience and level-up effects.
 */
final class XP {

    // xp needed to reach levels 2, 3, 4 and 5
    private static final int[] LEVEL_THRESHOLDS = { 10, 27, 57, 111 };

    private int currentXP;

    protected  XP() {
        this.currentXP = 0;
        

    }

    /**
     * Computes the level from the current xp
     * (level 1 at 0 xp, level 2 at 10 xp, level 3 at 27 xp,
     * level 4 at 57 xp, level 5 at 111 xp).
     *
     * @return the level of the player, between 1 and 5
     */
    int retrieveLevel() {
        int level = 1;

        for (int threshold : LEVEL_THRESHOLDS) {
            // one level gained for each threshold reached
            if (this.currentXP >= threshold) {
                level++;
            }
        }

        return level;
    }

    /**
     * Adds xp to the player. On a level-up, a random reward is added
     * if the inventory has enough remaining capacity.
     * If several levels are crossed, only the reached level's ability
     * updates are applied and one reward is attempted.
     *
     * @param player the player to update
     * @param xp     the gained xp to add; must be non-negative
     * @return true if the player leveled-up, false otherwise
     * @throws IllegalArgumentException if the xp is negative
     */
    boolean addXp(int xp) throws IllegalArgumentException {
        if (xp < 0) {
            throw new IllegalArgumentException("XP can't be negative!");
        }

        int previousLevel = this.retrieveLevel();
        this.currentXP += xp;
        int newLevel = this.retrieveLevel();

        return retrieveLevel() > previousLevel;
    }

    /**
     * Attempts to add a random reward from the item catalog.
     * If the inventory is full, the reward is not added.
     * Experience and ability progression are preserved.
     */
    protected Item grantRandomItem() {
        Random random = new Random();
        var rewards = ItemCatalog.getRewards();
        int index = random.nextInt(rewards.size());

        return rewards.get(index);
    }



    int getValue() {
        return this.currentXP;
    }

    @Override
    public String toString() {
        return "" + this.currentXP;
    }
}