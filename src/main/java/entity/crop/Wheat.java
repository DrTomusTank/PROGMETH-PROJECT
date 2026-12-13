/* Little Sprout Farm: the wheat crop. */
package entity.crop;

import entity.base.Crop;
import logic.enums.CropType;

/** The wheat crop. */
public class Wheat extends Crop {

    /** Plants wheat. */
    public Wheat() {
        super(CropType.WHEAT);
    }
}
