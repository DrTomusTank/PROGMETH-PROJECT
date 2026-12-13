/* Little Sprout Farm: tests of the three tools. */
package test;

import static org.junit.jupiter.api.Assertions.*;

import entity.base.Crop;
import entity.item.Produce;
import entity.item.Seed;
import logic.enums.*;
import logic.exception.InvalidActionException;
import org.junit.jupiter.api.BeforeEach;
import logic.enums.CropType;
import logic.enums.Season;
import logic.enums.Weather;
import org.junit.jupiter.api.Test;

import entity.farm.Farm;
import entity.farm.FarmTile;
import entity.tool.Hoe;
import entity.tool.Sickle;
import entity.tool.WateringCan;
import logic.player.Player;

public class ToolTest {
    private Farm farm;
    private Player player;
    private FarmTile tile;
    private Hoe hoe;
    private WateringCan can;
    private Sickle sickle;

    @BeforeEach
    void setUp() {
        farm = new Farm();
        player = new Player();
        tile = farm.getTile(0, 0);
        hoe = new Hoe();
        can = new WateringCan();
        sickle = new Sickle();
    }

    private Crop plant(CropType type) throws InvalidActionException {
        Seed seed = new Seed(type);
        player.getInventory().add(seed, 1);
        player.setHeldItem(seed);
        tile.till();
        tile.interact(player);
        return tile.getCrop();
    }

    private void grow(Crop crop, int days, Season season) throws InvalidActionException {
        for (int i = 0; i < days; i++) {
            can.use(farm, 0, 0, player);
            crop.onNewDay(Weather.SUNNY, season);
        }
    }

    @Test
    void testHoeTills() throws InvalidActionException {
        hoe.use(farm, 0, 0, player);
        assertEquals(SoilState.TILLED, tile.getSoilState());
        assertThrows(InvalidActionException.class, () -> hoe.use(farm, 0, 0, player));
    }

    @Test
    void testWateringCan() throws InvalidActionException {
        assertThrows(InvalidActionException.class, () -> can.use(farm, 0, 0, player));
        Crop crop = plant(CropType.WHEAT);
        grow(crop, 1, Season.SPRING);
        assertEquals(1, crop.getGrowthDay());
    }

    @Test
    void testSickleHarvestsWheat() throws InvalidActionException {
        Crop crop = plant(CropType.WHEAT);
        assertThrows(InvalidActionException.class, () -> sickle.use(farm, 0, 0, player));
        grow(crop, 3, Season.SPRING);
        sickle.use(farm, 0, 0, player);
        assertFalse(tile.hasCrop());
        assertEquals(1, player.getInventory().count(new Produce(ProduceType.WHEAT)));
    }

    @Test
    void testSickleKeepsTomato() throws InvalidActionException {
        Crop crop = plant(CropType.TOMATO);
        grow(crop, 5, Season.SUMMER);
        sickle.use(farm, 0, 0, player);
        assertTrue(tile.hasCrop());
        assertEquals(1, player.getInventory().count(new Produce(ProduceType.TOMATO)));
    }

    @Test
    void testSickleRemovesDeadCrop() throws InvalidActionException {
        Crop crop = plant(CropType.WHEAT);
        crop.onNewDay(Weather.SUNNY, Season.WINTER);
        sickle.use(farm, 0, 0, player);
        assertFalse(tile.hasCrop());
    }

    @Test
    void testOutOfBounds() {
        assertThrows(InvalidActionException.class, () -> hoe.use(farm, Farm.WIDTH, 0, player));
        assertThrows(InvalidActionException.class, () -> sickle.use(farm, -1, 0, player));
    }

    @Test
    void testWateringTwiceOrADeadCropIsRefused() throws InvalidActionException {
        Farm farm = new Farm();
        Player player = new Player();
        Seed seed = new Seed(CropType.CARROT);
        player.getInventory().add(seed);
        player.setHeldItem(seed);
        farm.getTile(0, 0).till();
        farm.getTile(0, 0).interact(player);
        WateringCan can = new WateringCan();
        can.use(farm, 0, 0, player);
        assertThrows(InvalidActionException.class, () -> can.use(farm, 0, 0, player));
        farm.getTile(0, 0).getCrop().onNewDay(Weather.SUNNY, Season.SUMMER);   // แครอทตาย
        assertThrows(InvalidActionException.class, () -> can.use(farm, 0, 0, player));
    }
}
