/* Little Sprout Farm: thrown when the player tries something that is not allowed. */
package logic.exception;

/** Thrown when the player does something that is not allowed. */
public class InvalidActionException extends Exception {
    /**
     * Creates the exception.
     *
     * @param message the text shown to the player
     */
    public InvalidActionException(String message) {
        super(message);
    }
}
