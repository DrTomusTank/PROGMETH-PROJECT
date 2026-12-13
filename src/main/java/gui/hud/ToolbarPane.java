/* Little Sprout Farm: picks what the player holds. */
package gui.hud;

import entity.base.Item;
import entity.base.Processor;
import entity.item.AnimalFeed;
import entity.item.Produce;
import entity.item.Seed;
import entity.tool.Hoe;
import entity.tool.Sickle;
import entity.tool.WateringCan;
import gui.scene.GamePane;
import gui.util.ImageLoader;
import gui.util.TextFormatter;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.HBox;
import logic.game.GameLogic;

import java.util.Comparator;
import java.util.List;

/** The buttons that choose what the player holds. */
public class ToolbarPane extends HBox {
    private static final int SPACING = 4;
    private static final int PICTURE_SIZE = 32;
    private static final int BUTTON_WIDTH = 64;
    private static final int BUTTON_HEIGHT = 60;

    private final GameLogic game = GameLogic.getInstance();
    private final GamePane parent;
    private final List<Item> tools = List.of(new Hoe(), new WateringCan(), new Sickle());

    /**
     * Creates the panel.
     *
     * @param parent the game screen that receives the results
     */
    public ToolbarPane(GamePane parent) {
        super(SPACING);
        this.parent = parent;
        getStyleClass().add("toolbar");
    }

    /** Redraws the tools and the items in the bag. */
    public void refresh() {
        getChildren().clear();                                   // ลบปุ่มเก่า
        getChildren().add(createButton(null, "Hand", ""));       // มือเปล่า
        for (Item tool : tools) {
            getChildren().add(createButton(tool, findShortName(tool), tool.getName()));
        }
        game.getPlayer().getInventory().getItems().keySet().stream()  // ของในกระเป๋า
                .filter(this::isHoldable)                        // เฉพาะที่ถือได้
                .sorted(Comparator.comparing(Item::getImageKey)) // เรียงให้ที่เดิม
                .forEach(this::addBagButton);                    // ทำปุ่มทีละอย่าง
    }

    private void addBagButton(Item item) {
        String count = "x" + game.getPlayer().getInventory().count(item);
        String name = TextFormatter.formatName(item.getName());
        getChildren().add(createButton(item, count, name));
    }

    private String findShortName(Item tool) {
        if (tool instanceof WateringCan) {
            return "Water";                                      // ชื่อเต็มยาวเกินปุ่ม
        }
        return tool.getName();
    }

    /* Only things that a click on the farm can use. */
    private boolean isHoldable(Item item) {
        if (item instanceof Seed || item instanceof AnimalFeed) {
            return true;
        }
        if (item instanceof Produce produce) {                   // ของที่เครื่องจักรรับ
            for (Processor processor : game.getFarm().getProcessors()) {
                if (processor.accepts(produce.getType())) {
                    return true;
                }
            }
        }
        return false;
    }

    private ToggleButton createButton(Item item, String text, String tooltip) {
        ToggleButton button = new ToggleButton(text);            // ปุ่มที่ค้างได้
        if (item != null) {
            button.setGraphic(ImageLoader.createView(item.getImageKey(), PICTURE_SIZE));
            button.setTooltip(new Tooltip(tooltip));             // ชื่อตอนชี้เมาส์
        }
        button.setContentDisplay(ContentDisplay.TOP);            // รูปอยู่บน ข้อความล่าง
        button.getStyleClass().add("slot");
        button.setMinSize(BUTTON_WIDTH, BUTTON_HEIGHT);
        button.setSelected(isHeld(item));                        // ของที่ถืออยู่ให้เด่น
        button.setOnAction(event -> holdItem(item));
        return button;
    }

    private boolean isHeld(Item item) {
        Item held = game.getPlayer().getHeldItem();
        if (item == null) {
            return held == null;
        }
        return item.equals(held);
    }

    private void holdItem(Item item) {
        game.getPlayer().setHeldItem(item);
        parent.refreshAll();
    }
}
