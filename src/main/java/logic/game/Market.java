/* Little Sprout Farm: buying and selling, with sell prices that move every night. */
package logic.game;

import entity.base.Animal;
import entity.base.DailyUpdatable;
import entity.base.Item;
import entity.farm.Farm;
import entity.item.AnimalFeed;
import entity.item.Produce;
import entity.item.Seed;
import logic.enums.CropType;
import logic.enums.ProduceType;
import logic.enums.Season;
import logic.enums.Weather;
import logic.exception.InvalidActionException;
import logic.exception.NotEnoughMoneyException;
import logic.player.Player;

import java.util.EnumMap;
import java.util.Random;

/** Buys and sells; sell prices change every night. */
public class Market implements DailyUpdatable {
    /** Price of one animal feed. */
    public static final int FEED_PRICE = 10;
    private static final double START_MULTIPLIER = 1.0;
    private static final double MIN_MULTIPLIER = 0.7;
    private static final double MAX_MULTIPLIER = 1.5;
    private static final double MIN_DAILY_CHANGE = 0.85;
    private static final double MAX_DAILY_CHANGE = 1.15;

    // ตารางจำตัวคูณของของขายแต่ละชนิด
    private final EnumMap<ProduceType, Double> multipliers = new EnumMap<>(ProduceType.class);
    private final Random random;

    /**
     * Creates a market with normal prices.
     *
     * @param random source of price changes
     */
    public Market(Random random) {
        this.random = random;
        for (ProduceType type : ProduceType.values()) {
            multipliers.put(type, START_MULTIPLIER);      // วันแรกราคาปกติ
        }
    }

    /**
     * Returns today's price multiplier.
     *
     * @param type the produce
     * @return the multiplier
     */
    public double getMultiplier(ProduceType type) {
        return multipliers.get(type);
    }

    /**
     * Returns today's sell price.
     *
     * @param type the produce
     * @return the price in gold
     */
    public int getSellPrice(ProduceType type) {
        return (int) Math.round(type.getBasePrice() * multipliers.get(type));
    }

    /**
     * Sells one produce.
     *
     * @param player the player doing the action
     * @param type the produce
     * @throws InvalidActionException if the player has none
     */
    public void sell(Player player, ProduceType type) throws InvalidActionException {
        if (!player.useItem(new Produce(type))) {          // เอาออกจากกระเป๋า 1 ชิ้น
            throw new InvalidActionException("You have nothing to sell.");
        }
        player.earn(getSellPrice(type));                   // แล้วค่อยได้เงิน
    }

    /**
     * Buys one seed.
     *
     * @param player the player doing the action
     * @param type the crop of the seed
     * @throws InvalidActionException if there is not enough money or room
     */
    public void buySeed(Player player, CropType type) throws InvalidActionException {
        buyItem(player, new Seed(type), type.getSeedPrice());
    }

    /**
     * Buys one animal feed.
     *
     * @param player the player doing the action
     * @throws InvalidActionException if there is not enough money or room
     */
    public void buyFeed(Player player) throws InvalidActionException {
        buyItem(player, new AnimalFeed(), FEED_PRICE);
    }

    /**
     * Buys an animal and puts it in the barn.
     *
     * @param player the player doing the action
     * @param farm the farm
     * @param animal the animal to buy
     * @throws InvalidActionException if there is not enough money or room
     */
    public void buyAnimal(Player player, Farm farm, Animal animal)
            throws InvalidActionException {
        checkMoney(player, animal.getPrice());
        farm.addAnimal(animal);                            // คอกอาจเต็ม
        player.spend(animal.getPrice());
    }

    private void buyItem(Player player, Item item, int price) throws InvalidActionException {
        checkMoney(player, price);                         // ① เงินพอไหม
        player.getInventory().add(item);                   // ② ใส่กระเป๋า (อาจเต็ม)
        player.spend(price);                               // ③ หักเงิน
    }

    private void checkMoney(Player player, int price) throws NotEnoughMoneyException {
        if (player.getMoney() < price) {
            throw new NotEnoughMoneyException();
        }
    }

    @Override
    public void onNewDay(Weather lastWeather, Season newSeason) {
        for (ProduceType type : ProduceType.values()) {
            double nextMultiplier = multipliers.get(type) * rollChange();
            // บีบให้อยู่ในช่วง MIN ถึง MAX
            double capped = Math.min(MAX_MULTIPLIER, nextMultiplier);
            multipliers.put(type, Math.max(MIN_MULTIPLIER, capped));
        }
    }

    private double rollChange() {                          // สุ่มเลข 0.85–1.15
        return MIN_DAILY_CHANGE + random.nextDouble() * (MAX_DAILY_CHANGE - MIN_DAILY_CHANGE);
    }
}
