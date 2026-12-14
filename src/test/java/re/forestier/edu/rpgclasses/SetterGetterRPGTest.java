package re.forestier.edu.rpgclasses;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class SetterGetterRPGTest {
        @Nested
    class RPGClassSettersGettersTest {
        @Test
        void mustGetAndSetALCRPGClass() {
            RPGClass adventurer = new Adventurer(1);
            Dwarf dwarf = new Dwarf(1);
            RPGClass goblin = new Goblin(1);
            RPGClass archer = new Archer(1);

            adventurer.setALC(0);
            dwarf.setALC(5);
            goblin.setALC(10);
            archer.setALC(15);

            assertEquals(0, adventurer.getALC());
            assertEquals(5, dwarf.getALC());
            assertEquals(10, goblin.getALC());
            assertEquals(15, archer.getALC());
            

        }

        @Test
        void mustGetAndSetATKRPGClass() {
            RPGClass adventurer = new Adventurer(1);
            Dwarf dwarf = new Dwarf(1);
            RPGClass goblin = new Goblin(1);
            RPGClass archer = new Archer(1);

            adventurer.setATK(0);
            dwarf.setATK(5);
            goblin.setATK(10);
            archer.setATK(15);

            assertEquals(0, adventurer.getATK());
            assertEquals(5, dwarf.getATK());
            assertEquals(10, goblin.getATK());
            assertEquals(15, archer.getATK());
        }

        @Test
        void mustGetAndSetDEFRPGClass() {
            RPGClass adventurer = new Adventurer(1);
            Dwarf dwarf = new Dwarf(1);
            RPGClass goblin = new Goblin(1);
            RPGClass archer = new Archer(1);   

            adventurer.setDEF(0);
            dwarf.setDEF(5);
            goblin.setDEF(10);
            archer.setDEF(15);  

            assertEquals(0, adventurer.getDEF());
            assertEquals(5, dwarf.getDEF());
            assertEquals(10, goblin.getDEF());
            assertEquals(15, archer.getDEF());  

        }

        @Test
        void mustGetAndSetCHARPGClass() {
            RPGClass adventurer = new Adventurer(1);
            Dwarf dwarf = new Dwarf(1);
            RPGClass goblin = new Goblin(1);
            RPGClass archer = new Archer(1);
        
            adventurer.setCHA(0);
            dwarf.setCHA(5);
            goblin.setCHA(10);
            archer.setCHA(15);

            assertEquals(0, adventurer.getCHA());
            assertEquals(5, dwarf.getCHA());
            assertEquals(10, goblin.getCHA());
            assertEquals(15, archer.getCHA());
        }

        @Test
        void mustGetAndSetINTRPGClass() {
            RPGClass adventurer = new Adventurer(1);
            Dwarf dwarf = new Dwarf(1);
            RPGClass goblin = new Goblin(1);
            RPGClass archer = new Archer(1);

            adventurer.setINT(0);
            dwarf.setINT(5);
            goblin.setINT(10);
            archer.setINT(15);

            assertEquals(0, adventurer.getINT());
            assertEquals(5, dwarf.getINT());
            assertEquals(10, goblin.getINT());
            assertEquals(15, archer.getINT());
        }

        @Test
        void mustGetAndSetVISRPGClass() {
            RPGClass adventurer = new Adventurer(1);
            Dwarf dwarf = new Dwarf(1);
            RPGClass goblin = new Goblin(1);
            RPGClass archer = new Archer(1);

            adventurer.setVIS(0);
            dwarf.setVIS(5);
            goblin.setVIS(10);
            archer.setVIS(15);

            assertEquals(0, adventurer.getVIS());
            assertEquals(5, dwarf.getVIS());
            assertEquals(10, goblin.getVIS());
            assertEquals(15, archer.getVIS());
        }

        @Test
        void mustGetAndSetATFRPGClass() {
            Goblin goblin = new Goblin(1);
            goblin.setATF(0);
            assertEquals(0, goblin.getATF());
        }




    }

}
