package re.forestier.edu.player;

import re.forestier.edu.inventory.Inventory;
import re.forestier.edu.inventory.Item;
import re.forestier.edu.rpgclasses.Adventurer;
import re.forestier.edu.rpgclasses.Archer;
import re.forestier.edu.rpgclasses.Dwarf;
import re.forestier.edu.rpgclasses.RPGClass;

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
            int money, Inventory inventory, String playerName,
            String avatar_name, RPGClass avatarClass) {

        if (money < 0) {
            throw new IllegalArgumentException("Money can't be negative!");
        }

        if (inventory == null) {
            throw new IllegalArgumentException("Inventory can't be null!");
        }

        noDuplicateItemsInInventory(inventory);

        if (playerName == null || playerName.isEmpty()) {
            throw new IllegalArgumentException(
                    "Player name can't be null or empty!");
        }

        if (avatar_name == null || avatar_name.isEmpty()) {
            throw new IllegalArgumentException(
                    "Avatar name can't be null or empty!");
        }

        if (avatarClass == null) {
            throw new IllegalArgumentException(
                    "Avatar class can't be null or empty!");
        }

        if (!(avatarClass instanceof Archer)
                && !(avatarClass instanceof Adventurer)
                && !(avatarClass instanceof Dwarf)) {
            throw new IllegalArgumentException(
                    "Avatar class must be one of the following: "
                            + "ARCHER, ADVENTURER, DWARF");
        }

        if (avatarClass.getLevel() != 1) {
            throw new IllegalArgumentException(
                    "Avatar class must be at level 1 when creating a player!");
        }
    }

    /**
     * Checks that the initial inventory contains no duplicate items.
     *
     * @param inventory the inventory to check; must not be null
     * @throws IllegalArgumentException if two items have identical properties
     */
    private static void noDuplicateItemsInInventory(Inventory inventory) {
        var items = inventory.getItems();

        for (int i = 0; i < items.size(); i++) {
            for (int j = i + 1; j < items.size(); j++) {
                Item first = items.get(i);
                Item second = items.get(j);

                if (first.getName().equals(second.getName())
                        && first.getDescription().equals(second.getDescription())
                        && first.getWeight() == second.getWeight()
                        && first.getValue() == second.getValue()) {
                    throw new IllegalArgumentException(
                            "Inventory can't have duplicate items!");
                }
            }
        }
    }
}