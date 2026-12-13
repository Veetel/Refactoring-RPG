package re.forestier.edu.rpg;

import java.util.Random;

/**
 * Handles the player's experience and level-up effects.
 */
final class PlayerProgression {

    // xp needed to reach levels 2, 3, 4 and 5
    private static final int[] LEVEL_THRESHOLDS = { 10, 27, 57, 111 };

    private PlayerProgression() {
    }

    /**
     * Computes the level from the current xp
     * (level 1 at 0 xp, level 2 at 10 xp, level 3 at 27 xp,
     * level 4 at 57 xp, level 5 at 111 xp).
     *
     * @return the level of the player, between 1 and 5
     */
    static int retrieveLevel(int xp) {
        int level = 1;

        for (int threshold : LEVEL_THRESHOLDS) {
            // one level gained for each threshold reached
            if (xp >= threshold) {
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
    static boolean addXp(Player player, int xp) {
        if (xp < 0) {
            throw new IllegalArgumentException("XP can't be negative!");
        }

        int currentLevel = player.retrieveLevel();
        player.xp += xp;
        int newLevel = player.retrieveLevel();

        if (newLevel == currentLevel) {
            return false;
        }

        // Player leveled-up: give a random object
        grantRandomItem(player);

        // Upgrade abilities
        updateAbilities(player, currentLevel, newLevel);

        return true;
    }

    /**
     * Attempts to add a random reward from the item catalog.
     * If the inventory is full, the reward is not added.
     * Experience and ability progression are preserved.
     */
    private static void grantRandomItem(Player player) {
        Random random = new Random();
        var rewards = ItemCatalog.getRewards();
        int index = random.nextInt(rewards.size());

        player.addItem(rewards.get(index));
    }

    /**
     * Advances the player's RPG class and refreshes its current abilities.
     *
     * @param player the player to update
     * @param currentLevel the player's previous level
     * @param newLevel the player's reached level
     */
    private static void updateAbilities(
            Player player, int currentLevel, int newLevel) {
        RPGClass avatarClass = player.getRPGClass();

        for (int level = currentLevel; level < newLevel; level++) {
            avatarClass.levelUp();
        }

        avatarClass.getStats().forEach((ability, value) -> {
            if (value > 0) {
                player.abilities.put(ability, value);
            } else {
                player.abilities.remove(ability);
            }
        });
    }
}