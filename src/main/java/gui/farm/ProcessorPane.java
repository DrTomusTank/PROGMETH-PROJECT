/* Little Sprout Farm: the three machines. */
package gui.farm;

import entity.base.Processor;
import gui.scene.GamePane;
import gui.util.ImageLoader;
import gui.util.TextFormatter;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.layout.HBox;
import logic.game.GameLogic;

import java.util.List;

/** The row of machines. */
public class ProcessorPane extends HBox {             // เรียงซ้ายไปขวา
    private static final int SPACING = 10;
    private static final int PICTURE_SIZE = 40;
    private static final int BUTTON_WIDTH = 170;

    private final GameLogic game = GameLogic.getInstance();
    private final GamePane parent;

    /**
     * Creates the panel.
     *
     * @param parent the game screen that receives the results
     */
    public ProcessorPane(GamePane parent) {
        super(SPACING);
        this.parent = parent;
        setAlignment(Pos.CENTER);
    }

    /** Redraws the machines and their status. */
    public void refresh() {
        getChildren().clear();
        List<Processor> processors = game.getFarm().getProcessors();
        for (int i = 0; i < processors.size(); i++) {
            getChildren().add(createButton(processors.get(i), i));   // i = เครื่องที่เท่าไร
        }
    }

    private Button createButton(Processor processor, int index) {
        Button button = new Button(findStatus(processor),
                ImageLoader.createView(processor.getImageKey(), PICTURE_SIZE));
        button.setContentDisplay(ContentDisplay.TOP);
        button.getStyleClass().add("slot");
        button.setPrefWidth(BUTTON_WIDTH);
        button.setOnAction(event ->
                parent.reportResult(game.interactProcessor(index), "plant"));   // "plant" = เสียง
        return button;
    }

    private String findStatus(Processor processor) {
        String name = TextFormatter.formatName(processor.getOutputType().name());   // "Flour"
        if (processor.isOutputReady()) {
            return name + " done!";
        } else if (processor.isBusy()) {
            return name + " in " + processor.getDaysLeft() + " day(s)";
        } else {
            return name + " maker: empty";
        }
    }
}
