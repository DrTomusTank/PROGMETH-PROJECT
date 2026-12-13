/* Little Sprout Farm: the mill, which turns wheat into flour. */
package entity.processor;

import entity.base.Processor;
import logic.enums.ProduceType;

/** A machine that turns wheat into flour. */
public class Mill extends Processor {
    private static final int PROCESS_DAYS = 1;

    /** Creates an empty mill. */
    public Mill() {
    }

    @Override
    public boolean accepts(ProduceType type) {
        return ProduceType.WHEAT.equals(type);
    }

    @Override
    public ProduceType getOutputType() {
        return ProduceType.FLOUR;
    }

    @Override
    public int getProcessDays() {
        return PROCESS_DAYS;
    }

    @Override
    public String getImageKey() {
        return "processor_mill";
    }
}
