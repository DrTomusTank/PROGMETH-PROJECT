/* Little Sprout Farm: tests of buying, selling and prices. */
package test;

import static org.junit.jupiter.api.Assertions.*;

import entity.animal.Chicken;
import entity.farm.Farm;
import entity.item.Produce;
import entity.item.Seed;
import logic.enums.CropType;
import logic.enums.ProduceType;
import logic.enums.Season;
import logic.enums.Weather;
import logic.exception.InvalidActionException;
import logic.exception.NotEnoughMoneyException;
import logic.game.Market;
import logic.player.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Random;

class MarketTest {
    private Market market;
    private Player player;

    @BeforeEach                                  // ทำก่อนทุกข้อ ตลาดใหม่ ผู้เล่นใหม่
    void setUp() {
        market = new Market(new Random(42));
        player = new Player();
    }

    @Test
    void testPricesStayInRange() {               // ผ่านไป 200 วัน ราคาต้องไม่หลุดช่วง
        for (int day = 0; day < 200; day++) {
            market.onNewDay(Weather.SUNNY, Season.SPRING);
            for (ProduceType type : ProduceType.values()) {
                assertTrue(market.getMultiplier(type) >= 0.7);
                assertTrue(market.getMultiplier(type) <= 1.5);
            }
        }
    }

    @Test
    void testBuySeed() throws InvalidActionException {
        market.buySeed(player, CropType.CORN);
        assertEquals(460, player.getMoney());    // 500 - 40
        assertEquals(1, player.getInventory().count(new Seed(CropType.CORN)));
    }

    @Test
    void testFailedBuyChangesNothing() throws InvalidActionException {
        player.spend(495);                       // เหลือ 5 ทอง
        assertThrows(NotEnoughMoneyException.class, () -> market.buySeed(player, CropType.CORN));
        Farm farm = new Farm();
        assertThrows(NotEnoughMoneyException.class,
                () -> market.buyAnimal(player, farm, new Chicken()));
        assertEquals(5, player.getMoney());
        assertTrue(player.getInventory().getItems().isEmpty());
        assertTrue(farm.getAnimals().isEmpty());
    }

    @Test
    void testFullBarnKeepsMoney() throws InvalidActionException {
        Farm farm = new Farm();
        for (int i = 0; i < Farm.MAX_ANIMALS; i++) {
            farm.addAnimal(new Chicken());       // ใส่จนคอกเต็ม
        }
        assertThrows(InvalidActionException.class,
                () -> market.buyAnimal(player, farm, new Chicken()));
        assertEquals(500, player.getMoney());    // ซื้อไม่ได้ เงินต้องไม่หาย
    }

    @Test
    void testSellAddsGold() throws InvalidActionException {
        player.getInventory().add(new Produce(ProduceType.EGG), 1);
        market.sell(player, ProduceType.EGG);
        assertEquals(530, player.getMoney());    // 500 + 30
        assertThrows(InvalidActionException.class, () -> market.sell(player, ProduceType.EGG));
    }
}
