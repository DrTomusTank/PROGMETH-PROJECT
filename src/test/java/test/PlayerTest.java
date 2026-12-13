/* Little Sprout Farm: tests of money and energy. */
package test;

import static org.junit.jupiter.api.Assertions.*;

import logic.exception.NotEnoughEnergyException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import logic.exception.InvalidActionException;
import logic.exception.NotEnoughMoneyException;
import logic.player.Player;

class PlayerTest {

    private Player player;

    @BeforeEach
    void setUp() {
        player = new Player();
    }

    @Test
    void testStartValues() {
        assertEquals(500, player.getMoney());
        assertEquals(30, player.getEnergy());
        assertNull(player.getHeldItem());
    }

    @Test
    void testSpend() throws NotEnoughMoneyException {
        player.spend(200);
        assertEquals(300, player.getMoney());
    }

    @Test
    void testSpendTooMuch() {
        assertThrows(NotEnoughMoneyException.class, () -> player.spend(600));
        assertEquals(500, player.getMoney());
    }

    @Test
    void testEarn() {
        player.earn(100);                          // ทำ: ได้เงิน 100
        assertEquals(600, player.getMoney());      // เช็ก: ต้องมี 600
    }

    @Test
    void testUseEnergy() throws InvalidActionException {
        player.useEnergy();                        // ใช้ 1
        assertEquals(29, player.getEnergy());
    }

    @Test
    void testNoEnergy() throws NotEnoughEnergyException {
        for (int i = 0; i < 30; i++) {
            player.useEnergy();
        }
        assertEquals(0, player.getEnergy());

        assertThrows(NotEnoughEnergyException.class, () -> player.useEnergy());
    }

    @Test
    void testToStringShowsMoneyAndEnergy() {
        assertEquals("Player money=500 energy=30", new Player().toString());
    }
}
