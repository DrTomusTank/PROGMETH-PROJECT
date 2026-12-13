/* Little Sprout Farm: food given to animals. */
package entity.item;

import entity.base.Item;

/** Food that is given to animals. */
public class AnimalFeed extends Item {

    /** Creates one kind of animal feed. */
    public AnimalFeed() {
        super("Animal Feed");
    }

    @Override
    public String getImageKey() {
        return "feed";
    }
}
