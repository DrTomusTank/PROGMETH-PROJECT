/* Little Sprout Farm: a crop that stays in the soil and grows fruit again. */
package entity.base;

import entity.item.Produce;
import logic.enums.CropType;

/** A crop that stays in the soil after harvest and grows again. */
public abstract class RegrowableCrop extends Crop {
    private final int regrowDays;

    /**
     * Creates a newly planted regrowable crop.
     *
     * @param type the kind of crop
     * @param regrowDays days to ripen again after harvest
     */
    protected RegrowableCrop(CropType type, int regrowDays) {
        super(type);
        this.regrowDays = regrowDays;
    }

    @Override
    public Produce harvest() {
        Produce produce = super.harvest();
        if (produce != null) {
            setGrowthDay(getType().getDaysToGrow() - regrowDays);
        }
        return produce;
    }

    @Override
    public boolean isRemovedAfterHarvest() {
        return false;
    }
}
