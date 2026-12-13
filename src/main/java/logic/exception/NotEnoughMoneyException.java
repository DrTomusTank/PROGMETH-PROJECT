/* Little Sprout Farm: thrown when the player cannot afford something. */
package logic.exception;

/** Thrown when the player cannot afford something. */
public class NotEnoughMoneyException extends InvalidActionException {
    /** Creates the exception with its message. */
    public NotEnoughMoneyException() {
        super("Not enough money!");
    }
}
