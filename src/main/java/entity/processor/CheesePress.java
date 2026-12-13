/* Little Sprout Farm: the cheese press, which turns milk into cheese. */
package entity.processor;

import entity.base.Processor;
import logic.enums.ProduceType;

/** A machine that turns milk into cheese. */
public class CheesePress extends Processor {
    private static final int PROCESS_DAYS = 2;

    /** Creates an empty cheese press. */
    public CheesePress() {
    }

    @Override
    public boolean accepts(ProduceType type) {
        return ProduceType.MILK.equals(type);
    }

    @Override
    public ProduceType getOutputType() {
        return ProduceType.CHEESE;
    }

    @Override
    public int getProcessDays() {
        return PROCESS_DAYS;
    }

    @Override
    public String getImageKey() {
        return "processor_cheese_press";
    }
}
