/* Little Sprout Farm: the carrot crop. */
package entity.crop;

import entity.base.Crop;
import logic.enums.CropType;

/** The carrot crop. */
public class Carrot extends Crop {
    /** Plants a carrot. */
    public Carrot() {
        super(CropType.CARROT);
    }
}
