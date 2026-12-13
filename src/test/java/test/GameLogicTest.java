/* Little Sprout Farm: tests of the game rules. */
package test;

import static org.junit.jupiter.api.Assertions.*;

import entity.item.Seed;
import entity.tool.Hoe;
import entity.tool.WateringCan;
import logic.enums.CropType;
import logic.enums.Season;
import logic.enums.Weather;
import logic.exception.InvalidActionException;
import logic.game.GameLogic;
import logic.player.Player;
import org.junit.jupiter.api.BeforeEach;
import entity.animal.Chicken;
import entity.item.AnimalFeed;
import org.junit.jupiter.api.Test;

class GameLogicTest {
    private GameLogic game;

    @BeforeEach
    void setUp() {
        game = GameLogic.getInstance();      // ได้ตัวเดิมทุกข้อ
        game.resetGame(42);                    // จึงต้องล้างเกมก่อนเสมอ
    }

    private void sleepUntilOver() {
        for (int day = 0; day < GameLogic.LAST_DAY; day++) {
            game.endDay();
        }
    }

    @Test
    void testFailedActionUsesNoEnergy() {
        game.getPlayer().setHeldItem(new WateringCan());
        assertNotNull(game.interactTile(0, 0));      // รดน้ำหญ้า ไม่ได้
        assertNotNull(game.interactTile(-1, 0));     // นอกฟาร์ม ไม่ได้
        assertEquals(Player.MAX_ENERGY, game.getPlayer().getEnergy());
    }

    @Test
    void testSuccessfulActionUsesOneEnergy() {
        game.getPlayer().setHeldItem(new Hoe());
        assertNull(game.interactTile(0, 0));         // null = สำเร็จ
        assertEquals(Player.MAX_ENERGY - 1, game.getPlayer().getEnergy());
    }

    @Test
    void testNoEnergyBlocksAction() throws InvalidActionException {
        for (int i = 0; i < Player.MAX_ENERGY; i++) {
            game.getPlayer().useEnergy();            // ใช้พลังจนหมด
        }
        game.getPlayer().setHeldItem(new Hoe());
        assertEquals("Too tired!", game.interactTile(0, 0));
    }

    @Test
    void testEndDayGrowsWateredCropAndRefillsEnergy() {
        game.getPlayer().setHeldItem(new Hoe());
        game.interactTile(0, 0);                             // พรวน
        assertNull(game.buySeed(CropType.WHEAT));
        game.getPlayer().setHeldItem(new Seed(CropType.WHEAT));
        assertNull(game.interactTile(0, 0));                 // ปลูก
        game.getPlayer().setHeldItem(new WateringCan());
        assertNull(game.interactTile(0, 0));                 // รดน้ำ
        game.endDay();
        assertEquals(1, game.getFarm().getTile(0, 0).getCrop().getGrowthDay());
        assertEquals(Player.MAX_ENERGY, game.getPlayer().getEnergy());
        assertEquals(2, game.getClock().getDay());
    }

    @Test
    void testGameEndsAfterLastDay() {
        for (int day = 1; day < GameLogic.LAST_DAY; day++) {
            game.endDay();
        }
        assertFalse(game.isGameOver());              // วันที่ 28 ยังเล่นได้
        game.endDay();
        assertTrue(game.isGameOver());
        assertFalse(game.isWin());                   // เงินไม่ถึง แพ้
    }

    @Test
    void testExactlyTheGoalWins() {
        game.getPlayer().earn(GameLogic.GOAL - game.getPlayer().getMoney());
        sleepUntilOver();
        assertTrue(game.isWin());                    // 3000 พอดี ชนะ
    }

    @Test
    void testNeverRainsInWinter() {
        for (int day = 1; day < GameLogic.LAST_DAY; day++) {
            game.endDay();
            if (Season.WINTER.equals(game.getClock().getSeason())) {
                assertEquals(Weather.SUNNY, game.getWeather().getToday());
            }
        }
    }

    @Test
    void testBuyingAndUsingAnimalsAndMachines() {
        GameLogic logic = GameLogic.getInstance();
        logic.resetGame(1);
        assertNull(logic.buyAnimal(new Chicken()));          // null = สำเร็จ
        assertNull(logic.buyFeed());
        logic.getPlayer().setHeldItem(new AnimalFeed());
        assertNull(logic.interactAnimal(0));                 // ให้อาหาร
        assertEquals(29, logic.getPlayer().getEnergy());
        assertNotNull(logic.interactProcessor(0));           // ถืออาหาร เครื่องไม่รับ
        assertEquals(29, logic.getPlayer().getEnergy());     // ไม่สำเร็จ ไม่เสียพลัง
    }
}
