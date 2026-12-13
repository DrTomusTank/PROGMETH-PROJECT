/* Little Sprout Farm: waters the crop on a tile. */
package entity.tool;

import entity.base.Crop;
import entity.base.Tool;
import entity.farm.Farm;
import entity.farm.FarmTile;
import logic.exception.InvalidActionException;
import logic.player.Player;

/** The tool that waters a crop. */
public class WateringCan extends Tool {

    /** Creates a watering can. */
    public WateringCan() {
        super("Watering Can");
    }

    @Override
    public void use(Farm farm, int x, int y, Player player) throws InvalidActionException {
        FarmTile tile = getTileOrThrow(farm, x, y);
        if (!tile.hasCrop()) {
            throw new InvalidActionException("There is nothing to water.");
        }
        Crop crop = tile.getCrop();
        if (crop.isDead()) {
            throw new InvalidActionException("This crop is dead. Use the sickle.");
        } else if (crop.isWateredToday()) {
            throw new InvalidActionException("Already watered today.");
        }
        crop.water();
    }

    @Override
    public String getImageKey() {
        return "tool_watering_can";
    }

    @Override
    public String getSoundKey() {
        return "water";
    }

    @Override
    public String getShortName() {
        return "Water";                              // ชื่อเต็มยาวเกินปุ่ม
    }
}
