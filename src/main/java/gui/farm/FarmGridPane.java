/* Little Sprout Farm: the field of tiles. */
package gui.farm;

import entity.base.Item;
import entity.farm.Farm;
import entity.item.Seed;
import entity.tool.Hoe;
import entity.tool.Sickle;
import entity.tool.WateringCan;
import gui.scene.GamePane;
import javafx.geometry.Pos;
import javafx.scene.layout.GridPane;
import logic.game.GameLogic;

/** The field of tiles. */
public class FarmGridPane extends GridPane {              // GridPane = ตาราง
    private static final int GAP = 3;

    private final GameLogic game = GameLogic.getInstance();
    private final GamePane parent;                        // ไว้รายงานผลกลับ
    private final FarmTileView[][] views = new FarmTileView[Farm.WIDTH][Farm.HEIGHT];

    /**
     * Creates the panel.
     *
     * @param parent the game screen that receives the results
     */
    public FarmGridPane(GamePane parent) {
        this.parent = parent;
        setHgap(GAP);
        setVgap(GAP);
        setAlignment(Pos.CENTER);
        createTiles();
    }

    private void createTiles() {
        for (int x = 0; x < Farm.WIDTH; x++) {
            for (int y = 0; y < Farm.HEIGHT; y++) {
                int column = x;                           // จำเลขของช่องนี้
                int row = y;
                views[x][y] = new FarmTileView(() -> clickTile(column, row));
                add(views[x][y], x, y);                   // วางที่คอลัมน์ x แถว y
            }
        }
    }

    private void clickTile(int x, int y) {
        String sound = findSound(game.getPlayer().getHeldItem());  // เลือกเสียงก่อน
        parent.reportResult(game.interactTile(x, y), sound);       // ทำ แล้วส่งผลให้ GamePane
    }

    private String findSound(Item held) {
        if (held instanceof Hoe) {
            return "till";
        }
        if (held instanceof WateringCan) {
            return "water";
        }
        if (held instanceof Sickle) {
            return "harvest";
        }
        if (held instanceof Seed) {
            return "plant";
        }
        return "error";
    }

    /** Redraws every tile. */
    public void refresh() {
        for (int x = 0; x < Farm.WIDTH; x++) {
            for (int y = 0; y < Farm.HEIGHT; y++) {
                views[x][y].refresh(game.getFarm().getTile(x, y));
            }
        }
    }
}
