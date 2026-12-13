/* Little Sprout Farm: a seed that becomes a crop when planted. */
package entity.item;

import entity.base.Crop;
import entity.base.Item;
import entity.farm.Farm;
import entity.crop.*;
import logic.enums.CropType;

/** A seed that becomes a crop when planted. */
public class Seed extends Item {
    private final CropType cropType;

    /**
     * Creates a seed item.
     *
     * @param type the crop it grows into
     */
    public Seed(CropType type) {
        super(type.name() + " Seed");
        this.cropType = type;
    }

    /**
     * Creates the crop for this seed.
     *
     * @return a new crop
     */
    public Crop createCrop() {
        return switch (cropType) {
            case WHEAT -> new Wheat();
            case CARROT -> new Carrot();
            case CORN -> new Corn();
            case TOMATO -> new Tomato();
            case STRAWBERRY -> new Strawberry();
        };
    }

    @Override
    public String getImageKey() {
        return "seed_" + cropType.name().toLowerCase();
    }

    @Override
    public String getSoundKey() {
        return "plant";
    }

    @Override
    public boolean isHoldable(Farm farm) {
        return true;
    }
}
