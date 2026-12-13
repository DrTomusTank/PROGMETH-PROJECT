/* Little Sprout Farm: tests of days and seasons. */
package test;

import static org.junit.jupiter.api.Assertions.*;

import logic.enums.Season;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import logic.game.GameClock;

public class GameClockTest {
    private GameClock clock;

    @BeforeEach
    void setUp() {
        clock = new GameClock();
    }

    @Test
    void testStartAndNextDay() {
        assertEquals(1, clock.getDay());
        clock.advanceDay();
        assertEquals(2, clock.getDay());
    }

    @Test
    void testSeasonBoundaries() {
        assertEquals(Season.SPRING, clock.getSeasonOfDay(1));
        assertEquals(Season.SPRING, clock.getSeasonOfDay(7));
        assertEquals(Season.SUMMER, clock.getSeasonOfDay(8));
        assertEquals(Season.SUMMER, clock.getSeasonOfDay(14));
        assertEquals(Season.AUTUMN, clock.getSeasonOfDay(15));
        assertEquals(Season.AUTUMN, clock.getSeasonOfDay(21));
        assertEquals(Season.WINTER, clock.getSeasonOfDay(22));
        assertEquals(Season.WINTER, clock.getSeasonOfDay(28));
    }

    @Test
    void testDayAfterLastDoesNotCrash() {
        assertEquals(Season.SPRING, clock.getSeasonOfDay(29));
    }

    @Test
    void testToString() {
        assertEquals("Day 1 · Spring", clock.toString());
    }

    @Test
    void testSeasonOfTomorrow() {
        GameClock clock = new GameClock();
        for (int i = 0; i < 6; i++) {
            clock.advanceDay();                              // วันที่ 7 วันสุดท้ายของฤดู
        }
        assertEquals(Season.SPRING, clock.getSeason());
        assertEquals(Season.SUMMER, clock.getSeasonOfTomorrow());
    }
}
