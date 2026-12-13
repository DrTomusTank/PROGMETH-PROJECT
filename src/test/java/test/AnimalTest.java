/* Little Sprout Farm: tests of feeding and collecting from animals. */
package test;

import static org.junit.jupiter.api.Assertions.*;

import entity.animal.Chicken;
import entity.animal.Cow;
import entity.animal.Sheep;
import entity.base.Animal;
import entity.item.AnimalFeed;
import entity.item.Produce;
import logic.enums.ProduceType;
import logic.enums.Season;
import logic.enums.Weather;
import logic.exception.InvalidActionException;
import logic.player.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AnimalTest {
    private Player player;

    @BeforeEach                          // ทำก่อนทุกข้อ ผู้เล่นใหม่เสมอ
    void setUp() {
        player = new Player();
    }

    private void feedAndSleep(Animal animal, int days) {   // ตัวช่วย: ให้กินแล้วนอน
        for (int i = 0; i < days; i++) {
            animal.feed();
            animal.onNewDay(Weather.SUNNY, Season.SPRING);
        }
    }

    @Test
    void testUnfedDaysDoNotCount() {
        Animal chicken = new Chicken();
        chicken.onNewDay(Weather.SUNNY, Season.SPRING);    // นอนโดยไม่ให้กิน
        assertFalse(chicken.isProductReady());             // ต้องไม่มีไข่
    }

    @Test
    void testReadyAfterInterval() {
        Animal cow = new Cow();
        feedAndSleep(cow, 1);
        assertFalse(cow.isProductReady());                 // วันเดียว ยังไม่มีนม
        feedAndSleep(cow, 1);
        assertTrue(cow.isProductReady());                  // ครบ 2 วัน

        Animal sheep = new Sheep();
        feedAndSleep(sheep, 2);
        assertFalse(sheep.isProductReady());
        feedAndSleep(sheep, 1);
        assertTrue(sheep.isProductReady());                // ครบ 3 วัน
    }

    @Test
    void testFeedingUsesOneFeed() throws InvalidActionException {
        AnimalFeed feed = new AnimalFeed();
        player.getInventory().add(feed, 2);
        player.setHeldItem(feed);
        Animal chicken = new Chicken();
        chicken.interact(player);
        assertTrue(chicken.isFedToday());
        assertEquals(1, player.getInventory().count(feed));    // 2 เหลือ 1
        assertThrows(InvalidActionException.class, () -> chicken.interact(player));
        assertEquals(1, player.getInventory().count(feed));    // ให้ซ้ำ อาหารต้องไม่หาย
    }

    @Test
    void testCollectWithEmptyHand() throws InvalidActionException {
        Animal chicken = new Chicken();
        feedAndSleep(chicken, 1);
        chicken.interact(player);                              // ไม่ถืออะไร = เก็บ
        assertEquals(1, player.getInventory().count(new Produce(ProduceType.EGG)));
        assertFalse(chicken.isProductReady());
    }

    @Test
    void testNothingToCollect() {
        assertThrows(InvalidActionException.class, () -> new Chicken().interact(player));
    }

    @Test
    void testEachAnimalHasItsNameAndSound() {
        assertEquals("Chicken", new Chicken().getName());
        assertEquals("cluck", new Chicken().getSoundKey());
        assertEquals("moo", new Cow().getSoundKey());
        assertEquals("baa", new Sheep().getSoundKey());
        assertEquals("Cow fed=false ready=false", new Cow().toString());
    }
}
