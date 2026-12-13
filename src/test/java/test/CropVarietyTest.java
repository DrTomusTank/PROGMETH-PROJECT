/* Little Sprout Farm: tests of what makes each kind of crop different. */
package test;

import static org.junit.jupiter.api.Assertions.*;

import entity.base.Crop;
import entity.crop.Carrot;
import entity.crop.Strawberry;
import logic.enums.Season;
import logic.enums.Weather;
import org.junit.jupiter.api.Test;

class CropVarietyTest {
    private void rain(Crop crop, int days, Season season) {
        for (int i = 0; i < days; i++) {
            crop.onNewDay(Weather.RAINY, season);
        }
    }

    @Test
    void testCarrotDiesInSummer() {
        Carrot carrot = new Carrot();
        rain(carrot, 1, Season.SUMMER);
        assertTrue(carrot.isDead());
        assertEquals("crop_dead", carrot.getImageKey());
    }

    @Test
    void testStrawberryRegrowsAfterThreeDays() {
        Strawberry strawberry = new Strawberry();
        rain(strawberry, 6, Season.SPRING);
        assertNotNull(strawberry.harvest());
        assertFalse(strawberry.isRemovedAfterHarvest());
        rain(strawberry, 2, Season.SPRING);
        assertFalse(strawberry.isReadyToHarvest());
        rain(strawberry, 1, Season.SPRING);
        assertTrue(strawberry.isReadyToHarvest());
    }

    @Test
    void testToStringShowsGrowth() {
        Carrot carrot = new Carrot();
        rain(carrot, 1, Season.SPRING);
        assertEquals("CARROT day 1/3", carrot.toString());
    }
}
