package re.forestier.edu.rpg;

import java.util.ArrayList;
import java.util.HashSet;

/**
 * Checks the arguments used to create a player.
 */
final class PlayerValidator {

    private PlayerValidator() {
    }

    /**
     * Checks the arguments used to create a player.
     *
     * @throws IllegalArgumentException if an argument is invalid
     */
    static void validate(
            int money, ArrayList<String> inventory, String playerName,
            String avatar_name, String avatarClass) {

        if (money < 0) {
            throw new IllegalArgumentException("Money can't be negative!");
        }

        if (inventory == null) {
            throw new IllegalArgumentException("Inventory can't be null!");
        }

        noDuplicateItemsInInventory(inventory);

        if (playerName == null || playerName.isEmpty()) {
            throw new IllegalArgumentException(
                    "Player name can't be null or empty!"
            );
        }

        if (avatar_name == null || avatar_name.isEmpty()) {
            throw new IllegalArgumentException(
                    "Avatar name can't be null or empty!"
            );
        }

        if (avatarClass == null || avatarClass.isEmpty()) {
            throw new IllegalArgumentException(
                    "Avatar class can't be null or empty!"
            );
        }

        if (!avatarClass.equals("ARCHER")
                && !avatarClass.equals("ADVENTURER")
                && !avatarClass.equals("DWARF")) {
            throw new IllegalArgumentException(
                    "Avatar class must be one of the following: "
                            + "ARCHER, ADVENTURER, DWARF"
            );
        }
    }

    /**
     * Checks that the inventory contains no duplicate items.
     *
     * @param inventory the inventory to check; must not be null
     * @throws IllegalArgumentException if duplicate items are found
     */
    private static void noDuplicateItemsInInventory(
            ArrayList<String> inventory) {

        if (inventory.size() != new HashSet<>(inventory).size()) {
            throw new IllegalArgumentException(
                    "Inventory can't have duplicate items!"
            );
        }
    }
}