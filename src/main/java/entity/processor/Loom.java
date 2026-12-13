/* Little Sprout Farm: the loom, which turns wool into cloth. */
package entity.processor;

import entity.base.Processor;
import logic.enums.ProduceType;

/** A machine that turns wool into cloth. */
public class Loom extends Processor {
    private static final int PROCESS_DAYS = 2;

    /** Creates an empty loom. */
    public Loom() {
    }

    @Override
    public boolean accepts(ProduceType type) {
        return ProduceType.WOOL.equals(type);
    }

    @Override
    public ProduceType getOutputType() {
        return ProduceType.CLOTH;
    }

    @Override
    public int getProcessDays() {
        return PROCESS_DAYS;
    }

    @Override
    public String getImageKey() {
        return "processor_loom";
    }
}
