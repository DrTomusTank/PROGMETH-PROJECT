/* Little Sprout Farm: tests of orders and the order board. */
package test;

import static org.junit.jupiter.api.Assertions.*;

import entity.item.Produce;
import logic.enums.ProduceType;
import logic.enums.Season;
import logic.enums.Weather;
import logic.exception.InvalidActionException;
import logic.game.Order;
import logic.game.OrderBoard;
import logic.player.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.EnumMap;
import java.util.Map;
import java.util.Random;

class OrderTest {
    private Player player;
    private Order order;

    @BeforeEach
    void setUp() {
        player = new Player();                               // ใบสั่ง: ไข่ 2 ได้ 100 มี 3 วัน
        order = new Order(new EnumMap<>(Map.of(ProduceType.EGG, 2)), 100, 3);
    }

    @Test
    void testCannotFulfillWithoutItems() {                   // ไม่มีของ ส่งไม่ได้
        assertFalse(order.canFulfill(player.getInventory()));
        assertThrows(InvalidActionException.class, () -> order.fulfill(player));
        assertEquals(500, player.getMoney());
    }

    @Test
    void testFulfillTakesItemsAndPays() throws InvalidActionException {
        player.getInventory().add(new Produce(ProduceType.EGG), 3);
        order.fulfill(player);
        assertEquals(600, player.getMoney());                // ได้ 100
        assertEquals(1, player.getInventory().count(new Produce(ProduceType.EGG)));  // เหลือ 1
    }

    @Test
    void testExpires() {                                     // ครบ 3 วันจึงหมดอายุ
        order.countDown();
        order.countDown();
        assertFalse(order.isExpired());
        order.countDown();
        assertTrue(order.isExpired());
    }

    @Test
    void testBoardStaysFull() {                              // ผ่าน 20 คืน ต้องมี 3 ใบเสมอ
        OrderBoard board = new OrderBoard(new Random(42));
        for (int day = 0; day < 20; day++) {
            board.onNewDay(Weather.SUNNY, Season.WINTER);
            assertEquals(OrderBoard.MAX_ORDERS, board.getOrders().size());
        }
    }

    @Test
    void testDeliveringTheHeldItemEmptiesTheHand() throws InvalidActionException {
        Produce egg = new Produce(ProduceType.EGG);
        player.getInventory().add(egg, 2);
        player.setHeldItem(egg);
        order.fulfill(player);                               // ส่งไข่ที่ถืออยู่จนหมด
        assertNull(player.getHeldItem());
    }

    @Test
    void testToStringShowsRewardAndDays() {
        assertEquals("Order {EGG=2} reward 100, 3 day(s) left", order.toString());
    }
}
