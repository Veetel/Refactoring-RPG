package re.forestier.edu.rpgclasses;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;



public class AttributesTest {


    @Nested
    class AttributeUnitTests {

        @Test
        void mustIncreaseCorrectly() {
        
        var attributes = new Attributes();    
        
        attributes.increaseAttribute(AttributeEnum.ATK, 5);
        assertEquals(5, attributes.seeAttribute(AttributeEnum.ATK));
        }


        @Test
        void mustDecreaseCorrectly() {
            var attributes = new Attributes();
            attributes.increaseAttribute(AttributeEnum.DEF, 10);
            attributes.decreaseAttribute(AttributeEnum.DEF, 3);
            assertEquals(7, attributes.seeAttribute(AttributeEnum.DEF));
        }

        @Test
        void mustSeeAttributeWithoutModifying() {
            var attributes = new Attributes();
            attributes.increaseAttribute(AttributeEnum.CHA, 2);
            int value = attributes.seeAttribute(AttributeEnum.CHA);
            value = 5; // Modify the local variable to ensure it doesn't affect the original attribute
            assertEquals(2, attributes.seeAttribute(AttributeEnum.CHA)); // The original attribute
        }

        @Test
        void cannotDecreaseBelowZero() {
            var attributes = new Attributes();
            
            assertThrows(IllegalArgumentException.class , ()-> attributes.decreaseAttribute(AttributeEnum.ATK, -5)); // This should throw an exception since we cannot decrease below zero
        }
            
        @Test
        void cannotIncreaseByNegativeAmount() {
            var attributes = new Attributes();
            
            assertThrows(IllegalArgumentException.class , ()-> attributes.increaseAttribute(AttributeEnum.ATK, -5)); // This should throw an exception since we cannot increase by a negative amount
        }

        @Test
        void cannotDecreaseByNegativeAmount() {
            var attributes = new Attributes();
            
            assertThrows(IllegalArgumentException.class , ()-> attributes.decreaseAttribute(AttributeEnum.ATK, -5)); // This should throw an exception since we cannot decrease by a negative amount
        }


        @Test
        void mustResetAttributes() {
            var attributes = new Attributes();
            attributes.increaseAttribute(AttributeEnum.ATK, 5);
            attributes.increaseAttribute(AttributeEnum.DEF, 3);
            attributes.reset();
            assertEquals(0, attributes.seeAttribute(AttributeEnum.ATK));
            assertEquals(0, attributes.seeAttribute(AttributeEnum.DEF));
        }
        
        @Test
        void cannotDecreaseAttributeBelowZero() {
            var attributes = new Attributes();
            attributes.increaseAttribute(AttributeEnum.ATK, 5);
            
            assertThrows(IllegalArgumentException.class, () -> {
                attributes.decreaseAttribute(AttributeEnum.ATK, 10); // Attempt to decrease below zero
            });
        }
      
    }

    
}
