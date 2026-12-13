/* Little Sprout Farm: tests of crops that regrow. */
package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import entity.base.Crop;
import entity.crop.Tomato;
import logic.enums.Season;
import logic.enums.Weather;

class RegrowableCropTest {

    private Crop crop;

    @BeforeEach
    void setUp() {
        crop = new Tomato();
    }

    private void waterAndSleep(int days) {
        for (int i = 0; i < days; i++) {
            crop.water();
            crop.onNewDay(Weather.SUNNY, Season.SUMMER);
        }
    }

    @Test
    void testNotRemovedAfterHarvest() {
        assertFalse(crop.isRemovedAfterHarvest());
    }

    @Test
    void testGrowthGoesBackAfterHarvest() {
        waterAndSleep(5);
        assertNotNull(crop.harvest());
        assertEquals(3, crop.getGrowthDay());
    }

    @Test
    void testReadyAgainAfterRegrow() {
        waterAndSleep(5);
        crop.harvest();
        assertFalse(crop.isReadyToHarvest());
        waterAndSleep(2);
        assertTrue(crop.isReadyToHarvest());
    }

    @Test
    void testHarvestTooEarlyKeepsGrowth() {
        assertNull(crop.harvest());
        assertEquals(0, crop.getGrowthDay());
    }
}
