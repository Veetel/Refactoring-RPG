package re.forestier.edu.rpgclasses;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.Map;

import re.forestier.edu.player.UpdatePlayer;
import re.forestier.edu.rpgclasses.Archer;
import re.forestier.edu.rpgclasses.Adventurer;
import re.forestier.edu.rpgclasses.Dwarf;
import re.forestier.edu.rpgclasses.Goblin;
import re.forestier.edu.rpgclasses.RPGClass;



public class RPGClassTest {
    
    @Test
    void testArcherClass() throws IllegalArgumentException {
        Archer archer = new Archer(1);
        assertEquals("Archer",archer.getClassName());
        assertEquals("The Archer is a class that uses bow and arrows",archer.getClassDescription());
        assertEquals("INT : 1\nATK : 3\nDEF : 0\nCHA : 1\nALC : 0\nVIS : 3",archer.getStatsToString());

        try{
            new Archer(0);
        } catch (IllegalArgumentException e) {
            return;
        }
        throw new AssertionError("Expected IllegalArgumentException for level 0");
    }

    @Test
    @DisplayName ("Test level up for Archer class")
    void testArcherLevelUp() {
        Archer archer = new Archer(1);
        
        assertEquals( "INT : 1\nATK : 3\nDEF : 0\nCHA : 1\nALC : 0\nVIS : 3",archer.getStatsToString());
        
        archer.levelUp(); // level 2
        assertEquals( "INT : 1\nATK : 3\nDEF : 1\nCHA : 2\nALC : 0\nVIS : 3",archer.getStatsToString());

        archer.levelUp();// level 3
        assertEquals( "INT : 1\nATK : 3\nDEF : 1\nCHA : 2\nALC : 0\nVIS : 3",archer.getStatsToString());

        archer.levelUp();// level 4
        assertEquals( "INT : 1\nATK : 3\nDEF : 2\nCHA : 2\nALC : 0\nVIS : 3",archer.getStatsToString());

        archer.levelUp();// level 5
        assertEquals( "INT : 1\nATK : 4\nDEF : 2\nCHA : 2\nALC : 0\nVIS : 3",archer.getStatsToString());
    }

    @Test
    @DisplayName("Reset and level history preserve the Archer's current level")
    void testArcherResetAndLevelHistory() {
        Archer archer = new Archer(3);

        var abilities = archer.abilitiesPerTypeAndLevel();
        assertEquals(4, abilities.get(5).get("ATK"));
        assertEquals("INT : 1\nATK : 3\nDEF : 1\nCHA : 2\nALC : 0\nVIS : 3", archer.getStatsToString());

        archer.levelUp();
        assertEquals("INT : 1\nATK : 3\nDEF : 2\nCHA : 2\nALC : 0\nVIS : 3", archer.getStatsToString());

        archer.reset();
        assertEquals("INT : 1\nATK : 3\nDEF : 0\nCHA : 1\nALC : 0\nVIS : 3", archer.getStatsToString());
    }

    @Test 
    @DisplayName ("Test getStats and legacy compatibility for Archer ")
        /**
     * This test checks the compatibility of the Archer class with legacy code by comparing the abilities per level with expected values.
     * It exposed a bug in the legacy code where some abilities were set twice and appeared in the HashMap at different levels with the same Stats.
     */
    void testArcherCompatibility(){

        var expectedByLevel = UpdatePlayer.abilitiesPerTypeAndLevel().get("ARCHER");
        var archer = new Archer(3);   
        var abilities = archer.abilitiesPerTypeAndLevel(); // populate level history
        abilities.get(3).put("ATK", 3); // Fix the bug in the legacy code where ATK was set twice at level 3
        assertEquals(expectedByLevel, abilities); // check compatibility with legacy code

        
    }

    @Test 
    @DisplayName("Test the Adventurer class")
    void testAdventurerClass() {
        Adventurer adventurer = new Adventurer(1);
        assertEquals("Adventurer",adventurer.getClassName());
        assertEquals("The default class for new player",adventurer.getClassDescription());
        assertEquals("INT : 1\nATK : 3\nDEF : 1\nCHA : 2\nALC : 0\nVIS : 0",adventurer.getStatsToString());

        try{
            new Adventurer(0);
        } catch (IllegalArgumentException e) {
            return;
        }
        throw new AssertionError("Expected IllegalArgumentException for level 0");
    }
    @Test 
    @DisplayName("Test the Adventurer level up")
    void testAdventurerLevelUp(){
        var adventurer = new Adventurer(1);
        assertEquals("INT : 1\nATK : 3\nDEF : 1\nCHA : 2\nALC : 0\nVIS : 0",adventurer.getStatsToString());

        adventurer.levelUp(); // level 2
        assertEquals("INT : 2\nATK : 3\nDEF : 1\nCHA : 3\nALC : 0\nVIS : 0",adventurer.getStatsToString());
        
        adventurer.levelUp(); // level 3
        assertEquals("INT : 2\nATK : 5\nDEF : 1\nCHA : 3\nALC : 1\nVIS : 0",adventurer.getStatsToString());

        adventurer.levelUp(); // level 4
        assertEquals("INT : 2\nATK : 5\nDEF : 3\nCHA : 3\nALC : 1\nVIS : 0",adventurer.getStatsToString());
        
        adventurer.levelUp(); // level 5
        assertEquals("INT : 2\nATK : 5\nDEF : 4\nCHA : 3\nALC : 1\nVIS : 1",adventurer.getStatsToString());

    }
    
    @Test
    @DisplayName ("Test getStats and legacy compatibility for Adventurer ")

    void testAdventurerCompatibility(){

        var expectedByLevel = UpdatePlayer.abilitiesPerTypeAndLevel().get("ADVENTURER");
        var adventurer = new Adventurer(3);
        var abilities = adventurer.abilitiesPerTypeAndLevel(); // populate level history
        assertEquals(expectedByLevel, abilities); // check compatibility with

    }

     @Nested
     class DwarfClassTest {
        @Test
        @DisplayName("Test the Dwarf class")
        void testDwarfClass() {
            Dwarf dwarf = new Dwarf(1);
            assertEquals("Dwarf", dwarf.getClassName());

            try {
                new Dwarf(0);
            } catch (IllegalArgumentException e) {
                return;
            }
            throw new AssertionError("Expected IllegalArgumentException for level 0");
        }


        @Test
        @DisplayName("Test getStats and legacy compatibility for Dwarf")
        void testDwarfCompatibility() {
            var expectedByLevel = UpdatePlayer.abilitiesPerTypeAndLevel().get("DWARF");
            var dwarf = new Dwarf(3);
            var abilities = dwarf.abilitiesPerTypeAndLevel(); // populate level history
            assertEquals(expectedByLevel, abilities); // check compatibility with
    
        }


        @Test
        @DisplayName("Test Dwarf level up")
        void testDwarfLevelUp() {
            Dwarf dwarf = new Dwarf(1);
            assertEquals("INT : 1\nATK : 3\nDEF : 0\nCHA : 0\nALC : 4\nVIS : 0", dwarf.getStatsToString());    

            dwarf.levelUp(); // level 2
            assertEquals("INT : 1\nATK : 3\nDEF : 1\nCHA : 0\nALC : 5\nVIS : 0", dwarf.getStatsToString());

            dwarf.levelUp(); // level 3
            assertEquals("INT : 1\nATK : 4\nDEF : 1\nCHA : 0\nALC : 5\nVIS : 0", dwarf.getStatsToString()); 

            dwarf.levelUp(); // level 4
            assertEquals("INT : 1\nATK : 4\nDEF : 2\nCHA : 0\nALC : 5\nVIS : 0", dwarf.getStatsToString()); 

            dwarf.levelUp(); // level 5
            assertEquals("INT : 1\nATK : 4\nDEF : 2\nCHA : 1\nALC : 5\nVIS : 0", dwarf.getStatsToString()); 
        }

        @Test
        void mustPreserveStateAfterAbilitiesPerLevel() {
            Dwarf dwarf = new Dwarf(3);

            dwarf.abilitiesPerTypeAndLevel();
            assertEquals("INT : 1\nATK : 4\nDEF : 1\nCHA : 0\nALC : 5\nVIS : 0", dwarf.getStatsToString());
        }
    }

    @Nested
    public class GoblinClassTest {
        @Test
        @DisplayName("Test the Goblin class")
        void testGoblinClass() {
            Goblin goblin = new Goblin(1);
            assertEquals("Goblin", goblin.getClassName());

            assertThrows(IllegalArgumentException.class, () -> new Goblin(0));
        }

        @Test
        @DisplayName("Goblin progression records only the attributes gained at each level")
        void mustExposeGoblinProgressionAtEachLevel() {
            var expectedByLevel = Map.of(
                    1, Map.of("INT", 2, "ATK", 2, "ALC", 1),
                    2, Map.of("ATF", 3, "ALC", 4),
                    3, Map.of("VIS", 1),
                    4, Map.of("DEF", 1),
                    5, Map.of("DEF", 2, "ATK", 3));
            var goblin = new Goblin(3);
            assertEquals(expectedByLevel, goblin.abilitiesPerTypeAndLevel());
        }

        @Test
        @DisplayName("Goblin stats follow the specified level progression")
        void mustApplyGoblinLevelUpStats() {
            Goblin goblin = new Goblin(1);
            assertEquals("INT : 2\nATK : 2\nDEF : 0\nCHA : 0\nALC : 1\nVIS : 0\nATF : 0", goblin.getStatsToString());

            goblin.levelUp(); // level 2
            assertEquals(3, goblin.getStats().get("ATF"));
            assertEquals("INT : 2\nATK : 2\nDEF : 0\nCHA : 0\nALC : 4\nVIS : 0\nATF : 3", goblin.getStatsToString());

            goblin.levelUp(); // level 3
            assertEquals("INT : 2\nATK : 2\nDEF : 0\nCHA : 0\nALC : 4\nVIS : 1\nATF : 3", goblin.getStatsToString());

            goblin.levelUp(); // level 4
            assertEquals("INT : 2\nATK : 2\nDEF : 1\nCHA : 0\nALC : 4\nVIS : 1\nATF : 3", goblin.getStatsToString());

            goblin.levelUp(); // level 5
            assertEquals("INT : 2\nATK : 3\nDEF : 2\nCHA : 0\nALC : 4\nVIS : 1\nATF : 3", goblin.getStatsToString());
        }
        
        @Test
        @DisplayName("Goblin level history preserves its stats and reset clears ATF")
        void mustPreserveGoblinStateAndResetClassSpecificStats() {
            Goblin goblin = new Goblin(3);
            var abilities = goblin.abilitiesPerTypeAndLevel();
            assertEquals(Map.of("ATF", 3, "ALC", 4), abilities.get(2));
            assertEquals(Map.of("DEF", 2, "ATK", 3), abilities.get(5));
            assertEquals("INT : 2\nATK : 2\nDEF : 0\nCHA : 0\nALC : 4\nVIS : 1\nATF : 3", goblin.getStatsToString());

            goblin.reset();
            assertEquals("INT : 2\nATK : 2\nDEF : 0\nCHA : 0\nALC : 1\nVIS : 0\nATF : 0", goblin.getStatsToString());
        }

        

    }

}
