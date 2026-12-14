package re.forestier.edu.rpgclasses;

/**
 * 
 * Adventurer is the default class for new players. It has balanced stats and is suitable for beginners.
 */
public class Adventurer extends RPGClass {
    


    /**
     * Constructs an Adventurer with the specified level.
     * 
     * @param level the level of the Adventurer, must be greater than 0
     * @throws IllegalArgumentException if level is less than 1
     */
    public Adventurer(int level) throws IllegalArgumentException {
        super();
        if (level < 1) {
            throw new IllegalArgumentException("Level must be greater than 0");
        }
        reset();

        for (int i = 1; i < level; i++) {
            super.levelUp();            
        }

    }

    /**
     * Private constructor to prevent instantiation without specifying a level.
     */
    private Adventurer() {
        super();
    }

    @Override 
    public String getClassName(){
        return "Adventurer";
    }

    @Override 
    public String getClassDescription(){
        return "The default class for new player";
    }


    @Override
    protected void initializeBaseStats(){
        setINT(1);
        setDEF(1);
        setATK(3);
        setCHA(2);
    }


    @Override
    protected void updateStatsAfterLevelUp(){
        switch(this.getLevel()){
            default: 
                initializeBaseStats();
            case 2:
                setINT(2);
                setCHA(3);
                break;

            case 3:
                setATK(5);
                setALC(1);
                break;
            case 4:
                setDEF(3);
                break;
            case 5:  
                setVIS(1);
                setDEF(4);
                break;
        }

    }
    

}
