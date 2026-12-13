/* Little Sprout Farm: tests of the corn crop. */
package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import entity.base.Crop;
import entity.crop.Corn;
import logic.enums.Season;
import logic.enums.Weather;

class CornTest {

    private Crop corn;

    @BeforeEach
    void setUp() {
        corn = new Corn();
    }

    @Test
    void testSurvivesTwoDryDays() {
        corn.onNewDay(Weather.SUNNY, Season.SUMMER);
        corn.onNewDay(Weather.SUNNY, Season.SUMMER);
        assertFalse(corn.isDead());
    }

    @Test
    void testDiesOnThirdDryDay() {
        corn.onNewDay(Weather.SUNNY, Season.SUMMER);
        corn.onNewDay(Weather.SUNNY, Season.SUMMER);
        corn.onNewDay(Weather.SUNNY, Season.SUMMER);
        assertTrue(corn.isDead());
    }
}
