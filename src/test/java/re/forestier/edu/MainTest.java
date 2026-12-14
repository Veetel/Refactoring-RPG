package re.forestier.edu;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.Test;

import re.forestier.edu.affichage.Affichage;

class MainTest {

    @Test
    void mustDisplayTheExampleProgressionWhenStarted() {
        PrintStream originalOutput = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try (PrintStream capturedOutput = new PrintStream(output)) {
            System.setOut(capturedOutput);
            Main.main(new String[0]);
        } finally {
            System.setOut(originalOutput);
        }

        assertTrue(output.toString().contains("Niveau : 2"));
        assertTrue(output.toString().contains("Niveau : 3"));
        assertNotNull(new Main());
        assertNotNull(new Affichage());
    }
}
