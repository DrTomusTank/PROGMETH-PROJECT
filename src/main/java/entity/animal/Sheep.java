/* Little Sprout Farm: the sheep, which gives wool every 3 fed days. */
package entity.animal;

import entity.base.Animal;
import logic.enums.ProduceType;

/** An animal that gives wool after every 3 fed days. */
public class Sheep extends Animal {
    private static final int PRODUCE_INTERVAL_DAYS = 3;
    private static final int PRICE = 600;

    /** Creates a sheep that has not been fed. */
    public Sheep() {
    }

    @Override
    public int getProduceInterval() {
        return PRODUCE_INTERVAL_DAYS;
    }

    @Override
    public ProduceType getProduceType() {
        return ProduceType.WOOL;
    }

    @Override
    public int getPrice() {
        return PRICE;
    }

    @Override
    public String getImageKey() {
        return "animal_sheep";
    }

    @Override
    public String getName() {
        return "Sheep";
    }

    @Override
    public String getSoundKey() {
        return "baa";
    }
}
