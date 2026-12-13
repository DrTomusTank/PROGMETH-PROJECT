/* Little Sprout Farm: base class of the tools used on farm tiles. */
package entity.base;

import entity.farm.Farm;
import entity.farm.FarmTile;
import logic.exception.InvalidActionException;
import logic.player.Player;

/** An item that is used on a tile of the farm. */
public abstract class Tool extends Item {

    /**
     * Creates a tool.
     *
     * @param name the name of the tool
     */
    protected Tool(String name) {
        super(name);
    }

    /**
     * Uses the tool on one tile.
     *
     * @param farm the farm
     * @param x column of the tile
     * @param y row of the tile
     * @param player the player doing the action
     * @throws InvalidActionException if the action is not allowed
     */
    public abstract void use(Farm farm, int x, int y, Player player)
            throws InvalidActionException;

    /**
     * Finds a tile inside the farm.
     *
     * @param farm the farm
     * @param x column of the tile
     * @param y row of the tile
     * @return the tile
     * @throws InvalidActionException if the position is outside the farm
     */
    protected FarmTile getTileOrThrow(Farm farm, int x, int y)
            throws InvalidActionException {
        FarmTile tile = farm.getTile(x, y);
        if (tile == null) {
            throw new InvalidActionException("That is outside the farm.");
        }
        return tile;
    }

    @Override
    public boolean isHoldable(Farm farm) {
        return true;                                 // เครื่องมือถือได้เสมอ
    }
}
