/* Little Sprout Farm: tests of the three machines. */
package test;

import static org.junit.jupiter.api.Assertions.*;

import entity.base.Processor;
import entity.item.Produce;
import entity.processor.CheesePress;
import entity.processor.Loom;
import entity.processor.Mill;
import logic.enums.ProduceType;
import logic.enums.Season;
import logic.enums.Weather;
import logic.exception.InvalidActionException;
import logic.player.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProcessorTest {
    private Player player;

    @BeforeEach
    void setUp() {
        player = new Player();
    }

    private void hold(ProduceType type) throws InvalidActionException {   // ใส่กระเป๋าแล้วถือ
        Produce produce = new Produce(type);
        player.getInventory().add(produce, 1);
        player.setHeldItem(produce);
    }

    private void sleep(Processor processor) {                             // ข้ามไป 1 คืน
        processor.onNewDay(Weather.SUNNY, Season.SPRING);
    }

    @Test
    void testRejectsWrongInput() throws InvalidActionException {
        hold(ProduceType.MILK);
        Processor mill = new Mill();
        assertThrows(InvalidActionException.class, () -> mill.interact(player));  // โม่ไม่รับนม
        assertEquals(1, player.getInventory().count(new Produce(ProduceType.MILK)));
    }

    @Test
    void testMillMakesFlourAfterOneDay() throws InvalidActionException {
        hold(ProduceType.WHEAT);
        Processor mill = new Mill();
        mill.interact(player);                                                   // ใส่
        assertTrue(mill.isBusy());
        assertThrows(InvalidActionException.class, () -> mill.interact(player));  // ยังทำอยู่
        sleep(mill);
        assertTrue(mill.isOutputReady());
        mill.interact(player);                                                   // เก็บ
        assertEquals(1, player.getInventory().count(new Produce(ProduceType.FLOUR)));
        assertFalse(mill.isBusy());
    }

    @Test
    void testCheesePressAndLoomTakeTwoDays() throws InvalidActionException {
        hold(ProduceType.MILK);
        Processor press = new CheesePress();
        press.interact(player);
        sleep(press);
        assertFalse(press.isOutputReady());        // คืนเดียวยังไม่เสร็จ
        sleep(press);
        assertTrue(press.isOutputReady());

        hold(ProduceType.WOOL);
        Processor loom = new Loom();
        loom.interact(player);
        sleep(loom);
        sleep(loom);
        assertTrue(loom.isOutputReady());
    }

    @Test
    void testEmptyMachineDoesNothingOvernight() {
        Processor mill = new Mill();
        sleep(mill);
        assertFalse(mill.isOutputReady());
        assertEquals(0, mill.getDaysLeft());
    }

    @Test
    void testToStringShowsWhatIsInside() {
        assertEquals("processor_mill input=null daysLeft=0", new Mill().toString());
    }
}
