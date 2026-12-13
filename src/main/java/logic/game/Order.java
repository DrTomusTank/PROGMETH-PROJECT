/* Little Sprout Farm: a customer's order with its reward and days left. */
package logic.game;

import entity.item.Produce;
import logic.enums.ProduceType;
import logic.exception.InvalidActionException;
import logic.player.Inventory;
import logic.player.Player;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

/** A customer's order with its reward and days left. */
public class Order {
    private final EnumMap<ProduceType, Integer> required;    // ชนิด → จำนวน
    private final int reward;                                // รางวัล
    private int daysLeft;                                    // เหลือกี่วัน

    /**
     * Creates an order.
     *
     * @param required amount needed of each produce
     * @param reward gold paid on delivery
     * @param daysLeft nights before it expires
     */
    public Order(EnumMap<ProduceType, Integer> required, int reward, int daysLeft) {
        this.required = new EnumMap<>(required);             // ก๊อปเก็บไว้เป็นของตัวเอง
        this.reward = reward;
        this.daysLeft = daysLeft;
    }

    /**
     * Tells whether the bag has everything.
     *
     * @param inventory the bag
     * @return true if the order can be delivered
     */
    public boolean canFulfill(Inventory inventory) {
        for (Map.Entry<ProduceType, Integer> entry : required.entrySet()) {
            if (inventory.count(new Produce(entry.getKey())) < entry.getValue()) {
                return false;                                // ขาดอย่างเดียวก็จบเลย
            }
        }
        return true;                                         // ผ่านทุกแถว
    }

    /**
     * Takes the items and pays the reward.
     *
     * @param player the player doing the action
     * @throws InvalidActionException if something is missing
     */
    public void fulfill(Player player) throws InvalidActionException {
        if (!canFulfill(player.getInventory())) {            // ① เช็กครบก่อน
            throw new InvalidActionException("You do not have all the items yet.");
        }
        for (Map.Entry<ProduceType, Integer> entry : required.entrySet()) {   // ② เอาของออก
            for (int i = 0; i < entry.getValue(); i++) {
                player.useItem(new Produce(entry.getKey()));   // ใช้หมดแล้วมือว่างเอง
            }
        }
        player.earn(reward);                                 // ③ ได้เงิน
    }

    /** Removes one day from the time left. */
    public void countDown() {
        daysLeft--;                                          // ผ่านไป 1 คืน
    }

    /**
     * Tells whether the time is over.
     *
     * @return true if no days are left
     */
    public boolean isExpired() {
        return daysLeft <= 0;
    }

    /**
     * Returns a read-only map of the amounts needed.
     *
     * @return a read-only map of the amounts needed
     */
    public Map<ProduceType, Integer> getRequired() {
        return Collections.unmodifiableMap(required);        // ดูได้ แก้ไม่ได้
    }

    /**
     * Returns the gold paid on delivery.
     *
     * @return the gold paid on delivery
     */
    public int getReward() {
        return reward;
    }

    /**
     * Returns the nights before it expires.
     *
     * @return the nights before it expires
     */
    public int getDaysLeft() {
        return daysLeft;
    }

    @Override
    public String toString() {
        return "Order " + required + " reward " + reward + ", " + daysLeft + " day(s) left";
    }
}
