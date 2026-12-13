/* Little Sprout Farm: tests of the farm, its field, barn and machines. */
package test;

import static org.junit.jupiter.api.Assertions.*;

import entity.animal.Cow;
import entity.base.DailyUpdatable;
import entity.crop.Wheat;
import entity.farm.Farm;
import entity.item.Seed;
import logic.enums.CropType;
import logic.enums.SoilState;
import logic.exception.InvalidActionException;
import logic.player.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

class FarmTest {
    private Farm farm;

    @BeforeEach
    void setUp() {
        farm = new Farm();
    }

    @Test
    void testNewFarmHasEmptyFieldAndThreeMachines() {
        assertEquals(SoilState.GRASS, farm.getTile(0, 0).getSoilState());
        assertFalse(farm.getTile(Farm.WIDTH - 1, Farm.HEIGHT - 1).hasCrop());
        assertTrue(farm.getAnimals().isEmpty());
        assertEquals(3, farm.getProcessors().size());
    }

    @Test
    void testTileOutsideTheFarmIsNull() {
        assertNull(farm.getTile(-1, 0));
        assertNull(farm.getTile(0, -1));
        assertNull(farm.getTile(Farm.WIDTH, 0));
        assertNull(farm.getTile(0, Farm.HEIGHT));
    }

    @Test
    void testBarnHoldsAtMostSixAnimals() throws InvalidActionException {
        for (int i = 0; i < Farm.MAX_ANIMALS; i++) {
            farm.addAnimal(new Cow());
        }
        assertThrows(InvalidActionException.class, () -> farm.addAnimal(new Cow()));
        assertEquals(Farm.MAX_ANIMALS, farm.getAnimals().size());
    }

    @Test
    void testListsCannotBeChangedFromOutside() {
        assertThrows(UnsupportedOperationException.class, () -> farm.getAnimals().add(new Cow()));
        assertThrows(UnsupportedOperationException.class, () -> farm.getProcessors().clear());
    }

    @Test
    void testPlantingAndDailyUpdatables() throws InvalidActionException {
        Player player = new Player();
        Seed seed = new Seed(CropType.WHEAT);
        player.getInventory().add(seed);
        player.setHeldItem(seed);
        farm.getTile(1, 1).till();
        farm.getTile(1, 1).interact(player);                 // ปลูกผ่าน Interactable
        farm.addAnimal(new Cow());
        List<DailyUpdatable> updatables = farm.getDailyUpdatables();
        assertInstanceOf(Wheat.class, updatables.get(0));
        assertEquals(5, updatables.size());                  // พืช 1 สัตว์ 1 เครื่อง 3
        assertTrue(farm.getTile(1, 1).toString().startsWith("TILLED WHEAT"));
    }
}
