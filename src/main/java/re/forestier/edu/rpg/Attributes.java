package re.forestier.edu.rpg;

import java.util.HashMap;

/**
 * 
 * Attributes 
 */
public class Attributes {

    private HashMap<AttributeEnum, Integer> attributes;


    public Attributes() {
        attributes = new HashMap<>();
        for (AttributeEnum attribute : AttributeEnum.values()) {
            attributes.put(attribute, 0);
        }
    }



    public void  increaseAttribute(AttributeEnum attribute, int amount) {
        int currentValue = attributes.get(attribute);
        int newValue = currentValue + amount;
        attributes.put(attribute, newValue);
    }

    public void decrementAttribute(AttributeEnum attribute, int amount) {
        int currentValue = attributes.get(attribute);
        int newValue = currentValue - amount;
        attributes.put(attribute, newValue);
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




}
