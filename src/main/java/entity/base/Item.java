/* Little Sprout Farm: base class of everything the player can hold or carry. */
package entity.base;

/** Anything the player can hold; two items are equal if their names match. */
public abstract class Item {
    private String name;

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
    public boolean equals(Object obj) {
        if (!(obj instanceof Item other)) {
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
}
