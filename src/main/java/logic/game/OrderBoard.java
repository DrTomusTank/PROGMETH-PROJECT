/* Little Sprout Farm: the three open orders, refilled every night. */
package logic.game;

import entity.base.DailyUpdatable;
import logic.enums.CropType;
import logic.enums.ProduceType;
import logic.enums.Season;
import logic.enums.Weather;
import logic.exception.InvalidActionException;
import logic.player.Player;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Random;

/** The open orders, refilled every night. */
public class OrderBoard implements DailyUpdatable {
    /** Number of open orders. */
    public static final int MAX_ORDERS = 3;            // ค้างได้ 3 ใบ
    private static final int MIN_KINDS = 1;
    private static final int MAX_KINDS = 2;            // ใบละไม่เกิน 2 ชนิด
    private static final int MIN_AMOUNT = 1;
    private static final int MAX_AMOUNT = 3;           // ชนิดละ 1–3 ชิ้น
    private static final int MIN_DAYS = 3;             // มีเวลา 3–6 วัน
    private static final int MAX_DAYS = 6;
    private static final double REWARD_BONUS = 1.5;    // จ่ายแพงกว่าราคาฐาน

    private final List<Order> orders = new ArrayList<>();
    private final Random random;

    /**
     * Creates a full board for spring.
     *
     * @param random source of new orders
     */
    public OrderBoard(Random random) {
        this.random = random;
        refill(Season.SPRING);                         // เปิดเกมมาก็มีครบ 3 ใบ
    }

    /**
     * Returns a read-only list of the orders.
     *
     * @return a read-only list of the orders
     */
    public List<Order> getOrders() {
        return Collections.unmodifiableList(orders);
    }

    /**
     * Delivers one order and removes it.
     *
     * @param index position of the order
     * @param player the player doing the action
     * @throws InvalidActionException if the order is gone or items are missing
     */
    public void deliver(int index, Player player) throws InvalidActionException {
        if ((index < 0) || (index >= orders.size())) {
            throw new InvalidActionException("That order is gone.");
        }
        orders.get(index).fulfill(player);             // ของไม่ครบ error ตรงนี้
        orders.remove(index);                          // สำเร็จจึงถึงบรรทัดนี้
    }

    @Override
    public void onNewDay(Weather lastWeather, Season newSeason) {
        for (Order order : orders) {
            order.countDown();                         // ① ลดวันทุกใบ
        }
        orders.removeIf(Order::isExpired);             // ② ลบใบที่หมดเวลา
        refill(newSeason);                             // ③ เติมให้ครบ
    }

    /* What can be produced in a season: its crops, flour if wheat grows, and animal goods. */
    private static List<ProduceType> findAvailableTypes(Season season) {
        List<ProduceType> types = new ArrayList<>();
        for (CropType crop : CropType.values()) {
            if (crop.canGrowIn(season)) {
                types.add(crop.getProduce());          // พืชที่ปลูกได้ฤดูนี้
            }
        }
        if (CropType.WHEAT.canGrowIn(season)) {
            types.add(ProduceType.FLOUR);              // แป้งต้องมีข้าวสาลี
        }
        types.addAll(List.of(ProduceType.EGG, ProduceType.MILK, ProduceType.WOOL,
                ProduceType.CHEESE, ProduceType.CLOTH));   // ของจากสัตว์ ได้ทุกฤดู
        return types;
    }

    private void refill(Season season) {
        while (orders.size() < MAX_ORDERS) {           // ยังไม่ครบ 3 ก็สร้างเพิ่ม
            orders.add(createOrder(findAvailableTypes(season)));
        }
    }

    private Order createOrder(List<ProduceType> types) {
        EnumMap<ProduceType, Integer> required = new EnumMap<>(ProduceType.class);
        int kinds = rollBetween(MIN_KINDS, MAX_KINDS);     // 1 หรือ 2 ชนิด
        for (int i = 0; i < kinds; i++) {
            ProduceType type = types.get(random.nextInt(types.size()));
            required.put(type, rollBetween(MIN_AMOUNT, MAX_AMOUNT));
        }
        int value = required.entrySet().stream()       // มูลค่า = ราคาฐาน × จำนวน รวมกัน
                .mapToInt(entry -> entry.getKey().getBasePrice() * entry.getValue())
                .sum();
        int days = rollBetween(MIN_DAYS, MAX_DAYS);
        return new Order(required, (int) Math.round(value * REWARD_BONUS), days);
    }

    private int rollBetween(int min, int max) {
        return min + random.nextInt((max - min) + 1);        // รวมทั้งสองปลาย
    }
}
