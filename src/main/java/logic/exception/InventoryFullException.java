/* Little Sprout Farm: thrown when the bag has no room for a new kind of item. */
package logic.exception;

/** Thrown when the bag has no room for a new kind of item. */
public class InventoryFullException extends InvalidActionException {
    /** Creates the exception with its message. */
    public InventoryFullException() {
        super("Your bag is full!");
    }
}
