package re.forestier.edu.inventory;

import java.util.ArrayList;
import java.util.List;

/**
 * Stores items within a maximum carrying weight.
 * All weights are expressed in grams.
 */
public final class Inventory {

    private final int maxWeight;
    private final ArrayList<Item> items = new ArrayList<>();

    /**
     * Creates an empty inventory.
     *
     * @param maxWeight the maximum weight in grams; must be non-negative
     * @throws IllegalArgumentException if maxWeight is negative
     */
    public Inventory(int maxWeight) {
        if (maxWeight < 0) {
            throw new IllegalArgumentException(
                    "Maximum weight can't be negative!"
            );
        }

        this.maxWeight = maxWeight;
    }

    /**
     * Adds an item if the maximum weight is not exceeded.
     * Duplicate items are allowed.
     *
     * @param item the item to add; must not be null
     * @return true if added, false if the item is too heavy
     * @throws IllegalArgumentException if item is null
     */
    public boolean addItem(Item item) {
        requireItem(item);

        if (item.getWeight() > maxWeight - getCurrentWeight()) {
            return false;
        }

        items.add(item);
        return true;
    }

    /**
     * Removes one occurrence of the supplied item instance.
     *
     * @param item the item to remove; must not be null
     * @return true if removed, false if the item was absent
     * @throws IllegalArgumentException if item is null
     */
    public boolean removeItem(Item item) {
        requireItem(item);
        return items.remove(item);
    }

    /** @return the current total weight in grams */
    public int getCurrentWeight() {
        int weight = 0;

        for (Item item : items) {
            weight += item.getWeight();
        }

        return weight;
    }

    /** @return the maximum carrying weight in grams */
    public int getMaxWeight() {
        return maxWeight;
    }

    /**
     * Returns an unmodifiable snapshot of the inventory.
     *
     * @return the items in insertion order
     */
    public List<Item> getItems() {
        return List.copyOf(items);
    }

    /**
     * Checks that an item is provided.
     *
     * @throws IllegalArgumentException if item is null
     */
    private static void requireItem(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("Item can't be null!");
        }
    }
}