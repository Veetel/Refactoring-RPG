package re.forestier.edu.rpg;
import java.util.HashMap;


/**
 * Abstract class representing a character class in the RPG. All attributes are
 * private and can only be accessed through the API provided by this class.
 * Subclasses can access them through the protected getters and setters.
 * The {@link #getLegacyStats()} method is provided for legacy implementations.
 * 
 * We assume that the legacy code was sometimes bugged and had duplicated abilities at different levels with the same stats.
 * The {@link #abilitiesPerTypeAndLevel()} method returns only the abilities that have non-zero values at each level (as the legacy code) , which is a more accurate representation of the character's progression.
 */
abstract class RPGClass {

    // The level is changed by subclasses through the levelUp() method.
    private int level;
    private int INT;
    private int ATK;
    private int DEF;
    private int CHA;
    private int ALC;
    private int VIS;

    //----------------- Constructors -------------------

    /**
     * Initializes the character at level 1 with all attributes set to zero.
     * Subclass constructors call this constructor.
     */
    protected RPGClass() {
        
        this.level = 1;
        this.INT = 0;
        this.ATK = 0;
        this.DEF = 0;
        this.CHA = 0;
        this.ALC = 0;
        this.VIS = 0;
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
        return "INT : " + this.INT + "\n" +
                "ATK : " + this.ATK + "\n" +
                "DEF : " + this.DEF + "\n" +
                "CHA : " + this.CHA + "\n" +
                "ALC : " + this.ALC + "\n" +
                "VIS : " + this.VIS;
    };

    /**
     * Returns the character attributes indexed by their codes.
     * The level is not included in this collection.
     *
     * @return a new map for legacy code containing INT, ATK, DEF, CHA, ALC, and VIS
     */
    private HashMap<String, Integer> getLegacyStats() {
        HashMap<String, Integer> stats = new HashMap<>();
        if(this.getINT() > 0 ) stats.put("INT", this.INT);
        if(this.getATK() > 0 ) stats.put("ATK", this.ATK);
        if(this.getDEF() > 0 ) stats.put("DEF", this.DEF);
        if(this.getCHA() > 0 ) stats.put("CHA", this.CHA);
        if(this.getALC() > 0 ) stats.put("ALC", this.ALC);
        if(this.getVIS() > 0 ) stats.put("VIS", this.VIS);
        return stats;
    }

    /**
     * Returns the character attributes indexed by their codes.
     * The level is not included in this collection.
     *
     * @return a new map containing INT, ATK, DEF, CHA, ALC, and VIS
     */
    public HashMap<String, Integer> getStats() {
        HashMap<String, Integer> stats = new HashMap<>();
        stats.put("INT", this.INT);
        stats.put("ATK", this.ATK);
        stats.put("DEF", this.DEF);
        stats.put("CHA", this.CHA);
        stats.put("ALC", this.ALC);
        stats.put("VIS", this.VIS);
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
                    if(currentValue != previousValue && currentValue > 0){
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
    public final void reset() {
        this.level = 1;
        this.INT = 0;
        this.ATK = 0;
        this.DEF = 0;
        this.CHA = 0;
        this.ALC = 0;
        this.VIS = 0;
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
        return this.INT;
    }

    /** @return the current ATK attribute value */
    protected  int getATK(){
        return this.ATK;
    }

    /** @return the current DEF attribute value */
    protected  int getDEF(){
        return this.DEF;
    }

    /** @return the current CHA attribute value */
    protected  int getCHA(){
        return this.CHA;
    }

    /** @return the current ALC attribute value */
    protected  int getALC(){
        return this.ALC;
    }

    /** @return the current VIS attribute value */
    protected  int getVIS(){
        return this.VIS;
    }

    /** Sets the INT attribute value. */
    protected void setINT(int INT){
        this.INT = INT;
    }

    /** Sets the ATK attribute value. */
    protected void setATK(int ATK){
        this.ATK = ATK;
    }

    /** Sets the DEF attribute value. */
    protected void setDEF(int DEF){
        this.DEF = DEF;
    }

    /** Sets the CHA attribute value. */
    protected void setCHA(int CHA){
        this.CHA = CHA;
    }

    /** Sets the ALC attribute value. */
    protected void setALC(int ALC){
        this.ALC = ALC;
    }

    /** Sets the VIS attribute value. */
    protected void setVIS(int VIS){
        this.VIS = VIS;
    }

    /** @return the character's current level */
    protected int getLevel(){
        return this.level;
    }
}