package re.forestier.edu.rpgclasses;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class RPGClassesPackageTest {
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


        @Test
        void cannotSetNegativeALC() {
            RPGClass adventurer = new Adventurer(1);
            assertThrows(IllegalArgumentException.class, () -> adventurer.setALC(-1));
        }
        @Test
        void cannotSetNegativeATK() {
            RPGClass adventurer = new Adventurer(1);
            assertThrows(IllegalArgumentException.class, () -> adventurer.setATK(-1));
        }
        @Test
        void cannotSetNegativeDEF() {
            RPGClass adventurer = new Adventurer(1);
            assertThrows(IllegalArgumentException.class, () -> adventurer.setDEF(-1));
        }

        @Test
        void cannotSetNegativeCHA() {
            RPGClass adventurer = new Adventurer(1);
            assertThrows(IllegalArgumentException.class, () -> adventurer.setCHA(-1));
        }

        @Test
        void cannotSetNegativeINT() {
            RPGClass adventurer = new Adventurer(1);
            assertThrows(IllegalArgumentException.class, () -> adventurer.setINT(-1));
        }

        @Test
        void cannotSetNegativeVIS() {
            RPGClass adventurer = new Adventurer(1);
            assertThrows(IllegalArgumentException.class, () -> adventurer.setVIS(-1));
        }

        @Test
        void cannotSetNegativeATF() {
            Goblin goblin = new Goblin(1);
            assertThrows(IllegalArgumentException.class, () -> goblin.setATF(-1));
        }


        @Test
        void mustCorrectySetINTDecreased() {
            RPGClass adventurer = new Adventurer(1);
            adventurer.setINT(5);
            adventurer.setINT(adventurer.getINT() - 3);
            assertEquals(2, adventurer.getINT());
        }
        @Test
        void mustCorrectySetDEFDecreased() {
            RPGClass adventurer = new Adventurer(1);
            adventurer.setDEF(5);
            adventurer.setDEF(adventurer.getDEF() - 3);
            assertEquals(2, adventurer.getDEF());
        }

        @Test
        void mustCorrectySetATKDecreased() {
            RPGClass adventurer = new Adventurer(1);
            adventurer.setATK(5);
            adventurer.setATK(adventurer.getATK() - 3);
            assertEquals(2, adventurer.getATK());
        }
        @Test
        void mustCorrectySetALCDecreased() {
            RPGClass adventurer = new Adventurer(1);
            adventurer.setALC(5);
            adventurer.setALC(adventurer.getALC() - 3);
            assertEquals(2, adventurer.getALC());
        }
        @Test
        void mustCorrectySetCHADecreased() {
            RPGClass adventurer = new Adventurer(1);
            adventurer.setCHA(5);
            adventurer.setCHA(adventurer.getCHA() - 3);
            assertEquals(2, adventurer.getCHA());
        }
        @Test
        void mustCorrectySetVISDecreased() {
            RPGClass adventurer = new Adventurer(1);
            adventurer.setVIS(5);
            adventurer.setVIS(adventurer.getVIS() - 3);
            assertEquals(2, adventurer.getVIS());
        }
        @Test
        void mustCorrectySetATFDecreased() {
            Goblin goblin = new Goblin(1);
            goblin.setATF(5);
            goblin.setATF(goblin.getATF() - 3);
            assertEquals(2, goblin.getATF());
        }

        @Test
        void mustKeepAtkWhenSettingItsCurrentValue() {
            RPGClass adventurer = new Adventurer(1);
            int currentATK = adventurer.getATK();
            adventurer.setATK(currentATK);
            assertEquals(currentATK, adventurer.getATK());
        }

        @Test
        void mustKeepIntWhenSettingItsCurrentValue() {
            RPGClass adventurer = new Adventurer(1);
            int currentINT = adventurer.getINT();
            adventurer.setINT(currentINT);
            assertEquals(currentINT, adventurer.getINT());
        }

        @Test
        void mustKeepDefWhenSettingItsCurrentValue() {
            RPGClass adventurer = new Adventurer(1);
            int currentDEF = adventurer.getDEF();
            adventurer.setDEF(currentDEF);
            assertEquals(currentDEF, adventurer.getDEF());
        }

        @Test
        void mustKeepChaWhenSettingItsCurrentValue() {
            RPGClass adventurer = new Adventurer(1);
            int currentCHA = adventurer.getCHA();
            adventurer.setCHA(currentCHA);
            assertEquals(currentCHA, adventurer.getCHA());
        }



        @Test
        void mustHaveCorrectCumulativeStatsAfter() {
            RPGClass adventurer = new Adventurer(1);


            adventurer.Cumulative1AbilitiesPerTypeAndLevel();
  

            // Check cumulative stats after leveling up
   
            assertEquals(0, adventurer.getALC());
            assertEquals(3, adventurer.getATK());
            assertEquals(1, adventurer.getDEF());
            assertEquals(2, adventurer.getCHA());
            assertEquals(1, adventurer.getINT());
            assertEquals(0, adventurer.getVIS());

        }


        @Test
        void cannotHaveCumulativeStatsBelowZeroAfterLevelUps() {
            RPGClass adventurer = new Adventurer(1);
            Dwarf dwarf = new Dwarf(1);
            Goblin goblin = new Goblin(1);
            Archer archer = new Archer(1);

            adventurer.Cumulative1AbilitiesPerTypeAndLevel();
            dwarf.Cumulative1AbilitiesPerTypeAndLevel();
            goblin.Cumulative1AbilitiesPerTypeAndLevel();
            archer.Cumulative1AbilitiesPerTypeAndLevel();

            // Attempt to set cumulative stats below zero
            assertThrows(IllegalArgumentException.class, () -> adventurer.setATK(-1));
            assertThrows(IllegalArgumentException.class, () -> dwarf.setDEF(-1));
            assertThrows(IllegalArgumentException.class, () -> goblin.setATF(-1));
            assertThrows(IllegalArgumentException.class, () -> archer.setVIS(-1));
        }

        @Test
        void mustBeCorrectLevelAfterCumulativeLevelUps() {
            RPGClass adventurer = new Adventurer(1);
            Dwarf dwarf = new Dwarf(1);
            Goblin goblin = new Goblin(1);
            Archer archer = new Archer(1);

            adventurer.Cumulative1AbilitiesPerTypeAndLevel();
            dwarf.Cumulative1AbilitiesPerTypeAndLevel();
            goblin.Cumulative1AbilitiesPerTypeAndLevel();
            archer.Cumulative1AbilitiesPerTypeAndLevel();

            // Check levels after leveling up
            assertEquals(1, adventurer.getLevel());
            assertEquals(1, dwarf.getLevel());
            assertEquals(1, goblin.getLevel());
            assertEquals(1, archer.getLevel());
        }







    }


    @Test
    void mustGetClassNameAndDescription() {
        RPGClass adventurer = new Adventurer(1);
        Dwarf dwarf = new Dwarf(1);
        RPGClass goblin = new Goblin(1);
        RPGClass archer = new Archer(1);

        assertEquals("Adventurer", adventurer.getClassName());
        assertEquals("The default class for new player", adventurer.getClassDescription());

        assertEquals("Dwarf", dwarf.getClassName());
        assertEquals("The Dwarf is a class that excels in alchemy", dwarf.getClassDescription());

        assertEquals("Goblin", goblin.getClassName());
        assertEquals("A mischievous creature that thrives in the shadows.", goblin.getClassDescription());

        assertEquals("Archer", archer.getClassName());
        assertEquals("The Archer is a class that uses bow and arrows", archer.getClassDescription());
    }

    @Nested
    class RPGClassUpdateStatsAfterLevelUpTest {
        @Test
        void mustUpdateStatsCorrectlyAfterLevelUp() {
            RPGClass adventurer = new Adventurer(1);
            RPGClass dwarf = new Dwarf(1);
            Goblin goblin = new Goblin(1);
            RPGClass archer = new Archer(1);

            adventurer.levelUp();
            dwarf.levelUp();
            goblin.levelUp();
            archer.levelUp();

            assertEquals(2, adventurer.getINT());
            assertEquals(3, adventurer.getCHA());
            assertEquals(3, adventurer.getATK());
            assertEquals(0, adventurer.getALC());
            assertEquals(1, adventurer.getDEF());
            assertEquals(0, adventurer.getVIS());

            assertEquals(1, dwarf.getINT());
            assertEquals(5, dwarf.getALC());
            assertEquals(3, dwarf.getATK());
            assertEquals(1, dwarf.getDEF());
            assertEquals(0, dwarf.getCHA());
            assertEquals(0, dwarf.getVIS());

            assertEquals(2, goblin.getINT());
            assertEquals(4, goblin.getALC());
            assertEquals(2, goblin.getATK());
            assertEquals(0, goblin.getDEF());
            assertEquals(0, goblin.getCHA());
            assertEquals(0, goblin.getVIS());
            assertEquals(3, goblin.getATF());

            assertEquals(1, archer.getINT());
            assertEquals(0, archer.getALC());
            assertEquals(3, archer.getATK());
            assertEquals(1, archer.getDEF());
            assertEquals(2, archer.getCHA());
            assertEquals(3, archer.getVIS());
        }

        @Test
        void mustKeepStatsAfterLevelFive() {
            RPGClass adventurer = new Adventurer(5);
            RPGClass dwarf = new Dwarf(5);
            Goblin goblin = new Goblin(5);

            var adventurerStats = adventurer.getStats();
            var dwarfStats = dwarf.getStats();
            var goblinStats = goblin.getStats();

            adventurer.levelUp();
            dwarf.levelUp();
            goblin.levelUp();

            assertEquals(6, adventurer.getLevel());
            assertEquals(adventurerStats, adventurer.getStats());
            assertEquals(6, dwarf.getLevel());
            assertEquals(dwarfStats, dwarf.getStats());
            assertEquals(6, goblin.getLevel());
            assertEquals(goblinStats, goblin.getStats());
        }

        @Test
        void mustRestoreStateAfterCumulativeLevelHistory() {
            RPGClass adventurer = new Adventurer(3);
            var levelBefore = adventurer.getLevel();
            var statsBefore = adventurer.getStats();

            adventurer.Cumulative1AbilitiesPerTypeAndLevel();

            assertEquals(levelBefore, adventurer.getLevel());
            assertEquals(statsBefore, adventurer.getStats());
        }


    }
    @Nested
    class XPtest{

        @Test
        void mustCreateXPDefault(){
            XP xp = new XP();
            assertEquals(0, xp.getValue());
        }

        @Test
        void mustReturnXPValue(){
            RPGClass adventurer = new Adventurer(1);
            adventurer.getXP();
            assertEquals(0, adventurer.getXP().getValue());
        }

        @Test
        void mustFormatXPAsText() {
            XP xp = new XP();
            xp.addXp(15);
            assertEquals("15", xp.toString());
        }

    }


}
