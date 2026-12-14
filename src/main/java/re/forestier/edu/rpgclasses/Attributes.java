package re.forestier.edu.rpgclasses;

import java.util.HashMap;

/**
 * 
 * Attributes 
 */
public class Attributes {

    private HashMap<AttributeEnum, Integer> attributes;
    private final XP xp;


    public Attributes() {
        attributes = new HashMap<>();
        for (AttributeEnum attribute : AttributeEnum.values()) {
            attributes.put(attribute, 0);
        }
        this.xp = new XP();
    }

    /**
     * Resets all attributes to zero. This method is useful for reinitializing the character's stats, for example, when creating a new character or resetting a character's progress.
     */
    public void reset() {
        for (AttributeEnum attribute : AttributeEnum.values()) {
            attributes.put(attribute, 0);
        }
    }

    public void  increaseAttribute(AttributeEnum attribute, int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount to increase cannot be negative");
        }
        int currentValue = attributes.get(attribute);
        int newValue = currentValue + amount;
        attributes.put(attribute, newValue);
    }

    public void decreaseAttribute(AttributeEnum attribute, int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount to decrement cannot be negative");
        }
        if (attributes.get(attribute) - amount < 0) {
            throw new IllegalArgumentException("Attribute value cannot go below zero");
        }
        int currentValue = attributes.get(attribute);
        int newValue = currentValue - amount;
        attributes.put(attribute, newValue);
    }

    /**
     * Adds a new attribute to the character's attributes. The new attribute is initialized to zero. This method is useful for adding new abilities or stats to a character as they progress in the game.
     * This method is protected by package-private access, meaning it can only be called from within the same package. This is to ensure that attributes are managed in a controlled manner and not modified arbitrarily from outside the package.
     * @param attributeName the name of the new attribute to add.
     */
    void addNewAttribute(String attributeName) {
        AttributeEnum newAttribute = AttributeEnum.valueOf(attributeName);
        attributes.put(newAttribute, 0);
    }

    /**
     * Returns the current value of the specified attribute but does not modify it.
     * 
     * @see {@link #increaseAttribute(AttributeEnum, int)} and {@link #decrementAttribute(AttributeEnum, int)}.    
     * @param attribute the attribute to check
     * @return the current value of the specified attribute
     */
    public int seeAttribute(AttributeEnum attribute) {
        return attributes.get(attribute); 
    }

    XP getXP() {
        return this.xp;
    }



}
