/* Little Sprout Farm: today's weather and the forecast; no rain in winter. */
package logic.game;

import logic.enums.Season;
import logic.enums.Weather;

import java.util.Random;

/** Today's weather and the forecast; it never rains in winter. */
public class WeatherSystem {
    private static final double RAIN_CHANCE = 0.3;    // โอกาสฝนตก 30%

    private final Random random;                      // เครื่องสุ่ม
    private Weather today = Weather.SUNNY;            // วันนี้ วันแรกแดดออก
    private Weather tomorrow;                         // พรุ่งนี้

    /**
     * Creates the weather; the first day is sunny.
     *
     * @param random source of rain
     */
    public WeatherSystem(Random random) {
        this.random = random;
        this.tomorrow = roll(Season.SPRING);          // สุ่มพรุ่งนี้ไว้เลย
    }

    /**
     * Makes the forecast today's weather and rolls a new one.
     *
     * @param seasonOfTomorrow season used for the new forecast
     */
    public void advanceDay(Season seasonOfTomorrow) {
        today = tomorrow;                             // ① พรุ่งนี้กลายเป็นวันนี้
        tomorrow = roll(seasonOfTomorrow);            // ② สุ่มพรุ่งนี้ใหม่
    }

    private Weather roll(Season season) {
        if (!Season.WINTER.equals(season) && (random.nextDouble() < RAIN_CHANCE)) {
            return Weather.RAINY;
        }
        return Weather.SUNNY;
    }

    /**
     * Returns today's weather.
     *
     * @return today's weather
     */
    public Weather getToday() {
        return today;
    }

    /**
     * Returns tomorrow's weather.
     *
     * @return tomorrow's weather
     */
    public Weather getForecast() {
        return tomorrow;
    }
}
