/* Little Sprout Farm: the player's bag of items and their amounts. */
package logic.player;

import entity.base.Item;
import logic.exception.InventoryFullException;
import java.util.HashMap;
import java.util.Collections;
import java.util.Map;

/** The bag of items and their amounts. */
public class Inventory {
    private static final int MAX_KINDS = 10;
    private HashMap<Item, Integer> items = new HashMap<>();

    /** Creates an empty bag. */
    public Inventory() {
    }

    /**
     * Counts one kind of item.
     *
     * @param item the item
     * @return how many are in the bag
     */
    public int count(Item item) {
        return items.getOrDefault(item, 0);
    }

    /**
     * Puts items in the bag.
     *
     * @param item the item
     * @param amount how many
     * @throws InventoryFullException if the bag has no room for a new kind
     */
    public void add(Item item, int amount) throws InventoryFullException {
        if (!items.containsKey(item) && items.size() >= MAX_KINDS) {
            throw new InventoryFullException();
        }
        items.put(item, count(item) + amount);
    }

    /**
     * Takes items out if there are enough.
     *
     * @param item the item
     * @param amount how many
     * @return true if the items were removed
     */
    public boolean remove(Item item, int amount) {
        if (items.containsKey(item)) {
            if (items.get(item) >= amount) {
                items.put(item, items.get(item) - amount);
                if (items.get(item) <= 0) {
                    items.remove(item);
                }
                return true;
            }
        }
        return false;
    }

    /**
     * Returns a read-only map of items and amounts.
     *
     * @return a read-only map of items and amounts
     */
    public Map<Item, Integer> getItems() {
        return Collections.unmodifiableMap(items);   // ดูได้ แก้ไม่ได้
    }
}
