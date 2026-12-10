package hunter;

import stats.Stats;

/** {@link Tank} ที่ท่าป้องกันช่วยลดความเสียหายที่ได้รับครั้งถัดไป */
public class BasicTank extends AbstractHunter implements Tank {
    private boolean guarding;

    /**
     * สร้าง Tank ที่ HP เต็ม ยังไม่สวม accessory และยังไม่ตั้งท่าป้องกัน
     * <p>
     * requires: name และ baseStats ไม่เป็น null
     *
     * @param name      ชื่อ Tank
     * @param baseStats ค่าสถานะที่ไม่นับ accessory
     * @param maxHp     HP สูงสุด (และ HP เริ่มต้น)
     * @throws IllegalArgumentException ถ้า maxHp เป็น 0 หรือติดลบ
     */
    public BasicTank(String name, Stats baseStats, int maxHp) {
        super(name, baseStats, maxHp);
    }

    /**
     * effects: การเรียก {@link #takeDamage(int)} ครั้งถัดไปจะรับความเสียหายเพียง
     * (1 - {@link #guardReduction()}) ของ amount ปัดเป็นจำนวนเต็มที่ใกล้ที่สุด
     * แล้วท่าป้องกันสิ้นสุด การเรียก guard() ซ้ำขณะป้องกันอยู่ไม่เปลี่ยนแปลงอะไร
     */
    @Override
    public void guard() {
        if (!isDown()) guarding = true;
    }

    /**
     * สัดส่วนความเสียหายที่ถูกลดขณะป้องกัน
     * <p>
     * requires: VIT จริงไม่ติดลบ
     * <p>
     * effects: ไม่มี
     *
     * @return ค่าที่น้อยกว่าระหว่าง 0.75 กับ (0.2 + 0.01 คูณ VIT จริง)
     *         จึงอยู่ระหว่าง 0.2 ถึง 0.75
     */
    public double guardReduction() {
        return Math.min(0.75, 0.2 + 0.01 * effectiveStats().vitality());
    }

    /**
     * ขณะป้องกันอยู่จะรับความเสียหายเพียงบางส่วนของ amount ดู {@link #guard()}
     */
    @Override
    public void takeDamage(int amount) {
        if (amount < 0) throw new IllegalArgumentException("amount ต้องไม่ติดลบ");
        if (guarding) {
            amount = (int) Math.round(amount * (1.0 - guardReduction()));
            guarding = false; // ป้องกันได้ 1 ครั้ง
        }
        super.takeDamage(amount);
    }
}
