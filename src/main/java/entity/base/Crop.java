/* Little Sprout Farm: a planted crop that grows a day at a time and can die. */
package entity.base;

import entity.item.Produce;
import logic.enums.CropType;
import logic.enums.Season;
import logic.enums.Weather;

/** A planted crop that grows when watered and can die. */
public abstract class Crop implements DailyUpdatable {
    private static final int STAGE_SEED = 0;
    private static final int STAGE_SPROUT = 1;
    private static final int STAGE_GROWING = 2;
    private static final int STAGE_READY = 3;
    private static final int STAGE_DEAD = 4;
    private static final int DEFAULT_MAX_DRY_DAYS = 2;
    private static final int GROWTH_HALVES = 2;

    private final CropType type;
    private int growthDay;
    private boolean isWateredToday;
    private int dryDays;
    private boolean isDead;

    /**
     * Creates a newly planted crop.
     *
     * @param type the kind of crop
     */
    protected Crop(CropType type) {
        this.type = type;
    }

    /** Waters the crop for today; a dead crop ignores it. */
    public void water() {
        if (!isDead) {
            isWateredToday = true;
        }
    }

    /**
     * Tells whether the crop was watered today.
     *
     * @return true if it was watered
     */
    public boolean isWateredToday() {
        return isWateredToday;
    }

    /**
     * Tells whether the crop is ripe.
     *
     * @return true if it is alive and fully grown
     */
    public boolean isReadyToHarvest() {
        return !isDead && (growthDay >= type.getDaysToGrow());
    }

    /**
     * Returns the kind of crop.
     *
     * @return the kind of crop
     */
    public CropType getType() {
        return type;
    }

    /**
     * Returns the number of days it has grown.
     *
     * @return the number of days it has grown
     */
    public int getGrowthDay() {
        return growthDay;
    }

    /**
     * Changes how far the crop has grown.
     *
     * @param growthDay the new number of grown days
     */
    protected void setGrowthDay(int growthDay) {
        this.growthDay = growthDay;
    }

    /**
     * Tells whether the crop has died.
     *
     * @return true if it is dead
     */
    public boolean isDead() {
        return isDead;
    }

    /**
     * Returns the stage used to pick a picture.
     *
     * @return 0 seed, 1 sprout, 2 growing, 3 ready, 4 dead
     */
    public int getGrowthStage() {
        if (isDead) {
            return STAGE_DEAD;
        } else if (isReadyToHarvest()) {
            return STAGE_READY;
        } else if (growthDay == 0) {
            return STAGE_SEED;
        } else if ((growthDay * GROWTH_HALVES) < type.getDaysToGrow()) {
            return STAGE_SPROUT;
        } else {
            return STAGE_GROWING;
        }
    }

    /**
     * Returns the name of the picture.
     *
     * @return the name of the picture
     */
    public String getImageKey() {
        int stage = getGrowthStage();
        if (stage == STAGE_SEED) {
            return "crop_seed";
        } else if (stage == STAGE_DEAD) {
            return "crop_dead";
        } else {
            return "crop_" + type.name().toLowerCase() + "_" + stage;
        }
    }

    /**
     * Returns the number of dry days that kills the crop.
     *
     * @return the number of dry days that kills the crop
     */
    protected int getMaxDryDays() {
        return DEFAULT_MAX_DRY_DAYS;
    }

    @Override
    public void onNewDay(Weather lastWeather, Season newSeason) {
        if (isDead) {
            return;
        }
        if (!type.canGrowIn(newSeason)) {
            isDead = true;
            return;
        }
        if (isWateredToday || (Weather.RAINY.equals(lastWeather))) {
            grow();
        } else {
            stayDry();
        }
        isWateredToday = false;
    }

    private void grow() {
        if (growthDay < type.getDaysToGrow()) {
            growthDay++;
        }
        dryDays = 0;
    }

    private void stayDry() {
        dryDays++;
        if (dryDays >= getMaxDryDays()) {
            isDead = true;
        }
    }

    /**
     * Takes the produce from a ripe crop.
     *
     * @return the produce, or null if it is not ready
     */
    public Produce harvest() {
        if (!isReadyToHarvest()) {
            return null;
        }
        return new Produce(type.getProduce());
    }

    /**
     * Tells whether harvesting removes the crop.
     *
     * @return true if the tile becomes empty
     */
    public boolean isRemovedAfterHarvest() {
        return true;
    }

    @Override
    public String toString() {
        String state = isDead ? " dead" : "";
        return type.name() + " day " + growthDay + "/" + type.getDaysToGrow() + state;
    }
}
