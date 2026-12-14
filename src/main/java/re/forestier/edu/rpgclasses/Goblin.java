package re.forestier.edu.rpgclasses;
import java.util.HashMap;

/**
 * 
 * Goblin is the new class that extends RPGClass. It has its own unique abilities and stats.
 * 
 */
public class Goblin extends RPGClass {

    private int ATF;

    public Goblin(int level) {
        super();
        if (level < 1) {
            throw new IllegalArgumentException("Level must be greater than 0");
        }
        reset();

        for (int i = 1; i < level; i++) {
            super.levelUp();            
        }
        
    }
    private Goblin() {
        super();
    }

    @Override
    protected void initializeBaseStats(){
        setINT(2);
        setATK(2);
        setALC(1);

    }

    @Override
    protected void updateStatsAfterLevelUp(){
        switch(this.getLevel()){
            case 2:
               setATF(3);
               setALC(4);
               break;
            case 3:
                setVIS(1);
                break;
            case 4:
                setDEF(1);
                break;
            case 5:
                setDEF(2);
                setATK(3);
                break;
            default:
                break;
        }
    }

    protected  void setATF(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("ATF cannot be negative");
        }
        this.ATF = value;
    }

    @Override
    public String getClassName() {
        return "Goblin";
    }

    @Override
    public String getClassDescription() {
        return "A mischievous creature that thrives in the shadows.";
    }

    @Override
    public String getStatsToString() {
        return "INT : " + getINT() + "\n" +
               "ATK : " + getATK() + "\n" +
               "DEF : " + getDEF() + "\n" +
               "CHA : " + getCHA() + "\n" +
               "ALC : " + getALC() + "\n" +
               "VIS : " + getVIS() + "\n" +
               "ATF : " + this.ATF;
    }
    @Override
    public void reset() {
        super.reset();
        this.ATF = 0;
    }

    @Override
    public HashMap<String,Integer>getStats(){
        HashMap<String,Integer> stats = super.getStats();
        stats.put("ATF", this.ATF);
        return stats;
    }
    protected int getATF() {
        return this.ATF;
    }


}
