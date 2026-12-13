/* Little Sprout Farm: counts the days and tells the season. */
package logic.game;

import logic.enums.Season;

/** Counts the days and tells the season. */
public class GameClock {
    private static final int DAYS_PER_SEASON = 7;
    private static final int FIRST_DAY = 1;
    private int day = FIRST_DAY;

    /** Creates a clock at day 1. */
    public GameClock() {
    }

    /**
     * Returns the current day, starting at 1.
     *
     * @return the current day, starting at 1
     */
    public int getDay() {
        return day;
    }

    /** Moves to the next day. */
    public void advanceDay() {
        day++;
    }

    /**
     * Returns the season of any day.
     *
     * @param dayNumber the day, starting at 1
     * @return the season of that day
     */
    public Season getSeasonOfDay(int dayNumber) {
        Season[] seasons = Season.values();
        return seasons[((dayNumber - FIRST_DAY) / DAYS_PER_SEASON) % seasons.length];
    }

    /**
     * Returns the current season.
     *
     * @return the current season
     */
    public Season getSeason() {
        return getSeasonOfDay(day);
    }

    @Override
    public String toString() {
        String name = getSeason().name();
        return "Day " + day + " · " + name.charAt(0) + name.substring(1).toLowerCase();
    }

    /**
     * Returns the season of the next day.
     *
     * @return the season of tomorrow
     */
    public Season getSeasonOfTomorrow() {
        return getSeasonOfDay(day + 1);
    }
}
