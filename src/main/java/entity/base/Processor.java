/* Little Sprout Farm: base class of the machines that process produce. */
package entity.base;

import entity.item.Produce;
import logic.enums.ProduceType;
import logic.enums.Season;
import logic.enums.Weather;
import logic.exception.InvalidActionException;
import logic.player.Player;

/** A machine that turns one produce into another over some days. */
public abstract class Processor implements DailyUpdatable, Interactable {
    private ProduceType input;       // ใส่อะไรไว้ (null = ว่าง)
    private int daysLeft;            // เหลืออีกกี่วัน
    private boolean isOutputReady;   // ทำเสร็จหรือยัง

    /** Creates an empty machine. */
    protected Processor() {
    }

    @Override
    public void interact(Player player) throws InvalidActionException {
        if (isOutputReady) {
            collect(player);                     // เสร็จแล้ว → เก็บ
        } else if (isBusy()) {
            throw new InvalidActionException("The machine is still working.");
        } else if ((player.getHeldItem() instanceof Produce produce)
                && accepts(produce.getType())) {
            load(player, produce);               // ว่าง และถือของถูกชนิด → ใส่
        } else {
            throw new InvalidActionException("This machine cannot use that.");
        }
    }

    private void collect(Player player) throws InvalidActionException {
        player.getInventory().add(new Produce(getOutputType()));
        input = null;                            // กลับเป็นว่าง
        isOutputReady = false;
    }

    private void load(Player player, Produce produce) throws InvalidActionException {
        if (!player.useItem(produce)) {          // หักของจากกระเป๋า
            throw new InvalidActionException("You have none left.");
        }
        input = produce.getType();
        daysLeft = getProcessDays();             // เริ่มนับถอยหลัง
    }

    @Override
    public void onNewDay(Weather lastWeather, Season newSeason) {
        if (!isBusy()) {
            return;                              // ว่างหรือเสร็จแล้ว ไม่ต้องทำ
        }
        daysLeft--;
        if (daysLeft <= 0) {
            isOutputReady = true;
        }
    }

    /**
     * Tells whether the machine is working.
     *
     * @return true if it holds input that is not finished
     */
    public boolean isBusy() {
        return (input != null) && !isOutputReady;  // มีของข้างใน และยังไม่เสร็จ
    }

    /**
     * Returns the produce inside, or null if empty.
     *
     * @return the produce inside, or null if empty
     */
    public ProduceType getInput() {
        return input;
    }

    /**
     * Returns the days until the output is ready.
     *
     * @return the days until the output is ready
     */
    public int getDaysLeft() {
        return daysLeft;
    }

    /**
     * Tells whether the output can be collected.
     *
     * @return true if the output is ready
     */
    public boolean isOutputReady() {
        return isOutputReady;
    }

    /**
     * Tells whether the machine can process a produce.
     *
     * @param type the produce to check
     * @return true if it can be put in
     */
    public abstract boolean accepts(ProduceType type);

    /**
     * Returns the produce the machine makes.
     *
     * @return the produce the machine makes
     */
    public abstract ProduceType getOutputType();

    /**
     * Returns the number of days one batch takes.
     *
     * @return the number of days one batch takes
     */
    public abstract int getProcessDays();

    /**
     * Returns the name of the picture.
     *
     * @return the name of the picture
     */
    public abstract String getImageKey();

    @Override
    public String toString() {
        return getImageKey() + " input=" + input + " daysLeft=" + daysLeft;
    }
}
