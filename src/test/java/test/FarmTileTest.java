/* Little Sprout Farm: tests of tilling and planting. */
package test;

import static org.junit.jupiter.api.Assertions.*;

import entity.crop.Wheat;
import logic.exception.InvalidActionException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import entity.farm.FarmTile;
import entity.item.Seed;
import logic.enums.CropType;
import logic.exception.InventoryFullException;
import logic.player.Player;

public class FarmTileTest {
    private FarmTile tile;
    private Player player;
    private Seed seed;

    @BeforeEach
    void setUp() throws InventoryFullException {
        tile = new FarmTile();
        player = new Player();
        seed = new Seed(CropType.WHEAT);
        player.getInventory().add(seed, 2);
        player.setHeldItem(seed);
    }

    @Test
    void testCannotPlantOnGrass() {
        assertThrows(InvalidActionException.class, () -> tile.interact(player));
        assertFalse(tile.hasCrop());
        assertEquals(2, player.getInventory().count(seed));
    }

    @Test
    void testPlantUsesOneSeed() throws InvalidActionException {
        tile.till();
        tile.interact(player);
        assertInstanceOf(Wheat.class, tile.getCrop());
        assertEquals(1, player.getInventory().count(seed));
    }

    @Test
    void testCannotPlantTwice() throws InvalidActionException {
        tile.till();
        tile.interact(player);
        assertThrows(InvalidActionException.class, () -> tile.interact(player));
        assertEquals(1, player.getInventory().count(seed));
    }

    @Test
    void testLastSeedEmptiesHand() throws InvalidActionException {
        player.getInventory().remove(seed, 1);
        tile.till();
        tile.interact(player);
        assertNull(player.getHeldItem());
    }
}
