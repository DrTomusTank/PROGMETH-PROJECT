/* Little Sprout Farm: thrown when the player is too tired. */
package logic.exception;

/** Thrown when the player is too tired. */
public class NotEnoughEnergyException extends InvalidActionException {
    /** Creates the exception with its message. */
    public NotEnoughEnergyException() {
        super("Too tired!");
    }
}
