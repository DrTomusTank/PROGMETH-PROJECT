/* Little Sprout Farm: the win or lose screen after the last day. */
package gui.scene;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import logic.game.GameLogic;

/** The win or lose screen after the last day. */
public class EndScreenPane extends VBox {          // เรียงบนลงล่าง
    private static final int SPACING = 20;

    /**
     * Creates the screen.
     *
     * @param scenes the screen switcher
     */
    public EndScreenPane(SceneManager scenes) {
        super(SPACING);
        setAlignment(Pos.CENTER);
        getStyleClass().add("menu");                     // พื้นหลังแบบหน้าเมนู
        GameLogic game = GameLogic.getInstance();
        Label title = new Label(game.isWin() ? "You Win!" : "Time is Up");   // ชนะหรือแพ้
        title.getStyleClass().add("title");
        int money = game.getPlayer().getMoney();
        Label result = new Label("Final gold: " + money + " / " + GameLogic.GOAL);
        result.getStyleClass().add("heading");

        Button againButton = new Button("Play Again");
        againButton.setOnAction(event -> scenes.startGame());   // เริ่มเกมใหม่
        Button menuButton = new Button("Main Menu");
        menuButton.setOnAction(event -> scenes.showMenu());     // กลับหน้าเมนู

        getChildren().addAll(title, result, againButton, menuButton);
    }
}

