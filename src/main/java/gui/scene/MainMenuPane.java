/* Little Sprout Farm: the first screen of the game. */
package gui.scene;

import gui.util.ImageLoader;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

/** The first screen of the game. */
public class MainMenuPane extends VBox {
    private static final int SPACING = 16;
    private static final int COW_SIZE = 64;

    /**
     * Creates the screen.
     *
     * @param scenes the screen switcher
     */
    public MainMenuPane(SceneManager scenes) {
        super(SPACING);
        setAlignment(Pos.CENTER);
        getStyleClass().add("menu");

        Label title = new Label("Little Sprout Farm");
        title.getStyleClass().add("title");
        ImageView cow = ImageLoader.createView("animal_cow", COW_SIZE);

        Button playButton = new Button("Play");
        playButton.setOnAction(event -> scenes.startGame());
        Button howToButton = new Button("How to Play");
        howToButton.setOnAction(event -> scenes.showHowToPlay());
        Button quitButton = new Button("Quit");
        quitButton.setOnAction(event -> Platform.exit());

        getChildren().addAll(title, cow, playButton, howToButton, quitButton);
    }
}
