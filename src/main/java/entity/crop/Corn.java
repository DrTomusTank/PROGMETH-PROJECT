/* Little Sprout Farm: the corn crop, which survives one more dry day. */
package entity.crop;

import entity.base.Crop;
import logic.enums.CropType;

/** The corn crop, which survives one more dry day than the others. */
public class Corn extends Crop {

    private static final int CORN_MAX_DRY_DAYS = 3;

    /** Plants corn. */
    public Corn() {
        super(CropType.CORN);
    }

    @Override
    protected int getMaxDryDays() {
        return CORN_MAX_DRY_DAYS;
    }
}
