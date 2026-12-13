/* Little Sprout Farm: tests of the text shown on screen. */
package test;

import static org.junit.jupiter.api.Assertions.*;

import gui.util.TextFormatter;
import org.junit.jupiter.api.Test;

class TextFormatterTest {
    @Test
    void testFormatsEnumNames() {
        assertEquals("Corn", TextFormatter.formatName("CORN"));
        assertEquals("Wheat Seed", TextFormatter.formatName("WHEAT Seed"));
        assertEquals("Animal Feed", TextFormatter.formatName("ANIMAL_FEED"));
    }
}
