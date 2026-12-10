package re.forestier.edu;

import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import re.forestier.edu.rpg.Adventurer;
import re.forestier.edu.rpg.Archer;
import re.forestier.edu.rpg.Dwarf;
import re.forestier.edu.rpg.UpdatePlayer;



public class RPGClassTest {
    
    @Test
    void testArcherClass() {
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
    void testArcherCompatibility(){

        var legacyByLevel = UpdatePlayer.abilitiesPerTypeAndLevel().get("ARCHER");// extract info from legacy code
        var expectedByLevel = new HashMap<Integer, HashMap<String, Integer>>(); // will contains the cumulative stats expected
        var cumulativeStats = new HashMap<String, Integer>(); // used for keeping the cumulativestats
        
        for(int i = 1; i <= 5; i++){
            cumulativeStats.putAll(legacyByLevel.get(i)); // add the changes to the cumulatives stats for each level
            expectedByLevel.put(i,new HashMap<>(cumulativeStats)); // copy the stats for each level
        }

        Archer archer = new Archer(1);

        assertEquals(expectedByLevel, archer.abilitiesPerTypeAndLevel());
        
    }

    @Test 
    @DisplayName("Test the Adventurer class")
    void testAdventurerClass() {
        Adventurer adventurer = new re.forestier.edu.rpg.Adventurer(1);
        assertEquals("Adventurer",adventurer.getClassName());
        assertEquals("The default class for new player",adventurer.getClassDescription());
        assertEquals("INT : 1\nATK : 3\nDEF : 1\nCHA : 2\nALC : 0\nVIS : 0",adventurer.getStatsToString());

        try{
            new re.forestier.edu.rpg.Adventurer(0);
        } catch (IllegalArgumentException e) {
            return;
        }
        throw new AssertionError("Expected IllegalArgumentException for level 0");
    }
    @Test 
    @DisplayName("Test the Adventurer level up")
    void testAdventurerLevelUp(){
        var adventurer = new re.forestier.edu.rpg.Adventurer(1);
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

        var legacyByLevel = UpdatePlayer.abilitiesPerTypeAndLevel().get("ADVENTURER");// extract info from legacy code
        var expectedByLevel = new HashMap<Integer, HashMap<String, Integer>>(); // will contains the cumulative stats expected
        var cumulativeStats = new HashMap<String, Integer>(); // used for keeping the cumulativestats
        
        for(int i = 1; i <= 5; i++){
            cumulativeStats.putAll(legacyByLevel.get(i)); // add the changes to the cumulatives stats for each level
            expectedByLevel.put(i,new HashMap<>(cumulativeStats)); // copy the stats for each level
        }

        re.forestier.edu.rpg.Adventurer adventurer = new re.forestier.edu.rpg.Adventurer(1);

        assertEquals(expectedByLevel, adventurer.abilitiesPerTypeAndLevel());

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
            var legacyByLevel = UpdatePlayer.abilitiesPerTypeAndLevel().get("DWARF"); // extract info from legacy code
            var expectedByLevel = new HashMap<Integer, HashMap<String, Integer>>(); // will contain the cumulative stats expected
            var cumulativeStats = new HashMap<String, Integer>(); // used for keeping the cumulative stats 

            for (int i = 1; i <= 5; i++) {
                cumulativeStats.putAll(legacyByLevel.get(i)); // add the changes to the cumulative stats for each level
                expectedByLevel.put(i, new HashMap<>(cumulativeStats)); // copy the stats for each level
            }
            assertEquals(expectedByLevel, new re.forestier.edu.rpg.Dwarf(1).abilitiesPerTypeAndLevel());
    
        }


        @Test
        @DisplayName("Test Dwarf level up")
        void testDwarfLevelUp() {
            Dwarf dwarf = new re.forestier.edu.rpg.Dwarf(1);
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
    }

    @Test 
    void mustPreserveLevelAfterReset() {
        Dwarf dwarf = new Dwarf(3);

        var expectedStats = UpdatePlayer.abilitiesPerTypeAndLevel().get("DWARF");
        var abilities = dwarf.abilitiesPerTypeAndLevel(); // populate level history
        assertEquals(expectedStats.get(3), abilities.get(3)); // check compatibility with legacy code

        
        dwarf.reset();
        assertEquals(expectedStats.get(1), dwarf.getStats()); // check that reset works correctly
    }


    


}
