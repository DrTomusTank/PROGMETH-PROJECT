/* Little Sprout Farm: the chicken, which gives an egg every fed day. */
package entity.animal;

import entity.base.Animal;
import logic.enums.ProduceType;

/** An animal that gives an egg after every fed day. */
public class Chicken extends Animal {                  // ไก่ เป็น สัตว์ ชนิดหนึ่ง
    private static final int PRODUCE_INTERVAL_DAYS = 1;
    private static final int PRICE = 150;

    /** Creates a chicken that has not been fed. */
    public Chicken() {
    }

    @Override
    public int getProduceInterval() {
        return PRODUCE_INTERVAL_DAYS;                  // กินกี่วันถึงได้ของ
    }

    @Override
    public ProduceType getProduceType() {
        return ProduceType.EGG;                        // ได้อะไร
    }

    @Override
    public int getPrice() {
        return PRICE;                                  // ราคาซื้อ
    }

    @Override
    public String getImageKey() {
        return "animal_chicken";                       // ชื่อรูป
    }

    @Override
    public String getName() {
        return "Chicken";
    }

    @Override
    public String getSoundKey() {
        return "cluck";
    }
}
