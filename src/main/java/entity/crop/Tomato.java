/* Little Sprout Farm: the tomato crop, which regrows after harvest. */
package entity.crop;

import entity.base.RegrowableCrop;
import logic.enums.CropType;

/** The tomato crop, which grows again after harvest. */
public class Tomato extends RegrowableCrop {
    private static final int TOMATO_REGROW_DAYS = 2;

    /** Plants a tomato. */
    public Tomato() {
        super(CropType.TOMATO, TOMATO_REGROW_DAYS);
    }
}
