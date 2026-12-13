package re.forestier.edu;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Disabled;


import re.forestier.edu.rpg.*;



public class UpdateEndOfTurnTest {

    @Nested
    class UpdateEndOfTurnTestState{
        @BeforeAll
        static void setup() {
            Player p = new Player("Florian", "Grognak le barbare", new Dwarf(1), 100, new Inventory(0));
        }

        @Test
        @Disabled("This test is currently disabled because it is incomplete and may not compile.")
        void mustHealCorrectlyAfterEndOfTurn() {

        

            

        }
    }
    
}
