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
    private static final int SINGLE_ITEM = 1;
    private final Map<Item, Integer> items = new HashMap<>();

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
        if (!items.containsKey(item) && (items.size() >= MAX_KINDS)) {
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
        if (!items.containsKey(item) || (items.get(item) < amount)) {
            return false;
        }
        int left = items.get(item) - amount;
        if (left <= 0) {
            items.remove(item);                  // หมดแล้วเอาชนิดนั้นออก
        } else {
            items.put(item, left);
        }
        return true;
    }

    /**
     * Returns a read-only map of items and amounts.
     *
     * @return a read-only map of items and amounts
     */
    public Map<Item, Integer> getItems() {
        return Collections.unmodifiableMap(items);   // ดูได้ แก้ไม่ได้
    }

    /**
     * Adds one item to the bag.
     *
     * @param item the item to add
     * @throws InventoryFullException if there is no room for a new kind
     */
    public void add(Item item) throws InventoryFullException {
        add(item, SINGLE_ITEM);
    }

    /**
     * Takes one item out of the bag.
     *
     * @param item the item to remove
     * @return true if it was there
     */
    public boolean remove(Item item) {
        return remove(item, SINGLE_ITEM);
    }

    @Override
    public String toString() {
        return items.toString();
    }
}
