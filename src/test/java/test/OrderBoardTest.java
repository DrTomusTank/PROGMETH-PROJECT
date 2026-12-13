/* Little Sprout Farm: tests of delivering orders from the board. */
package test;

import logic.enums.ProduceType;
import logic.exception.InvalidActionException;
import logic.game.Order;
import logic.game.OrderBoard;
import logic.player.Player;
import entity.item.Produce;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OrderBoardTest {
    private OrderBoard board;
    private Player player;

    @BeforeEach
    void setUp() {
        board = new OrderBoard(new Random(42));
        player = new Player();
    }

    @Test
    void testDeliverRemovesTheOrder() throws InvalidActionException {
        Order order = board.getOrders().get(0);
        for (Map.Entry<ProduceType, Integer> entry : order.getRequired().entrySet()) {
            player.getInventory().add(new Produce(entry.getKey()), entry.getValue());
        }
        int moneyBefore = player.getMoney();
        board.deliver(0, player);
        assertEquals(moneyBefore + order.getReward(), player.getMoney());
        assertEquals(OrderBoard.MAX_ORDERS - 1, board.getOrders().size());
    }

    @Test
    void testFailedDeliveryKeepsTheOrder() {
        Order order = board.getOrders().get(0);
        assertThrows(InvalidActionException.class, () -> board.deliver(0, player));
        assertSame(order, board.getOrders().get(0));
    }

    @Test
    void testDeliverMissingOrder() {
        assertThrows(InvalidActionException.class, () -> board.deliver(9, player));
    }
}
