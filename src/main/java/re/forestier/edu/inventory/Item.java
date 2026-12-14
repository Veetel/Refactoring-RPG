package re.forestier.edu.inventory;

/**
 * Represents an inventory item with a name, description, weight and value.
 * Weight is expressed in grams and value in player money units.
 */
public final class Item {

    private final String name;
    private final String description;
    private final int weight;
    private final int value;

    /**
     * Creates an item.
     *
     * @param name the item's name; must not be null or empty
     * @param description the item's description; must not be null
     * @param weight the weight in grams; must be non-negative
     * @param value the monetary value; must be non-negative
     * @throws IllegalArgumentException if an argument is invalid
     */
    public Item(String name, String description, int weight, int value) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException(
                    "Item name can't be null or empty!"
            );
        }

        if (description == null) {
            throw new IllegalArgumentException(
                    "Item description can't be null!"
            );
        }

        if (weight < 0) {
            throw new IllegalArgumentException(
                    "Item weight can't be negative!"
            );
        }

        if (value < 0) {
            throw new IllegalArgumentException(
                    "Item value can't be negative!"
            );
        }

        this.name = name;
        this.description = description;
        this.weight = weight;
        this.value = value;
    }

    /** @return the item's name */
    public String getName() {
        return name;
    }

    /** @return the item's description */
    public String getDescription() {
        return description;
    }

    /** @return the item's weight in grams */
    public int getWeight() {
        return weight;
    }

    /** @return the item's monetary value */
    public int getValue() {
        return value;
    }
}