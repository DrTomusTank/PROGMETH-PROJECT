/* Little Sprout Farm: anything that changes when a new day starts. */
package entity.base;

import logic.enums.Season;
import logic.enums.Weather;

/** Something that changes when a new day starts. */
public interface DailyUpdatable {
    /**
     * Updates this object for the new day.
     *
     * @param lastWeather the weather of the day that ended
     * @param newSeason the season of the new day
     */
    void onNewDay(Weather lastWeather, Season newSeason);
}
