/* Little Sprout Farm: tests of the enums that carry the game's numbers. */
package test;

import static org.junit.jupiter.api.Assertions.*;

import logic.enums.CropType;
import logic.enums.ProduceType;
import logic.enums.Season;
import org.junit.jupiter.api.Test;

class EnumTest {
    @Test
    void testCropTypeData() {
        assertEquals(10, CropType.WHEAT.getSeedPrice());
        assertEquals(3, CropType.WHEAT.getDaysToGrow());
        assertEquals(ProduceType.WHEAT, CropType.WHEAT.getProduce());
    }

    @Test
    void testCropsGrowOnlyInTheirSeasons() {
        assertTrue(CropType.CORN.canGrowIn(Season.SUMMER));
        assertFalse(CropType.CORN.canGrowIn(Season.SPRING));
        assertFalse(CropType.CARROT.canGrowIn(Season.SUMMER));
        assertFalse(CropType.WHEAT.canGrowIn(Season.WINTER));
    }

    @Test
    void testTomatoAndStrawberryGrowAllYear() {
        for (Season season : Season.values()) {
            assertTrue(CropType.TOMATO.canGrowIn(season));
            assertTrue(CropType.STRAWBERRY.canGrowIn(season));
        }
    }

    @Test
    void testProcessedGoodsAreWorthMore() {
        assertTrue(ProduceType.FLOUR.getBasePrice() > ProduceType.WHEAT.getBasePrice());
        assertTrue(ProduceType.CHEESE.getBasePrice() > ProduceType.MILK.getBasePrice());
        assertTrue(ProduceType.CLOTH.getBasePrice() > ProduceType.WOOL.getBasePrice());
    }
}
