package re.forestier.edu.rpg;

import java.util.HashMap;
import java.util.Random;

/**
 * Handles the player's experience and level-up effects.
 */
final class PlayerProgression {

    // xp needed to reach levels 2, 3, 4 and 5
    private static final int[] LEVEL_THRESHOLDS = {10, 27, 57, 111};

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
     * Adds xp to the player. On a level-up, a random item is added
     * to the player's inventory and the abilities of the new level are applied.
     * If several levels are crossed, only the reached level's updates
     * are applied and one item is awarded.
     *
     * @param player the player to update
     * @param xp the gained xp to add; must be non-negative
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
        updateAbilities(player, newLevel);

        return true;
    }

    /** Adds a random object from UpdatePlayer's object list to the inventory. */
    private static void grantRandomItem(Player player) {
        Random random = new Random();
        int index = random.nextInt(UpdatePlayer.objectList.length);
        player.inventory.add(UpdatePlayer.objectList[index]);
    }

    /**
     * Applies the ability updates defined in UpdatePlayer for the reached level.
     *
     * @param player the player to update
     * @param level the reached level
     */
    private static void updateAbilities(Player player, int level) {
        HashMap<String, Integer> newAbilities =
                UpdatePlayer.abilitiesPerTypeAndLevel()
                        .get(player.getAvatarClass())
                        .get(level);

        player.abilities.putAll(newAbilities);
    }
}