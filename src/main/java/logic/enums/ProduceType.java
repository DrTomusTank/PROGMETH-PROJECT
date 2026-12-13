/* Little Sprout Farm: the kinds of produce with their base price. */
package logic.enums;

/** The kinds of produce with their base price. */
public enum ProduceType {
    /** Wheat. */
    WHEAT(25),
    /** Carrot. */
    CARROT(35),
    /** Corn. */
    CORN(90),
    /** Tomato. */
    TOMATO(80),
    /** Strawberry. */
    STRAWBERRY(110),
    /** Egg from a chicken. */
    EGG(30),
    /** Milk from a cow. */
    MILK(70),
    /** Wool from a sheep. */
    WOOL(120),
    /** Flour from the mill. */
    FLOUR(60),
    /** Cheese from the cheese press. */
    CHEESE(160),
    /** Cloth from the loom. */
    CLOTH(260);

    private final int basePrice;

    ProduceType(int basePrice) {
        this.basePrice = basePrice;
    }

    /**
     * Returns the price before the daily change.
     *
     * @return the price before the daily change
     */
    public int getBasePrice() {
        return basePrice;
    }
}
