/* Little Sprout Farm: base class of everything the player can hold or carry. */
package entity.base;

import entity.farm.Farm;

/** Anything the player can hold; two items are equal if their names match. */
public abstract class Item {
    private final String name;

    /**
     * Creates an item.
     *
     * @param name the unique name of this kind of item
     */
    protected Item(String name) {
        this.name = name;
    }

    /**
     * Returns the name of the item.
     *
     * @return the name of the item
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the name of the picture.
     *
     * @return the name of the picture
     */
    public abstract String getImageKey();

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Item other)) {
            return false;
        }
        return name.equals(other.name);
    }

    @Override
    public String toString() {
        return name;
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }

    /**
     * Returns the label shown on the toolbar.
     *
     * @return a short name
     */
    public String getShortName() {
        return name;
    }

    /**
     * Returns the sound of using this item on the farm.
     *
     * @return the name of the sound
     */
    public String getSoundKey() {
        return "error";                              // ของทั่วไปใช้กับแปลงไม่ได้
    }

    /**
     * Tells whether the player can hold this item to use it on the farm.
     *
     * @param farm the farm it would be used on
     * @return true if holding it is useful
     */
    public boolean isHoldable(Farm farm) {
        return false;
    }
}
