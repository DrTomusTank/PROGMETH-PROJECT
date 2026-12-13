/* Little Sprout Farm: the kinds of crop with their seed price, growing days and seasons. */
package logic.enums;

import java.util.List;

/** The kinds of crop with their price, growing days and seasons. */
public enum CropType {
    /** Wheat. */
    WHEAT(10, 3, ProduceType.WHEAT, Season.SPRING, Season.SUMMER, Season.AUTUMN),
    /** Carrot. */
    CARROT(15, 3, ProduceType.CARROT, Season.SPRING, Season.AUTUMN),
    /** Corn. */
    CORN(40, 5, ProduceType.CORN, Season.SUMMER),
    /** Tomato. */
    TOMATO(50, 5, ProduceType.TOMATO, Season.SPRING, Season.SUMMER,
            Season.AUTUMN, Season.WINTER),
    /** Strawberry. */
    STRAWBERRY(60, 6, ProduceType.STRAWBERRY, Season.SPRING, Season.SUMMER,
            Season.AUTUMN, Season.WINTER);

    private final int seedPrice;
    private final int daysToGrow;
    private final ProduceType produce;
    private final List<Season> seasons;

    CropType(int seedPrice, int daysToGrow, ProduceType produce, Season... seasons) {
        this.seedPrice = seedPrice;
        this.daysToGrow = daysToGrow;
        this.produce = produce;
        this.seasons = List.of(seasons);
    }

    /**
     * Returns the price of one seed.
     *
     * @return the price of one seed
     */
    public int getSeedPrice() {
        return seedPrice;
    }

    /**
     * Returns the watered days needed to ripen.
     *
     * @return the watered days needed to ripen
     */
    public int getDaysToGrow() {
        return daysToGrow;
    }

    /**
     * Returns what the crop gives.
     *
     * @return what the crop gives
     */
    public ProduceType getProduce() {
        return produce;
    }

    /**
     * Tells whether the crop lives in a season.
     *
     * @param season the season
     * @return true if it can grow
     */
    public boolean canGrowIn(Season season) {
        return seasons.contains(season);
    }
}
