/* Little Sprout Farm: harvests ripe crops and removes dead ones. */
package entity.tool;

import entity.base.Crop;
import entity.base.Tool;
import entity.farm.Farm;
import entity.farm.FarmTile;
import entity.item.Produce;
import logic.exception.InvalidActionException;
import logic.player.Player;

/** The tool that harvests ripe crops and removes dead ones. */
public class Sickle extends Tool {
    /** Creates a sickle. */
    public Sickle() {
        super("Sickle");
    }

    @Override
    public void use(Farm farm, int x, int y, Player player) throws InvalidActionException {
        FarmTile tile = getTileOrThrow(farm, x, y);
        if (!tile.hasCrop()) {
            throw new InvalidActionException("There is nothing to harvest.");
        }
        Crop crop = tile.getCrop();
        if (crop.isDead()) {
            tile.removeCrop();
            return;
        }
        if (!crop.isReadyToHarvest()) {
            throw new InvalidActionException("It is not ready yet.");
        }
        // ใส่กระเป๋าก่อน ถ้าเต็มจะ error และผลยังอยู่บนต้น
        player.getInventory().add(new Produce(crop.getType().getProduce()));
        crop.harvest();
        if (crop.isRemovedAfterHarvest()) {
            tile.removeCrop();
        }
    }

    @Override
    public String getImageKey() {
        return "tool_sickle";
    }

    @Override
    public String getSoundKey() {
        return "harvest";
    }
}
