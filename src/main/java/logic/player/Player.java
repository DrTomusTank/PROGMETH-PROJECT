/* Little Sprout Farm: the player's money, energy, bag and held item. */
package logic.player;

import entity.base.Item;
import logic.exception.NotEnoughEnergyException;
import logic.exception.NotEnoughMoneyException;

/** The player's money, energy, bag and held item. */
public class Player {
    private static final int START_MONEY = 500;
    /** Energy at the start of each day. */
    public static final int MAX_ENERGY = 30;   // พลังเต็มของแต่ละวัน

    private int money = START_MONEY;
    private int energy = MAX_ENERGY;
    private final Inventory inventory = new Inventory();
    private Item heldItem;

    /** Creates a player with the starting money and full energy. */
    public Player() {
    }

    /**
     * Adds money.
     *
     * @param amount gold to add
     */
    public void earn(int amount) {
        money += amount;
    }

    /**
     * Pays money; it never goes below zero.
     *
     * @param amount gold to pay
     * @throws NotEnoughMoneyException if the player has less than the amount
     */
    public void spend(int amount) throws NotEnoughMoneyException {
        if (amount > money) {
            throw new NotEnoughMoneyException();
        }
        money -= amount;
    }

    /**
     * Uses 1 energy.
     *
     * @throws NotEnoughEnergyException if there is none left
     */
    public void useEnergy() throws NotEnoughEnergyException {
        if (energy <= 0) {
            throw new NotEnoughEnergyException();
        }
        energy--;
    }

    /** Fills the energy for a new day. */
    public void refillEnergy() {
        energy = MAX_ENERGY;
    }

    /**
     * Returns the money in gold.
     *
     * @return the money in gold
     */
    public int getMoney() {
        return money;
    }

    /**
     * Returns the energy left.
     *
     * @return the energy left
     */
    public int getEnergy() {
        return energy;
    }

    /**
     * Returns the bag.
     *
     * @return the bag
     */
    public Inventory getInventory() {
        return inventory;
    }

    /**
     * Returns the held item, or null for an empty hand.
     *
     * @return the held item, or null for an empty hand
     */
    public Item getHeldItem() {
        return heldItem;
    }

    /**
     * Changes what the player holds.
     *
     * @param heldItem the item, or null
     */
    public void setHeldItem(Item heldItem) {
        this.heldItem = heldItem;
    }

    /**
     * Takes one item from the bag and empties the hand if it was the last.
     *
     * @param item the item to use
     * @return true if the player had one
     */
    public boolean useItem(Item item) {
        if (!inventory.remove(item)) {
            return false;
        }
        if ((inventory.count(item) == 0) && item.equals(heldItem)) {
            heldItem = null;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Player money=" + money + " energy=" + energy;
    }
}
