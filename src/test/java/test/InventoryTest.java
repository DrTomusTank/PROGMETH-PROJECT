/* Little Sprout Farm: tests of the bag. */
package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import entity.base.Item;
import entity.item.AnimalFeed;
import logic.exception.InventoryFullException;
import logic.player.Inventory;

class InventoryTest {

    private Inventory inventory;
    private Item feed;

    @BeforeEach
    void setUp() {
        inventory = new Inventory();
        feed = new AnimalFeed();
    }

    @Test
    void testAdd() throws InventoryFullException {
        inventory.add(feed, 3);
        assertEquals(3, inventory.count(feed));
    }

    @Test
    void testRemove() throws InventoryFullException {
        inventory.add(feed, 3);
        assertTrue(inventory.remove(feed, 1));
        assertEquals(2, inventory.count(feed));
    }

    @Test
    void testRemoveTooMany() throws InventoryFullException {
        inventory.add(feed, 3);
        assertFalse(inventory.remove(feed, 5));
        assertEquals(3, inventory.count(feed));
    }

    @Test
    void testRemoveAll() throws InventoryFullException {
        inventory.add(feed, 3);
        assertTrue(inventory.remove(feed, 3));
        assertEquals(0, inventory.count(feed));
    }

    private Item makeItem(String name) {
        return new Item(name) {
            @Override
            public String getImageKey() {
                return "test";
            }
        };
    }

    @Test
    void testBagFull() throws InventoryFullException {
        for (int i = 0; i < 10; i++) {
            inventory.add(makeItem("item" + i), 1);
        }
        assertThrows(InventoryFullException.class, () -> inventory.add(feed, 1));
    }

    @Test
    void testFullBagTakesMoreOfSameKind() throws InventoryFullException {
        for (int i = 0; i < 10; i++) {
            inventory.add(makeItem("item" + i), 1);
        }
        inventory.add(makeItem("item0"), 1);                  // ชนิดเดิม ต้องใส่ได้
        assertEquals(2, inventory.count(makeItem("item0")));
    }

    @Test
    void testAddAndRemoveOneItem() throws InventoryFullException {
        Inventory bag = new Inventory();
        bag.add(new AnimalFeed());
        assertEquals("{Animal Feed=1}", bag.toString());
        assertTrue(bag.remove(new AnimalFeed()));
        assertFalse(bag.remove(new AnimalFeed()));           // หมดแล้ว
    }
}
