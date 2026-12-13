/* Little Sprout Farm: the shop for seeds, feed and animals. */
package gui.hud;

import entity.animal.Chicken;
import entity.animal.Cow;
import entity.animal.Sheep;
import entity.base.Animal;
import entity.item.Seed;
import gui.scene.GamePane;
import gui.util.ImageLoader;
import gui.util.TextFormatter;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import logic.enums.CropType;
import logic.enums.Season;
import logic.game.GameLogic;
import logic.game.Market;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

/** The shop for seeds, feed and animals. */
public class ShopPane extends VBox {                    // แถวเรียงบนลงล่าง
    private static final int SPACING = 4;
    private static final int ROW_SPACING = 8;
    private static final int PICTURE_SIZE = 32;

    private final GameLogic game = GameLogic.getInstance();
    private final GamePane parent;                      // ไว้รายงานผลการซื้อ

    /**
     * Creates the panel.
     *
     * @param parent the game screen that receives the results
     */
    public ShopPane(GamePane parent) {
        super(SPACING);
        this.parent = parent;
        getStyleClass().add("panel");
    }

    /** Redraws the goods for the current season. */
    public void refresh() {
        getChildren().clear();                          // ลบของเก่า
        getChildren().add(createHeading("Seeds"));
        for (CropType crop : CropType.values()) {       // พืชทุกชนิด
            getChildren().add(createSeedRow(crop));
        }
        getChildren().add(createHeading("Animals"));
        getChildren().add(createRow("feed", "Animal Feed  " + Market.FEED_PRICE + "g",
                game::buyFeed));
        List<Supplier<Animal>> animals = List.of(Chicken::new, Cow::new, Sheep::new);
        for (Supplier<Animal> supplier : animals) {
            getChildren().add(createAnimalRow(supplier));
        }
    }

    private HBox createSeedRow(CropType crop) {
        String text = TextFormatter.formatName(crop.name()) + "  " + crop.getSeedPrice() + "g, "
                + crop.getDaysToGrow() + " days";
        if (!crop.canGrowIn(game.getClock().getSeason())) {
            text = text + "  (wrong season)";           // เตือน แต่ยังซื้อได้
        }
        List<String> seasons = new ArrayList<>();       // ฤดูที่พืชนี้อยู่ได้
        for (Season season : Season.values()) {
            if (crop.canGrowIn(season)) {
                seasons.add(TextFormatter.formatName(season.name()));
            }
        }
        boolean isAllYear = seasons.size() == Season.values().length;
        text = text + "\n" + (isAllYear ? "All seasons" : String.join(", ", seasons));
        String imageKey = new Seed(crop).getImageKey();
        return createRow(imageKey, text, () -> game.buySeed(crop));
    }

    private HBox createAnimalRow(Supplier<Animal> supplier) {
        Animal sample = supplier.get();                 // ตัวอย่างไว้อ่านราคาและรูป
        String text = sample.getName() + "  " + sample.getPrice() + "g, "
                + TextFormatter.formatName(sample.getProduceType().name())
                + " every " + sample.getProduceInterval() + "d";
        return createRow(sample.getImageKey(), text, () -> game.buyAnimal(supplier.get()));
    }

    private Label createHeading(String text) {
        Label label = new Label(text);
        label.getStyleClass().add("heading");
        return label;
    }

    private HBox createRow(String imageKey, String text, Supplier<String> purchase) {
        Button button = new Button("Buy");
        button.setMinWidth(USE_PREF_SIZE);              // ห้ามบีบปุ่มจนตัวหนังสือหาย
        button.setOnAction(event -> parent.reportResult(purchase.get(), "coin"));
        Region gap = new Region();
        HBox.setHgrow(gap, Priority.ALWAYS);            // ดันปุ่มไปชิดขวา
        HBox row = new HBox(ROW_SPACING, ImageLoader.createView(imageKey, PICTURE_SIZE),
                new Label(text), gap, button);
        row.setAlignment(Pos.CENTER_LEFT);
        return row;
    }
}
