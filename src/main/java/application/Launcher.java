/* Little Sprout Farm: entry point that starts the JavaFX application from a jar. */
package application;

import javafx.application.Application;

/** Entry point that lets the jar start JavaFX. */
public class Launcher {
    /** Creates the launcher. */
    public Launcher() {
    }

    /**
     * Starts the application.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        Application.launch(Main.class, args);
    }
}
