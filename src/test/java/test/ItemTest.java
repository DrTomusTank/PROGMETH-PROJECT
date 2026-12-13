/* Little Sprout Farm: tests of items, seeds and the tools' own names and sounds. */
package test;

import static org.junit.jupiter.api.Assertions.*;

import entity.base.Crop;
import entity.farm.Farm;
import entity.item.AnimalFeed;
import entity.item.Produce;
import entity.item.Seed;
import entity.tool.Hoe;
import entity.tool.Sickle;
import entity.tool.WateringCan;
import logic.enums.CropType;
import logic.enums.ProduceType;
import org.junit.jupiter.api.Test;

class ItemTest {
    private final Farm farm = new Farm();

    @Test
    void testEqualityUsesTheName() {
        assertEquals(new Produce(ProduceType.EGG), new Produce(ProduceType.EGG));
        assertEquals(new Produce(ProduceType.EGG).hashCode(),
                new Produce(ProduceType.EGG).hashCode());
        assertNotEquals(new Produce(ProduceType.WHEAT), new Seed(CropType.WHEAT));
        assertNotEquals(new Hoe(), "Hoe");                  // คนละชนิดข้อมูล
        assertEquals("Hoe", new Hoe().toString());
    }

    @Test
    void testEverySeedCreatesItsOwnCrop() {
        for (CropType type : CropType.values()) {
            Crop crop = new Seed(type).createCrop();
            assertEquals(type, crop.getType());
            assertEquals("seed_" + type.name().toLowerCase(), new Seed(type).getImageKey());
        }
    }

    @Test
    void testEachItemKnowsItsSound() {
        assertEquals("till", new Hoe().getSoundKey());
        assertEquals("water", new WateringCan().getSoundKey());
        assertEquals("harvest", new Sickle().getSoundKey());
        assertEquals("plant", new Seed(CropType.CORN).getSoundKey());
        assertEquals("error", new AnimalFeed().getSoundKey());
    }

    @Test
    void testShortNameIsOnlyShorterForTheWateringCan() {
        assertEquals("Water", new WateringCan().getShortName());
        assertEquals("Hoe", new Hoe().getShortName());
    }

    @Test
    void testOnlyUsefulItemsCanBeHeld() {
        assertTrue(new Hoe().isHoldable(farm));
        assertTrue(new Seed(CropType.WHEAT).isHoldable(farm));
        assertTrue(new AnimalFeed().isHoldable(farm));
        assertTrue(new Produce(ProduceType.MILK).isHoldable(farm));   // เครื่องทำชีสรับ
        assertFalse(new Produce(ProduceType.EGG).isHoldable(farm));   // ไม่มีเครื่องรับ
    }

    @Test
    void testImageKeys() {
        assertEquals("feed", new AnimalFeed().getImageKey());
        assertEquals("produce_egg", new Produce(ProduceType.EGG).getImageKey());
        assertEquals("tool_hoe", new Hoe().getImageKey());
    }
}
