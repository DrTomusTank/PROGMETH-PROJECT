/* Little Sprout Farm: the cow, which gives milk every 2 fed days. */
package entity.animal;

import entity.base.Animal;
import logic.enums.ProduceType;

/** An animal that gives milk after every 2 fed days. */
public class Cow extends Animal {
    private static final int PRODUCE_INTERVAL_DAYS = 2;
    private static final int PRICE = 400;

    /** Creates a cow that has not been fed. */
    public Cow() {
    }

    @Override
    public int getProduceInterval() {
        return PRODUCE_INTERVAL_DAYS;
    }

    @Override
    public ProduceType getProduceType() {
        return ProduceType.MILK;
    }

    @Override
    public int getPrice() {
        return PRICE;
    }

    @Override
    public String getImageKey() {
        return "animal_cow";
    }

    @Override
    public String getName() {
        return "Cow";
    }

    @Override
    public String getSoundKey() {
        return "moo";
    }
}
