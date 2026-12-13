/* Little Sprout Farm: the barn; click an animal to feed it or collect from it. */
package gui.farm;

import entity.animal.Chicken;
import entity.animal.Cow;
import entity.base.Animal;
import entity.farm.Farm;
import gui.scene.GamePane;
import gui.util.ImageLoader;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import logic.game.GameLogic;
import java.util.List;

/** The barn; click an animal to feed it or collect from it. */
public class AnimalPenPane extends HBox {          // เรียงซ้ายไปขวา
    private static final int SPACING = 6;
    private static final int MIN_HEIGHT = 78;
    private static final int PICTURE_SIZE = 40;
    private static final int BUTTON_WIDTH = 90;

    private final GameLogic game = GameLogic.getInstance();
    private final GamePane parent;

    /**
     * Creates the panel.
     *
     * @param parent the game screen that receives the results
     */
    public AnimalPenPane(GamePane parent) {
        super(SPACING);
        this.parent = parent;
        setAlignment(Pos.CENTER);
        setMinHeight(MIN_HEIGHT);                  // คอกว่างก็ยังสูงเท่าเดิม
    }

    /** Redraws one button for each animal. */
    public void refresh() {
        getChildren().clear();
        List<Animal> animals = game.getFarm().getAnimals();
        if (animals.isEmpty()) {
            getChildren().add(new Label("The barn is empty (0/" + Farm.MAX_ANIMALS
                    + "). Buy animals in the Shop."));
        }
        for (int i = 0; i < animals.size(); i++) {
            getChildren().add(createButton(animals.get(i), i));   // i = ตัวที่เท่าไร
        }
    }

    private Button createButton(Animal animal, int index) {
        Button button = new Button(findStatus(animal),                 // ข้อความ
                ImageLoader.createView(animal.getImageKey(), PICTURE_SIZE));   // รูป
        button.setContentDisplay(ContentDisplay.TOP);
        button.getStyleClass().add("slot");
        button.setPrefWidth(BUTTON_WIDTH);
        String sound = findSound(animal);
        button.setOnAction(event -> parent.reportResult(game.interactAnimal(index), sound));
        return button;
    }

    private String findStatus(Animal animal) {
        if (animal.isProductReady()) {
            return "Ready!";                       // เช็กก่อน สำคัญที่สุด
        }
        if (animal.isFedToday()) {
            return "Fed";
        }
        return "Hungry";
    }

    private String findSound(Animal animal) {
        if (animal instanceof Chicken) {
            return "cluck";
        }
        if (animal instanceof Cow) {
            return "moo";
        }
        return "baa";                              // ที่เหลือคือแกะ
    }
}