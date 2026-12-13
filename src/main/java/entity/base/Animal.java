/* Little Sprout Farm: base class of the animals in the barn. */
package entity.base;

import entity.item.AnimalFeed;
import entity.item.Produce;
import logic.enums.ProduceType;
import logic.enums.Season;
import logic.enums.Weather;
import logic.exception.InvalidActionException;
import logic.player.Player;

/** An animal in the barn that must be fed before it produces. */
public abstract class Animal implements DailyUpdatable, Interactable {
    private boolean isFedToday;       // วันนี้กินหรือยัง
    private boolean isProductReady;   // มีของให้เก็บไหม
    private int fedDays;                // กินมาแล้วกี่วัน

    /** Creates a hungry animal. */
    protected Animal() {
    }

    /** Marks the animal as fed today. */
    public void feed() {
        isFedToday = true;
    }

    @Override
    public void onNewDay(Weather lastWeather, Season newSeason) {
        if (isFedToday) {
            fedDays++;                          // นับเฉพาะวันที่ได้กิน
        }
        if (fedDays >= getProduceInterval()) {  // ครบรอบของสัตว์ตัวนี้
            isProductReady = true;
            fedDays = 0;
        }
        isFedToday = false;                     // วันใหม่ ยังไม่ได้กิน
    }

    @Override
    public void interact(Player player) throws InvalidActionException {
        if (player.getHeldItem() instanceof AnimalFeed feed) {
            eat(player, feed);                  // ถืออาหาร
        } else if ((player.getHeldItem() == null) && isProductReady) {
            collect(player);                    // มือเปล่าและมีของ
        } else {
            throw new InvalidActionException("Hold feed, or use an empty hand when it is ready.");
        }
    }

    private void eat(Player player, AnimalFeed food) throws InvalidActionException {
        if (isFedToday) {
            throw new InvalidActionException("Already fed today.");
        }
        if (!player.useItem(food)) {            // หักอาหารจากกระเป๋า
            throw new InvalidActionException("You have no feed left.");
        }
        feed();
    }

    private void collect(Player player) throws InvalidActionException {
        player.getInventory().add(new Produce(getProduceType()));  // กระเป๋าเต็มจะ error
        isProductReady = false;
    }

    /**
     * Tells whether the animal was fed today.
     *
     * @return true if it was fed today
     */
    public boolean isFedToday() {
        return isFedToday;
    }

    /**
     * Tells whether a product can be collected.
     *
     * @return true if a product is waiting
     */
    public boolean isProductReady() {
        return isProductReady;
    }

    /**
     * Returns the number of fed days per product.
     *
     * @return the number of fed days per product
     */
    public abstract int getProduceInterval();

    /**
     * Returns the kind of produce this animal gives.
     *
     * @return the kind of produce this animal gives
     */
    public abstract ProduceType getProduceType();

    /**
     * Returns the price to buy this animal.
     *
     * @return the price to buy this animal
     */
    public abstract int getPrice();

    /**
     * Returns the name of the picture.
     *
     * @return the name of the picture
     */
    public abstract String getImageKey();

    /**
     * Returns the name of the kind of animal.
     *
     * @return a name such as Cow
     */
    public abstract String getName();

    /**
     * Returns the sound it makes.
     *
     * @return the name of the sound
     */
    public abstract String getSoundKey();

    @Override
    public String toString() {
        return getName() + " fed=" + isFedToday + " ready=" + isProductReady;
    }
}
