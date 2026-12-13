/* Little Sprout Farm: the day, money, energy, weather and the Sleep button. */
package gui.hud;

import gui.util.ImageLoader;
import gui.util.TextFormatter;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import logic.game.GameLogic;
import logic.player.Player;

/** The bar with the day, money, energy, weather and Sleep button. */
public class TopBar extends HBox {                        // HBox = เรียงแนวนอน
    private static final int SPACING = 20;
    private static final int SMALL_SPACING = 6;
    private static final int ICON_SIZE = 24;

    private final GameLogic game = GameLogic.getInstance();
    private final Label money = new Label();              // ข้อความที่ต้องเปลี่ยนทีหลัง
    private final Label day = new Label();
    private final ProgressBar energy = new ProgressBar();
    private final Label energyText = new Label();
    private final HBox weather = new HBox(SMALL_SPACING);

    /**
     * Creates the bar.
     *
     * @param onSleep what to do when Sleep is pressed
     */
    public TopBar(Runnable onSleep) {                     // รับ "สิ่งที่จะทำเมื่อนอน"
        super(SPACING);
        setAlignment(Pos.CENTER_LEFT);
        getStyleClass().add("top-bar");

        Button sleepButton = new Button("Sleep");
        sleepButton.setOnAction(event -> onSleep.run());
        Region gap = new Region();                        // ช่องว่างยืดได้
        HBox.setHgrow(gap, Priority.ALWAYS);              // ดันปุ่ม Sleep ไปขวาสุด
        weather.setAlignment(Pos.CENTER_LEFT);
        HBox energyBox = new HBox(SMALL_SPACING, new Label("Energy"), energy, energyText);
        energyBox.setAlignment(Pos.CENTER_LEFT);

        getChildren().addAll(day, money, energyBox, weather, gap, sleepButton);
    }

    /** Updates the texts from the current game. */
    public void refresh() {
        day.setText(game.getClock().toString() + " / " + GameLogic.LAST_DAY);
        money.setText("Gold " + game.getPlayer().getMoney() + " / " + GameLogic.GOAL);
        int energyLeft = game.getPlayer().getEnergy();
        energy.setProgress(energyLeft / (double) Player.MAX_ENERGY);   // 0.0 ถึง 1.0
        energyText.setText(String.valueOf(energyLeft));
        refreshWeather();
    }

    private void refreshWeather() {
        String today = game.getWeather().getToday().name();
        String tomorrow = game.getWeather().getForecast().name();
        Label text = new Label(TextFormatter.formatName(today)
                + ", tomorrow " + TextFormatter.formatName(tomorrow));
        weather.getChildren().setAll(
                ImageLoader.createView("weather_" + today.toLowerCase(), ICON_SIZE), text);
    }
}
