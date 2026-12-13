/* Little Sprout Farm: anything the player can click while holding something. */
package entity.base;

import logic.exception.InvalidActionException;
import logic.player.Player;

/** Something the player can click while holding an item. */
public interface Interactable {
    /**
     * Acts according to what the player is holding.
     *
     * @param player the player doing the action
     * @throws InvalidActionException if the action is not allowed
     */
    void interact(Player player) throws InvalidActionException;
}
