/* Little Sprout Farm: switches the window between screens. */
package gui.scene;

import gui.util.SoundManager;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import logic.game.GameLogic;

/** Switches the window between screens. */
public class SceneManager {
    private static final int WIDTH = 1024;
    private static final int HEIGHT = 640;

    private final Scene scene = new Scene(new StackPane(), WIDTH, HEIGHT);

    /**
     * Puts the game scene in the window.
     *
     * @param stage the game window
     */
    public SceneManager(Stage stage) {
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
        stage.setScene(scene);
    }

    /** Shows the main menu. */
    public void showMenu() {
        SoundManager.playMusic("music_menu");
        show(new MainMenuPane(this));
    }

    /** Shows the rules. */
    public void showHowToPlay() {
        SoundManager.play("coin");
        show(new HowToPlayPane(this));
    }

    /** Starts a new game. */
    public void startGame() {
        GameLogic.getInstance().resetGame();
        show(new GamePane(this));
    }

    /** Shows the win or lose screen. */
    public void showEnd() {
        show(new EndScreenPane(this));
    }

    private void show(Parent root) {
        scene.setRoot(root);
    }
}
