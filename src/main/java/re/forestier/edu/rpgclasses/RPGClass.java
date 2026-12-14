package re.forestier.edu.rpgclasses;
import java.util.HashMap;

import re.forestier.edu.inventory.Item;


/**
 * Abstract class representing a character class in the RPG. All attributes are
 * private and can only be accessed through the API provided by this class.
 * Subclasses can access them through the protected getters and setters.
 * The {@link #getLegacyStats()} method is provided for legacy implementations.
 * 
 * We assume that the legacy code was sometimes bugged and had duplicated abilities at different levels with the same stats.
 * The {@link #abilitiesPerTypeAndLevel()} method returns only the abilities that have non-zero values at each level (as the legacy code) , which is a more accurate representation of the character's progression.
 *
 * <b> Warning:</b> The {@link #abilitiesPerTypeAndLevel()} method is designed to be compatible with legacy code that expects a cumulative representation of abilities. It temporarily resets the character to level 1, collects the abilities for each level, and then restores the character to its original level.
 * if you implement a new RPGClass, you should override the abilitiesPerTypeAndLevel() method to return only the abilities that have non-zero values at each level. 
 */
public abstract class RPGClass {

    // The level is changed by subclasses through the levelUp() method.
    private int level;
    private final Attributes attributes;

    //----------------- Constructors -------------------

    /**
     * Initializes the character at level 1 with all attributes set to zero.
     * Subclass constructors call this constructor.
     */
    protected RPGClass() {
        
        this.attributes = new Attributes();
        this.level = 1;
    }


    //----------------- Abstract methods ----------------
    /** @return the name of this character class */
    public abstract String getClassName();
    
    protected abstract void updateStatsAfterLevelUp();

    /**
     * initialize the stats to level 1
     */
    protected abstract void initializeBaseStats();
    
    /** @return a description of this character class */
    public abstract String getClassDescription();
    
    /**
     * Formats the six attributes as text in a stable order.
     *
     * @return the attributes separated by line breaks
     */
    public String getStatsToString(){
        return "INT : " + this.attributes.seeAttribute(AttributeEnum.INT) + "\n" +
                "ATK : " + this.attributes.seeAttribute(AttributeEnum.ATK) + "\n" +
                "DEF : " + this.attributes.seeAttribute(AttributeEnum.DEF )+ "\n" +
                "CHA : " + this.attributes.seeAttribute(AttributeEnum.CHA) + "\n" +
                "ALC : " + this.attributes.seeAttribute(AttributeEnum.ALC) + "\n" +
                "VIS : " + this.attributes.seeAttribute(AttributeEnum.VIS);
    };

    /**
     * Returns the character attributes indexed by their codes.
     * The level is not included in this collection.
     *
     * @return a new map for legacy code containing INT, ATK, DEF, CHA, ALC, and VIS
     */
    private HashMap<String, Integer> getLegacyStats() {
        HashMap<String, Integer> stats = getStats();
        stats.entrySet().removeIf(entry -> entry.getValue() <= 0);
        return stats;
    }

    /**
     * Returns the character attributes indexed by their codes.
     * The level is not included in this collection.
     * <b>Note:</b> The returned HashMap contains only the abilities that have non-zero values at each level and in the legacy code, some of abilities was set twice and appeared in the HashMap at different levels with the same Stats.
     * Here, we assume that it was a bug in the legacy code and we will return only the abilities that have non-zero values at each level.
     * and if you implement a new RPGClass, you should override the abilitiesPerTypeAndLevel() method to return only the abilities that have non-zero values at each level.
     * @return a new map containing INT, ATK, DEF, CHA, ALC, and VIS
     */
    public HashMap<String, Integer> getStats() {
        HashMap<String, Integer> stats = new HashMap<>();
        stats.put("INT", this.attributes.seeAttribute(AttributeEnum.INT));
        stats.put("ATK", this.attributes.seeAttribute(AttributeEnum.ATK));
        stats.put("DEF", this.attributes.seeAttribute(AttributeEnum.DEF));
        stats.put("CHA", this.attributes.seeAttribute(AttributeEnum.CHA));
        stats.put("ALC", this.attributes.seeAttribute(AttributeEnum.ALC));
        stats.put("VIS", this.attributes.seeAttribute(AttributeEnum.VIS));
        return stats;
    }

    /**
     * Format the abilities in HashMap, the implementation use try/finally to protect the initial state
     * @return a hashMap to coincide with legacy implementation of updarte player
     *  
     */
    public HashMap<Integer, HashMap<String,Integer>> Cumulative1AbilitiesPerTypeAndLevel(){
        HashMap<Integer, HashMap<String,Integer>> result = new HashMap<>();
        int originalLevel = this.level;

        
        try {
            reset();
            for (int currentLevel = 1; currentLevel <= 5; currentLevel++) {
                HashMap<String, Integer> abilities = this.getStats();
                abilities.values().removeIf(value -> value == 0);
                result.put(currentLevel, abilities);

                if (currentLevel < 5) {
                    levelUp();
                }
            }
        } finally {
            reset();
            for (int currentLevel = 1; currentLevel < originalLevel; currentLevel++) {
                levelUp();
            }
        }

        return result;
    }

    /**
     * Returns a HashMap containing the abilities of this character class at each level. 
     * This method is designed to be compatible with legacy code that expects a cumulative representation of abilities.
     * The method temporarily resets the character to level 1, collects the abilities for each level, and then restores the character to its original level.
     * <b>Note:</b> The returned HashMap contains only the abilities that have non-zero values at each level and in the legacy code, some of abilities was set twice and appeared in the HashMap at different levels with the same Stats.
     * Here, we assume that it was a bug in the legacy code and we will return only the abilities that have non-zero values at each level.
     * @return 
     */
    public HashMap<Integer, HashMap<String,Integer>> abilitiesPerTypeAndLevel(){
        
        int originalLevel = this.level;
        

        HashMap<Integer, HashMap<String,Integer>> result = new HashMap<>();
        try {
            reset();
            result.put(1,getLegacyStats());
            HashMap<String, Integer> previousStats = getLegacyStats();

            for(int currentLevel = 2 ; currentLevel <= 5 ; currentLevel++){
                levelUp();

                HashMap<String, Integer> currentStats = getLegacyStats();
                HashMap<String, Integer> levelChanges = new HashMap<>();

                for(String ability :currentStats.keySet()){
                    int currentValue = currentStats.get(ability);
                    int previousValue = previousStats.getOrDefault(ability, 0);
                    if(currentValue != previousValue ){
                        levelChanges.put(ability,currentValue);
                    }
                }
                result.put(currentLevel,levelChanges);
                previousStats = currentStats;
            }
        } finally {
            reset();
            for (int currentLevel = 1; currentLevel < originalLevel; currentLevel++) {
                levelUp();
            }
        }
        return result;
    }

    /**
     * Restores this character to level 1 and its class-specific starting stats.
     */
    public void reset() {
        this.level = 1;
        this.attributes.reset();
        initializeBaseStats();
    }

    /**
     * Applies the progression defined by the subclass when the character levels up.
     */
    public final void levelUp(){
        incrementLevel();
        updateStatsAfterLevelUp();
    };

    /** Increments the current level by one. */
    protected void incrementLevel(){
        this.level++;
    }

    /** @return the current INT attribute value */
    protected int getINT(){
        return this.attributes.seeAttribute(AttributeEnum.INT);
    }

    /** @return the current ATK attribute value */
    protected  int getATK(){
        return this.attributes.seeAttribute(AttributeEnum.ATK);
    }

    /** @return the current DEF attribute value */
    protected  int getDEF(){
        return this.attributes.seeAttribute(AttributeEnum.DEF);
    }

    /** @return the current CHA attribute value */
    protected  int getCHA(){
        return this.attributes.seeAttribute(AttributeEnum.CHA);
    }

    /** @return the current ALC attribute value */
    protected  int getALC(){
        return this.attributes.seeAttribute(AttributeEnum.ALC);
    }

    /** @return the current VIS attribute value */
    protected  int getVIS(){
        return this.attributes.seeAttribute(AttributeEnum.VIS);
    }

    /** Sets the INT attribute value. */
    protected void setINT(int INT){
        if(INT < 0){
            throw new IllegalArgumentException("INT cannot be negative");
        }
        int currentINT = this.getINT();
        if(INT > currentINT){
            this.attributes.increaseAttribute(AttributeEnum.INT, INT - currentINT  );
        } else if(INT < currentINT){
            this.attributes.decreaseAttribute(AttributeEnum.INT, currentINT - INT);   
        }
    }

    /** Sets the ATK attribute value. */
    protected void setATK(int ATK){
        int currentATK = this.getATK();
        if(ATK < 0){
            throw new IllegalArgumentException("ATK cannot be negative");
        }
        if(ATK > currentATK){
            this.attributes.increaseAttribute(AttributeEnum.ATK, ATK - currentATK  );
        } else if(ATK < currentATK){
            this.attributes.decreaseAttribute(AttributeEnum.ATK, currentATK - ATK);   
        }

    }

    /** Sets the DEF attribute value. */
    protected void setDEF(int DEF){
        if(DEF < 0){
            throw new IllegalArgumentException("DEF cannot be negative");
        }
        int currentDEF = this.getDEF();
        if(DEF > currentDEF){
            this.attributes.increaseAttribute(AttributeEnum.DEF, DEF - currentDEF  );
        } else if(DEF < currentDEF){
            this.attributes.decreaseAttribute(AttributeEnum.DEF, currentDEF - DEF);   
        }
    }

    /** Sets the CHA attribute value. */
    protected void setCHA(int CHA){
        if (CHA < 0) {
            throw new IllegalArgumentException("CHA cannot be negative");
        }
        int currentCHA = this.getCHA();
        if(CHA > currentCHA){
            this.attributes.increaseAttribute(AttributeEnum.CHA, CHA - currentCHA  );
        } else if(CHA < currentCHA){
            this.attributes.decreaseAttribute(AttributeEnum.CHA, currentCHA - CHA);   
        }
    }

    /** Sets the ALC attribute value. */
    protected void setALC(int ALC){
        if (ALC < 0) {
            throw new IllegalArgumentException("ALC cannot be negative");
        }
        int currentALC = this.getALC();
        if(ALC > currentALC){
            this.attributes.increaseAttribute(AttributeEnum.ALC, ALC - currentALC  );
        } else if(ALC < currentALC){
            this.attributes.decreaseAttribute(AttributeEnum.ALC, currentALC - ALC);   
        }
    }

    /** Sets the VIS attribute value. */
    protected void setVIS(int VIS){
        if (VIS < 0) {
            throw new IllegalArgumentException("VIS cannot be negative");
        }
        int currentVIS = this.getVIS();
        if(VIS > currentVIS){
            this.attributes.increaseAttribute(AttributeEnum.VIS, VIS - currentVIS  );
        } else if(VIS < currentVIS){
            this.attributes.decreaseAttribute(AttributeEnum.VIS, currentVIS - VIS);   
        }
    }

    /** @return the character's current level */
    public int getLevel(){
        
        return this.level;
    }

    XP getXP() {
        return this.attributes.getXP();
    }

    public int getXPLevel() {
        return this.attributes.getXP().retrieveLevel();
    }

    public int getXPValue() {
        return this.attributes.getXP().getValue();
    }

    /**
     * Adds XP to the character and updates the level accordingly.
     *  If the character levels up, the subclass's updateStatsAfterLevelUp() method is 
     *  called to apply the appropriate stat changes. 
     * 
     * @param xp the amount of XP to add; must be non-negative
     * @return true if the character leveled up
     */
    public boolean addXP(int xp) {
        boolean leveledUp = this.attributes.getXP().addXp(xp);
        int targetLevel = this.attributes.getXP().retrieveLevel();
        while (this.level < targetLevel) {
            levelUp();
        }
        return leveledUp;
    }

    public Item getRandomReward() {
        return this.attributes.getXP().grantRandomItem();
    }
}