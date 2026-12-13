/* Little Sprout Farm: the strawberry crop, which regrows after harvest. */
package entity.crop;

import entity.base.RegrowableCrop;
import logic.enums.CropType;

/** The strawberry crop, which grows again after harvest. */
public class Strawberry extends RegrowableCrop {
    private static final int STRAWBERRY_REGROW_DAYS = 3;

    /** Plants a strawberry. */
    public Strawberry() {
        super(CropType.STRAWBERRY, STRAWBERRY_REGROW_DAYS);
    }
}
