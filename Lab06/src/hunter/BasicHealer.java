package hunter;

import stats.Stats;

/** {@link Healer} ที่ปริมาณรักษาเพิ่มขึ้น 1% ต่อ INT จริงหนึ่งแต้ม */
public class BasicHealer extends AbstractHunter implements Healer {
    /**
     * สร้างHealer ที่ HP เต็มและยังไม่สวม accessory
     * <p>
     * requires: name และ baseStats ไม่เป็น null
     *
     * @param name      ชื่อ Healer
     * @param baseStats ค่าสถานะที่ไม่นับ accessory
     * @param maxHp     HP สูงสุด (และ HP เริ่มต้น)
     * @throws IllegalArgumentException ถ้า maxHp เป็น 0 หรือติดลบ
     */
    public BasicHealer(String name, Stats baseStats, int maxHp) {
        super(name, baseStats, maxHp);
    }

    /**
     * requires: INT จริงไม่ติดลบ และ amount คูณ (100 + INT จริง) ไม่ทำให้ int ล้น
     * <p>
     * effects: เมื่อรักษา HP ของ target เพิ่มขึ้น amount คูณ (100 + INT จริง)
     * หารด้วย 100 ปัดลง แต่ไม่เกิน target.maxHp()
     */
    @Override
    public void heal(Hunter target, int amount) {
        if (amount < 0) throw new IllegalArgumentException("amount ต้องไม่ติดลบ");
        if (isDown() || target.currentHp() == 0) return;
        // INT ยิ่งสูง ยิ่งฟื้นฟูได้มาก: +1% ต่อ INT 1 แต้ม
        int boosted = amount * (100 + effectiveStats().intelligence()) / 100;
        target.restoreHp(boosted); // restoreHp ไม่ให้เกิน maxHp()
    }
}
