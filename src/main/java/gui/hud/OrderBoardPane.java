/* Little Sprout Farm: the customer orders. */
package gui.hud;

import entity.item.Produce;
import gui.scene.GamePane;
import gui.util.TextFormatter;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import logic.enums.ProduceType;
import logic.game.GameLogic;
import logic.game.Order;

import java.util.List;
import java.util.Map;

/** The open customer orders. */
public class OrderBoardPane extends VBox {
    private static final int SPACING = 10;
    private static final int CARD_SPACING = 4;

    private final GameLogic game = GameLogic.getInstance();
    private final GamePane parent;

    /**
     * Creates the panel.
     *
     * @param parent the game screen that receives the results
     */
    public OrderBoardPane(GamePane parent) {
        super(SPACING);
        this.parent = parent;
        getStyleClass().add("panel");
    }

    /** Redraws the order cards. */
    public void refresh() {
        getChildren().clear();
        List<Order> orders = game.getOrderBoard().getOrders();
        for (int i = 0; i < orders.size(); i++) {
            getChildren().add(createCard(orders.get(i), i));     // i = ใบที่เท่าไร
        }
    }

    private VBox createCard(Order order, int index) {
        VBox card = new VBox(CARD_SPACING);
        card.getStyleClass().add("card");                        // พื้นขาว มีขอบ
        for (Map.Entry<ProduceType, Integer> entry : order.getRequired().entrySet()) {
            card.getChildren().add(createNeedLabel(entry.getKey(), entry.getValue()));
        }
        card.getChildren().add(new Label("Reward " + order.getReward() + "g, "
                + order.getDaysLeft() + " day(s) left"));
        card.getChildren().add(createDeliverButton(order, index));
        return card;
    }

    private Label createNeedLabel(ProduceType type, int amount) {
        int owned = game.getPlayer().getInventory().count(new Produce(type));
        String name = TextFormatter.formatName(type.name());
        return new Label(amount + " x " + name + "   (you have " + owned + ")");
    }

    private Button createDeliverButton(Order order, int index) {
        Button deliverButton = new Button("Deliver");
        deliverButton.setDisable(!order.canFulfill(game.getPlayer().getInventory()));
        deliverButton.setOnAction(event ->
                parent.reportResult(game.deliverOrder(index), "coin"));
        return deliverButton;
    }
}