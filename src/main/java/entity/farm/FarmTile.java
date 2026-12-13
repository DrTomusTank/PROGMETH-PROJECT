/* Little Sprout Farm: one square of the farm: its soil and the crop on it. */
package entity.farm;

import entity.base.Crop;
import entity.base.Interactable;
import entity.item.Seed;
import logic.enums.SoilState;
import logic.exception.InvalidActionException;
import logic.player.Player;

/** One square of the field: its soil and the crop on it. */
public class FarmTile implements Interactable {
    private SoilState soilState = SoilState.GRASS;
    private Crop crop;

    /** Creates a grass tile with no crop. */
    public FarmTile() {
    }

    /** Turns the soil into tilled soil. */
    public void till() {
        soilState = SoilState.TILLED;
    }

    /**
     * Tells whether something is planted.
     *
     * @return true if there is a crop
     */
    public boolean hasCrop() {
        return crop != null;
    }

    /** Removes the crop from the tile. */
    public void removeCrop() {
        crop = null;
    }

    /**
     * Returns the crop, or null if the tile is empty.
     *
     * @return the crop, or null if the tile is empty
     */
    public Crop getCrop() {
        return crop;
    }

    /**
     * Returns the state of the soil.
     *
     * @return the state of the soil
     */
    public SoilState getSoilState() {
        return soilState;
    }

    @Override
    public void interact(Player player) throws InvalidActionException {
        if (!(player.getHeldItem() instanceof Seed seed)) {
            throw new InvalidActionException("You need to hold a seed.");
        }
        if (!SoilState.TILLED.equals(soilState)) {
            throw new InvalidActionException("Till the soil first.");
        }
        if (hasCrop()) {
            throw new InvalidActionException("Something is already planted here.");
        }
        if (!player.useItem(seed)) {
            throw new InvalidActionException("You have no seeds left.");
        }
        crop = seed.createCrop();
    }

    @Override
    public String toString() {
        return hasCrop() ? soilState + " " + crop : soilState.toString();
    }
}
