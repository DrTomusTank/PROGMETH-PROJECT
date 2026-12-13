/* Little Sprout Farm: turns grass into tilled soil. */
package entity.tool;

import entity.base.Tool;
import entity.farm.Farm;
import entity.farm.FarmTile;
import logic.enums.SoilState;
import logic.exception.InvalidActionException;
import logic.player.Player;

/** The tool that turns grass into tilled soil. */
public class Hoe extends Tool {

    /** Creates a hoe. */
    public Hoe() {
        super("Hoe");
    }

    @Override
    public void use(Farm farm, int x, int y, Player player) throws InvalidActionException {
        FarmTile tile = getTileOrThrow(farm, x, y);
        if (SoilState.TILLED.equals(tile.getSoilState())) {
            throw new InvalidActionException("This soil is already tilled.");
        }
        tile.till();
    }

    @Override
    public String getImageKey() {
        return "tool_hoe";
    }

    @Override
    public String getSoundKey() {
        return "till";
    }
}
