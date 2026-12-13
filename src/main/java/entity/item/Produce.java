/* Little Sprout Farm: something the farm makes and can sell. */
package entity.item;

import entity.base.Item;
import entity.farm.Farm;
import logic.enums.ProduceType;

/** Something the farm makes and can sell. */
public class Produce extends Item {
    private final ProduceType type;

    /**
     * Creates a produce item.
     *
     * @param type the kind of produce
     */
    public Produce(ProduceType type) {
        super(type.name());
        this.type = type;
    }

    /**
     * Returns the kind of produce.
     *
     * @return the kind of produce
     */
    public ProduceType getType() {
        return type;
    }

    @Override
    public String getImageKey() {
        return "produce_" + type.name().toLowerCase();
    }

    @Override
    public boolean isHoldable(Farm farm) {           // ถือได้เฉพาะของที่เครื่องจักรรับ
        return farm.getProcessors().stream().anyMatch(processor -> processor.accepts(type));
    }
}
