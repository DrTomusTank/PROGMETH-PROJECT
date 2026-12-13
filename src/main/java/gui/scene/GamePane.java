/* Little Sprout Farm: the main game screen that holds every panel. */
package gui.scene;

import gui.farm.AnimalPenPane;
import gui.farm.ProcessorPane;
import javafx.scene.control.Alert;
import logic.enums.Weather;
import gui.farm.FarmGridPane;
import gui.hud.InventoryPane;
import gui.hud.OrderBoardPane;
import gui.hud.ShopPane;
import gui.hud.ToolbarPane;
import gui.hud.TopBar;
import gui.util.SoundManager;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import logic.game.GameLogic;

/** The main game screen; every action ends in {@link #refreshAll()}. */
public class GamePane extends BorderPane {          // BorderPane = บน กลาง ล่าง ซ้าย ขวา
    private static final int SIDE_WIDTH = 360;
    private static final int FIELD_SPACING = 8;

    private final SceneManager scenes;
    private final GameLogic game = GameLogic.getInstance();
    private final Label message = new Label("Pick the hoe and till some soil.");
    private final InventoryPane inventory = new InventoryPane(this);
    private final OrderBoardPane orders = new OrderBoardPane(this);
    private final TopBar topBar = new TopBar(this::sleep);   // นอน = เรียก sleep()
    private final FarmGridPane farmGrid = new FarmGridPane(this);
    private final ToolbarPane toolbar = new ToolbarPane(this);
    private final ShopPane shop = new ShopPane(this);
    private final AnimalPenPane animalPen = new AnimalPenPane(this);
    private final ProcessorPane processors = new ProcessorPane(this);

    /**
     * Creates the screen.
     *
     * @param scenes the screen switcher
     */
    public GamePane(SceneManager scenes) {
        this.scenes = scenes;                           // ไว้เปลี่ยนไปหน้าจบ
        message.getStyleClass().add("message");
        setTop(topBar);
        setCenter(createField());
        setRight(createSidePanel());
        setBottom(new VBox(message, toolbar));
        refreshAll();                                   // ใส่ค่าครั้งแรก
    }

    private VBox createField() {
        VBox field = new VBox(FIELD_SPACING, farmGrid, animalPen, processors);
        field.setAlignment(Pos.TOP_CENTER);
        field.getStyleClass().add("field");
        return field;
    }

    private TabPane createSidePanel() {
        TabPane side = new TabPane(createTab("Shop", shop), createTab("Bag", inventory),
                createTab("Orders", orders));
        side.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);   // ไม่มีปุ่มปิดแท็บ
        side.setPrefWidth(SIDE_WIDTH);
        return side;
    }

    private Tab createTab(String title, Region content) {
        ScrollPane scroll = new ScrollPane(content);          // ยาวเกินก็เลื่อนได้
        scroll.setFitToWidth(true);
        return new Tab(title, scroll);
    }

    /**
     * Plays a sound, shows any error and redraws the screen.
     *
     * @param error the message to show, or null if the action worked
     * @param sound sound to play on success
     */
    public void reportResult(String error, String sound) {
        if (error == null) {
            SoundManager.play(sound);
            showMessage("", false);
        } else {
            SoundManager.play("error");
            showMessage(error, true);                   // ข้อความสีแดง
        }
        refreshAll();
    }

    /** Redraws every panel and keeps the season music playing. */
    public void refreshAll() {
        topBar.refresh();
        farmGrid.refresh();
        toolbar.refresh();
        shop.refresh();
        inventory.refresh();
        orders.refresh();
        animalPen.refresh();
        processors.refresh();
        SoundManager.playMusic("music_" + game.getClock().getSeason().name().toLowerCase());
    }

    private void showMessage(String text, boolean isError) {
        message.setText(text);
        message.getStyleClass().remove("error");
        if (isError) {
            message.getStyleClass().add("error");
        }
    }

    private void sleep() {
        game.endDay();
        SoundManager.play("sleep");
        if (game.isGameOver()) {
            scenes.showEnd();                           // ครบ 28 วัน
            return;                                     // จบเลย ไม่วาดต่อ
        }
        showMessage("", false);
        refreshAll();
        showMorningAlert();
    }

    private void showMorningAlert() {
        String text = "It is sunny today.";
        if (Weather.RAINY.equals(game.getWeather().getToday())) {
            text = "It is raining today.";
        }
        Alert alert = new Alert(Alert.AlertType.INFORMATION, text);
        alert.initOwner(getScene().getWindow());        // ให้เด้งบนหน้าต่างเกม
        alert.setTitle("Good morning");
        alert.setHeaderText(game.getClock().toString());   // "Day 2 · Spring"
        alert.show();
    }
}
