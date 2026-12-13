/* Little Sprout Farm: tests of the weather. */
package test;

import logic.enums.Season;
import logic.enums.Weather;
import logic.game.WeatherSystem;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WeatherSystemTest {
    private WeatherSystem weather;

    @BeforeEach
    void setUp() {
        weather = new WeatherSystem(new Random(42));
    }

    @Test
    void testFirstDayIsSunny() {
        assertEquals(Weather.SUNNY, weather.getToday());
    }

    @Test
    void testForecastComesTrue() {
        for (int day = 0; day < 20; day++) {
            Weather forecast = weather.getForecast();
            weather.advanceDay(Season.SPRING);
            assertEquals(forecast, weather.getToday());      // ที่พยากรณ์ไว้กลายเป็นวันนี้
        }
    }

    @Test
    void testNoRainForecastInWinter() {
        for (int day = 0; day < 50; day++) {
            weather.advanceDay(Season.WINTER);
            assertEquals(Weather.SUNNY, weather.getForecast());
        }
    }
}
