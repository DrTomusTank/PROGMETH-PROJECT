/* Little Sprout Farm: the bag, with a Sell button for produce. */
package gui.hud;

import entity.base.Item;
import entity.item.Produce;
import gui.scene.GamePane;
import gui.util.ImageLoader;
import gui.util.TextFormatter;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import logic.game.GameLogic;

import java.util.Comparator;
import java.util.List;

/** The bag, with a Sell button for produce. */
public class InventoryPane extends GridPane {
    private static final int COLUMN_GAP = 10;
    private static final int ROW_GAP = 6;
    private static final int PICTURE_SIZE = 32;
    private static final int PICTURE_COLUMN = 0;        // รูป
    private static final int NAME_COLUMN = 1;           // ชื่อ
    private static final int COUNT_COLUMN = 2;          // จำนวน
    private static final int SELL_COLUMN = 3;           // ปุ่มขาย

    private final GameLogic game = GameLogic.getInstance();
    private final GamePane parent;

    /**
     * Creates the panel.
     *
     * @param parent the game screen that receives the results
     */
    public InventoryPane(GamePane parent) {
        this.parent = parent;
        setHgap(COLUMN_GAP);
        setVgap(ROW_GAP);
        setAlignment(Pos.TOP_CENTER);
        getStyleClass().add("panel");
    }

    /** Redraws the items in the bag. */
    public void refresh() {
        getChildren().clear();
        List<Item> items = game.getPlayer().getInventory().getItems().keySet().stream()
                .sorted(Comparator.comparing(Item::getName))     // เรียงตามชื่อ
                .toList();
        if (items.isEmpty()) {
            add(new Label("Your bag is empty."), PICTURE_COLUMN, 0);
        }
        for (int row = 0; row < items.size(); row++) {
            addItemRow(items.get(row), row);                     // 1 ชนิด 1 แถว
        }
    }

    private void addItemRow(Item item, int row) {
        add(ImageLoader.createView(item.getImageKey(), PICTURE_SIZE), PICTURE_COLUMN, row);
        add(new Label(TextFormatter.formatName(item.getName())), NAME_COLUMN, row);
        add(new Label("x" + game.getPlayer().getInventory().count(item)), COUNT_COLUMN, row);
        if (item instanceof Produce produce) {                   // ขายได้แค่ผลผลิต
            add(createSellButton(produce), SELL_COLUMN, row);
        }
    }

    private Button createSellButton(Produce produce) {
        int price = game.getMarket().getSellPrice(produce.getType());   // ราคาวันนี้
        Button sellButton = new Button("Sell " + price + "g");
        sellButton.setOnAction(event ->
                parent.reportResult(game.sell(produce.getType()), "coin"));
        return sellButton;
    }
}