/* Little Sprout Farm: tests of crop growth. */
package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import entity.base.Crop;
import entity.crop.Wheat;
import entity.item.Produce;
import logic.enums.ProduceType;
import logic.enums.Season;
import logic.enums.Weather;

class CropTest {

    private Crop crop;

    @BeforeEach
    void setUp() {
        crop = new Wheat();
    }

    @Test
    void testGrowWhenWatered() {
        crop.water();                                          // รดน้ำ
        crop.onNewDay(Weather.SUNNY, Season.SPRING);  // ข้ามคืน: เมื่อวานแดดออก ยังเป็นฤดูใบไม้ผลิ
        assertEquals(1, crop.getGrowthDay());         // ต้องโต 1 วัน
    }

    @Test
    void testNoGrowWithoutWater() {
        crop.onNewDay(Weather.SUNNY, Season.SPRING);
        assertEquals(0, crop.getGrowthDay());
    }

    @Test
    void testRainCountsAsWater() {
        crop.onNewDay(Weather.RAINY, Season.SPRING);
        assertEquals(1, crop.getGrowthDay());
    }

    @Test
    void testDiesAfterTwoDryDays() {
        crop.onNewDay(Weather.SUNNY, Season.SPRING);
        assertFalse(crop.isDead());
        crop.onNewDay(Weather.SUNNY, Season.SPRING);
        assertTrue(crop.isDead());
    }

    @Test
    void testDiesInWrongSeason() {
        crop.water();
        crop.onNewDay(Weather.SUNNY, Season.WINTER);
        assertTrue(crop.isDead());
    }

    @Test
    void testHarvestTooEarly() {
        assertNull(crop.harvest());
    }

    @Test
    void testHarvestWhenReady() {
        for (int i = 0; i < 3; i++) {
            crop.water();
            crop.onNewDay(Weather.SUNNY, Season.SPRING);
        }
        assertTrue(crop.isReadyToHarvest());

        Produce produce = crop.harvest();
        assertNotNull(produce);
        assertEquals(ProduceType.WHEAT, produce.getType());
    }

    @Test
    void testDeadCropStaysDead() {
        crop.onNewDay(Weather.SUNNY, Season.WINTER);     // ข้ามคืนเข้าหน้าหนาว → ตาย
        crop.water();                                    // รดน้ำ
        crop.onNewDay(Weather.RAINY, Season.SPRING);     // ข้ามคืนด้วยฝน ใบไม้ผลิ

        assertTrue(crop.isDead());                       // ยังตายอยู่
        assertEquals(0, crop.getGrowthDay());            // ไม่โต
    }
}
