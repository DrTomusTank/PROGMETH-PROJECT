/* Little Sprout Farm: the screen that explains the rules. */
package gui.scene;

import gui.util.ImageLoader;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import logic.game.GameLogic;

/** The screen that explains the rules. */
public class HowToPlayPane extends VBox {          // แถวเรียงบนลงล่าง
    private static final int SPACING = 12;
    private static final int ROW_SPACING = 16;
    private static final int PICTURE_SIZE = 40;
    private static final int TEXT_WIDTH = 720;

    /**
     * Creates the screen.
     *
     * @param scenes the screen switcher
     */
    public HowToPlayPane(SceneManager scenes) {
        super(SPACING);
        setAlignment(Pos.CENTER);
        getStyleClass().add("menu");
        Label title = new Label("How to Play");
        title.getStyleClass().add("heading");
        Button backButton = new Button("Back");
        backButton.setOnAction(event -> scenes.showMenu());
        getChildren().add(title);      // ลำดับที่ add = ลำดับบนจอ
        addFarmRules();
        addMoneyRules();
        getChildren().add(backButton);
    }

    private void addFarmRules() {
        addRule("weather_sunny", "Have " + GameLogic.GOAL + " gold by the end of day "
                + GameLogic.LAST_DAY + ". Farm actions cost 1 energy. Sleep to end the day.");
        addRule("tool_hoe", "Till grass with the hoe. Buy seeds, pick them, click tilled soil.");
        addRule("tool_watering_can", "Water every day. Rain is free. Dry crops soon die.");
        addRule("tool_sickle", "Harvest with the sickle. Tomatoes and strawberries grow back.");
    }

    private void addMoneyRules() {
        addRule("animal_cow", "Buy animals. Hold feed to feed them, an empty hand to collect.");
        addRule("processor_mill", "Put wheat, milk or wool in a machine to make it worth more.");
        addRule("feed", "Sell from the Bag tab. Deliver orders for a bonus.");
    }

    private void addRule(String imageKey, String text) {
        Label label = new Label(text);
        label.setPrefWidth(TEXT_WIDTH);
        label.setWrapText(true);                 // ยาวเกินให้ขึ้นบรรทัดใหม่
        HBox row = new HBox(ROW_SPACING, ImageLoader.createView(imageKey, PICTURE_SIZE), label);
        row.setAlignment(Pos.CENTER);
        getChildren().add(row);
    }
}