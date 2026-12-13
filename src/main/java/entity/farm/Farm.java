/* Little Sprout Farm: the whole farm with its field, barn and machines. */
package entity.farm;

import entity.base.Animal;
import entity.base.DailyUpdatable;
import entity.base.Processor;
import entity.processor.CheesePress;
import entity.processor.Loom;
import entity.processor.Mill;
import logic.exception.InvalidActionException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** The whole farm: the field, the barn and the machines. */
public class Farm {
    /** Number of tile columns. */
    public static final int WIDTH = 6;
    /** Number of tile rows. */
    public static final int HEIGHT = 5;
    /** Number of animals the barn holds. */
    public static final int MAX_ANIMALS = 6;

    private final FarmTile[][] tiles = new FarmTile[WIDTH][HEIGHT];
    private final ArrayList<Animal> animals = new ArrayList<>();      // เริ่มจากคอกว่าง
    private final ArrayList<Processor> processors = new ArrayList<>(  // มีเครื่องครบตั้งแต่แรก
            List.of(new Mill(), new CheesePress(), new Loom()));

    /** Creates a farm with grass tiles, an empty barn and three machines. */
    public Farm() {
        for (int x = 0; x < WIDTH; x++) {
            for (int y = 0; y < HEIGHT; y++) {
                tiles[x][y] = new FarmTile();
            }
        }
    }

    /**
     * Returns the tile at a position.
     *
     * @param x column
     * @param y row
     * @return the tile, or null if the position is outside the farm
     */
    public FarmTile getTile(int x, int y) {
        if (x < 0 || x >= WIDTH || y < 0 || y >= HEIGHT) {
            return null;
        }
        return tiles[x][y];
    }

    /**
     * Puts an animal in the barn.
     *
     * @param animal the new animal
     * @throws InvalidActionException if the barn is full
     */
    public void addAnimal(Animal animal) throws InvalidActionException {
        if (animals.size() >= MAX_ANIMALS) {
            throw new InvalidActionException("The barn is full.");    // คอกเต็ม
        }
        animals.add(animal);
    }

    /**
     * Returns a read-only list of the animals.
     *
     * @return a read-only list of the animals
     */
    public List<Animal> getAnimals() {
        return Collections.unmodifiableList(animals);
    }

    /**
     * Returns a read-only list of the machines.
     *
     * @return a read-only list of the machines
     */
    public List<Processor> getProcessors() {
        return Collections.unmodifiableList(processors);
    }

    /**
     * Returns every crop, animal and machine.
     *
     * @return every crop, animal and machine
     */
    public ArrayList<DailyUpdatable> getDailyUpdatables() {
        ArrayList<DailyUpdatable> updatables = new ArrayList<>();
        for (int x = 0; x < WIDTH; x++) {
            for (int y = 0; y < HEIGHT; y++) {
                if (tiles[x][y].hasCrop()) {
                    updatables.add(tiles[x][y].getCrop());
                }
            }
        }
        updatables.addAll(animals);       // ใส่สัตว์
        updatables.addAll(processors);    // ใส่เครื่อง
        return updatables;
    }
}
