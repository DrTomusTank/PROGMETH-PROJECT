/* Little Sprout Farm: opens the game window and shows the main menu. */
package application;

import gui.scene.SceneManager;
import javafx.application.Application;
import javafx.stage.Stage;

/** The JavaFX application that opens the game window. */
public class Main extends Application {

    /** Creates the application; JavaFX calls this. */
    public Main() {
    }

    @Override
    public void start(Stage stage) {
        SceneManager scenes = new SceneManager(stage);
        scenes.showMenu();
        stage.setTitle("Little Sprout Farm");
        stage.setResizable(false);
        stage.show();
    }
}
