/* Little Sprout Farm: the game rules; the screens talk only to this class. */
package logic.game;

import entity.base.Animal;
import entity.base.DailyUpdatable;
import entity.base.Tool;
import entity.farm.Farm;
import entity.farm.FarmTile;
import logic.enums.CropType;
import logic.enums.ProduceType;
import logic.enums.Season;
import logic.enums.Weather;
import logic.exception.InvalidActionException;
import logic.exception.NotEnoughEnergyException;
import logic.player.Player;

import java.util.ArrayList;
import java.util.Random;

/** The game rules; the screens talk only to this class. */
public class GameLogic {
    /** Gold needed to win. */
    public static final int GOAL = 3000;                 // เงินเป้าหมาย
    /** The last day of the game. */
    public static final int LAST_DAY = 28;               // วันสุดท้าย
    private static final String GAME_OVER_MESSAGE = "The game is over.";

    private static GameLogic instance;                   // เกมตัวเดียวของโปรแกรม

    private Farm farm;
    private Player player;
    private Market market;
    private OrderBoard orderBoard;
    private GameClock clock;
    private WeatherSystem weather;
    private boolean isGameOver;
    private boolean isWin;

    private GameLogic() {
        resetGame();
    }

    /**
     * Returns the only game of the program.
     *
     * @return the game
     */
    public static GameLogic getInstance() {
        if (instance == null) {
            instance = new GameLogic();
        }
        return instance;
    }

    /** Starts a new game with a random seed. */
    public void resetGame() {
        resetGame(new Random().nextLong());
    }

    /**
     * Starts a new game; the same seed gives the same weather, prices and orders.
     *
     * @param seed seed of the random numbers
     */
    public void resetGame(long seed) {
        Random random = new Random(seed);
        farm = new Farm();
        player = new Player();
        market = new Market(random);
        orderBoard = new OrderBoard(random);
        clock = new GameClock();
        weather = new WeatherSystem(random);
        isGameOver = false;
        isWin = false;
    }

    /**
     * Uses the held item on a tile; costs 1 energy if it works.
     *
     * @param x column
     * @param y row
     * @return null on success, or a message to show the player
     */
    public String interactTile(int x, int y) {
        return runFarmAction(() -> useTile(x, y));
    }

    private void useTile(int x, int y) throws InvalidActionException {
        if (player.getHeldItem() instanceof Tool tool) { // ถือเครื่องมือ → ใช้เครื่องมือ
            tool.use(farm, x, y, player);
            return;
        }
        FarmTile tile = farm.getTile(x, y);
        if (tile == null) {
            throw new InvalidActionException("That is outside the farm.");
        }
        tile.interact(player);                           // ไม่ใช่เครื่องมือ → ปลูก
    }

    /**
     * Feeds or collects from an animal; costs 1 energy if it works.
     *
     * @param index position in the barn
     * @return null on success, or a message to show the player
     */
    public String interactAnimal(int index) {
        return runFarmAction(() -> farm.getAnimals().get(index).interact(player));
    }

    /**
     * Loads or empties a machine; costs 1 energy if it works.
     *
     * @param index position of the machine
     * @return null on success, or a message to show the player
     */
    public String interactProcessor(int index) {
        return runFarmAction(() -> farm.getProcessors().get(index).interact(player));
    }

    /**
     * Sells one produce from the bag.
     *
     * @param type the produce
     * @return null on success, or a message to show the player
     */
    public String sell(ProduceType type) {
        return runAction(() -> market.sell(player, type));
    }

    /**
     * Buys one seed.
     *
     * @param type the crop of the seed
     * @return null on success, or a message to show the player
     */
    public String buySeed(CropType type) {
        return runAction(() -> market.buySeed(player, type));
    }

    /**
     * Buys one animal feed.
     *
     * @return null on success, or a message to show the player
     */
    public String buyFeed() {
        return runAction(() -> market.buyFeed(player));
    }

    /**
     * Buys an animal for the barn.
     *
     * @param animal the animal to buy
     * @return null on success, or a message to show the player
     */
    public String buyAnimal(Animal animal) {
        return runAction(() -> market.buyAnimal(player, farm, animal));
    }

    /**
     * Delivers a customer order.
     *
     * @param index position of the order
     * @return null on success, or a message to show the player
     */
    public String deliverOrder(int index) {
        return runAction(() -> orderBoard.deliver(index, player));
    }

    /** Updates everything overnight, starts the next day and checks for the end. */
    public void endDay() {
        if (isGameOver) {
            return;
        }
        updateOvernight();
        clock.advanceDay();
        weather.advanceDay(clock.getSeasonOfDay(clock.getDay() + 1));
        player.refillEnergy();
        checkGameEnd();
    }

    private void updateOvernight() {
        Weather lastWeather = weather.getToday();
        Season newSeason = clock.getSeasonOfDay(clock.getDay() + 1);
        ArrayList<DailyUpdatable> everything = farm.getDailyUpdatables();
        everything.add(market);
        everything.add(orderBoard);
        for (DailyUpdatable updatable : everything) {
            updatable.onNewDay(lastWeather, newSeason);
        }
    }

    private void checkGameEnd() {
        if (clock.getDay() > LAST_DAY) {
            isGameOver = true;
            isWin = player.getMoney() >= GOAL;
        }
    }

    /* A farm action costs 1 energy, and only if it worked. */
    private String runFarmAction(Action action) {
        if (isGameOver) {
            return GAME_OVER_MESSAGE;
        }
        if (player.getEnergy() <= 0) {
            return new NotEnoughEnergyException().getMessage();
        }
        try {
            action.run();                    // ทำ
            player.useEnergy();              // สำเร็จจึงหักพลัง
            return null;
        } catch (InvalidActionException e) {
            return e.getMessage();
        }
    }

    private String runAction(Action action) {
        if (isGameOver) {
            return GAME_OVER_MESSAGE;
        }
        try {
            action.run();                    // ทำ ไม่หักพลัง
            return null;
        } catch (InvalidActionException e) {
            return e.getMessage();
        }
    }

    /* An action that may be refused. */
    private interface Action {
        void run() throws InvalidActionException;
    }

    /**
     * Returns the farm.
     *
     * @return the farm
     */
    public Farm getFarm() {
        return farm;
    }

    /**
     * Returns the player.
     *
     * @return the player
     */
    public Player getPlayer() {
        return player;
    }

    /**
     * Returns the market.
     *
     * @return the market
     */
    public Market getMarket() {
        return market;
    }

    /**
     * Returns the order board.
     *
     * @return the order board
     */
    public OrderBoard getOrderBoard() {
        return orderBoard;
    }

    /**
     * Returns the clock.
     *
     * @return the clock
     */
    public GameClock getClock() {
        return clock;
    }

    /**
     * Returns the weather.
     *
     * @return the weather
     */
    public WeatherSystem getWeather() {
        return weather;
    }

    /**
     * Tells whether the last day has passed.
     *
     * @return true if the game has ended
     */
    public boolean isGameOver() {
        return isGameOver;
    }

    /**
     * Tells whether the player reached the goal.
     *
     * @return true if the game was won
     */
    public boolean isWin() {
        return isWin;
    }
}
