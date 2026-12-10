package re.forestier.edu.rpg;

public class Dwarf extends RPGClass {

    /**
     * Constructs a Dwarf with the specified starting level.
     *
     * @param level the starting level; must be at least 1
     * @throws IllegalArgumentException if {@code level} is less than 1
     */
    public Dwarf(int level) throws IllegalArgumentException {
        super();
        if (level < 1) {
            throw new IllegalArgumentException("Level must be greater than 0");
        }
        reset();

        for (int i = 1; i < level; i++) {
            super.levelUp();            
        }
    }

    @Override
    protected void initializeBaseStats() {
        setALC(4);
        setATK(3);
        setINT(1);

    }

    /**
     * Advances the Dwarf by one level and updates its attributes.
     * Starting from an odd level increases ATK; starting from an even level
     * increases DEF. Advancing from level 2 also increases CHA.
     */
    @Override 
    protected void updateStatsAfterLevelUp() {
        
        int classLevel = super.getLevel();

        switch(classLevel ){
            case 2:
                setDEF( 1);
                setALC(5);
                break;
            case 3:
                setATK(4);
                break;
            case 4:
                setDEF(2);

                break;
            case 5:
                setCHA(1);
            default:
                break;
        }
       

    }


    @Override
    public String getClassName() {
        return "Dwarf";
    }

    @Override
    public String getClassDescription() {
        return "The Dwarf is a class that excels in defense and strength";
    }
}
