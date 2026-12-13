/* Little Sprout Farm: tests of the game's own exceptions. */
package test;

import static org.junit.jupiter.api.Assertions.*;

import logic.exception.InvalidActionException;
import logic.exception.InventoryFullException;
import logic.exception.NotEnoughEnergyException;
import logic.exception.NotEnoughMoneyException;
import org.junit.jupiter.api.Test;

class ExceptionTest {
    @Test
    void testEachExceptionHasItsMessage() {
        assertEquals("Your bag is full!", new InventoryFullException().getMessage());
        assertEquals("Too tired!", new NotEnoughEnergyException().getMessage());
        assertEquals("Not enough money!", new NotEnoughMoneyException().getMessage());
        assertEquals("No.", new InvalidActionException("No.").getMessage());
    }

    @Test
    void testAllAreInvalidActions() {                    // จับรวมได้ด้วย catch เดียว
        assertInstanceOf(InvalidActionException.class, new InventoryFullException());
        assertInstanceOf(InvalidActionException.class, new NotEnoughEnergyException());
        assertInstanceOf(InvalidActionException.class, new NotEnoughMoneyException());
    }
}
