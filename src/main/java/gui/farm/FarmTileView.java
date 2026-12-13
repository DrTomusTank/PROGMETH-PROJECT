/* Little Sprout Farm: one square of the field, the soil with the crop on top. */
package gui.farm;

import entity.base.Crop;
import entity.farm.FarmTile;
import gui.util.ImageLoader;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import logic.enums.SoilState;

/** The picture of one tile: the soil with the crop on top. */
public class FarmTileView extends StackPane {
    private static final int SIZE = 56;

    private final ImageView soil = ImageLoader.createView("soil_grass", SIZE);
    private final ImageView plant = ImageLoader.createView("crop_seed", SIZE);

    /**
     * Creates a tile view.
     *
     * @param onClick what to do when the tile is clicked
     */
    public FarmTileView(Runnable onClick) {
        getChildren().addAll(soil, plant);
        getStyleClass().add("tile");
        setOnMouseClicked(event -> onClick.run());
    }

    /**
     * Shows the current state of a tile.
     *
     * @param tile the tile to show
     */
    public void refresh(FarmTile tile) {
        Crop crop = tile.getCrop();
        soil.setImage(ImageLoader.get(findGround(tile)));
        plant.setVisible(crop != null);
        if (crop != null) {
            plant.setImage(ImageLoader.get(crop.getImageKey()));
        }
    }

    private String findGround(FarmTile tile) {
        if (!SoilState.TILLED.equals(tile.getSoilState())) {
            return "soil_grass";
        }
        Crop crop = tile.getCrop();
        if ((crop != null) && crop.isWateredToday()) {
            return "soil_wet";
        }
        return "soil_tilled";
    }
}
