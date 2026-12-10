package hunter;

import accessory.Accessory;
import stats.Stats;
import java.util.List;

/**
 * Hunter: มีชื่อ ค่าสถานะ พลังชีวิต (HP) และสวม accessory ได้ช่องละหนึ่งชิ้น
 * Hunter ที่ HP เป็น 0 เรียกว่า "ล้ม" (down) และ subtype อาจไม่ยอมให้ทำการกระทำขณะล้ม
 */
public interface Hunter {
    /**
     * ชื่อของ Hunter
     *
     * @return ชื่อ
     */
    String name();

    /**
     * ค่าสถานะของ Hunter เมื่อไม่นับ accessory ใด ๆ
     *
     * @return ค่าสถานะพื้นฐาน ไม่เป็น null และได้ค่าเดิมทุกครั้งที่เรียก
     */
    Stats baseStats();

    /**
     * HP ปัจจุบัน
     *
     * @return HP ที่ 0 &lt;= HP &lt;= {@link #maxHp()}
     */
    int currentHp();

    /**
     * HP สูงสุดที่ Hunter มีได้
     *
     * @return HP สูงสุด มากกว่า 0 และได้ค่าเดิมทุกครั้งที่เรียก
     */
    int maxHp();

    /**
     * รับความเสียหาย
     * <p>
     * effects: ลด {@link #currentHp()} ลง amount แต่ไม่ต่ำกว่า 0
     * subtype อาจลดน้อยกว่า amount ได้ (ดู {@link Tank#guard()})
     *
     * @param amount ความเสียหายที่ได้รับ
     * @throws IllegalArgumentException ถ้า amount ติดลบ
     */
    void takeDamage(int amount);

    /**
     * ฟื้นฟู HP โดยตรง
     * <p>
     * effects: ถ้า {@link #currentHp()} มากกว่า 0 จะเพิ่มขึ้น amount แต่ไม่เกิน
     * {@link #maxHp()} ถ้าเป็น 0 (ล้ม) จะไม่เปลี่ยนแปลงอะไร
     *
     * @param amount HP ที่ฟื้นฟู
     * @throws IllegalArgumentException ถ้า amount ติดลบ
     */
    void restoreHp(int amount);

    /**
     * รายการ accessory ที่สวมอยู่ในขณะนี้
     * <p>
     * effects: ไม่มี
     *
     * @return รายการแบบอ่านอย่างเดียว (snapshot) ที่มี accessory ได้ไม่เกินหนึ่งชิ้นต่อช่อง
     *         ไม่กำหนดลำดับ และจะไม่เปลี่ยนเมื่อ Hunter สวมหรือถอดของในภายหลัง
     */
    List<Accessory> equipped();

    /**
     * สวม accessory
     * <p>
     * effects: ถ้าผลลัพธ์เป็น true แล้ว a จะอยู่ใน {@link #equipped()}
     * ถ้าเป็น false จะไม่เปลี่ยนแปลงอะไร
     *
     * @param a accessory ที่จะสวม
     * @return true ก็ต่อเมื่อ a ไม่เป็น null และช่องของ a ยังว่าง (สวมสำเร็จ)
     *         มิฉะนั้นเป็น false
     */
    boolean equip(Accessory a);

    /**
     * ถอด accessory
     * <p>
     * effects: ถ้า a (ออบเจ็กต์เดียวกัน) กำลังสวมอยู่ จะไม่อยู่ใน {@link #equipped()} อีก
     * มิฉะนั้น (รวมถึง a เป็น null) ไม่เปลี่ยนแปลงอะไร
     *
     * @param a accessory ที่จะถอด
     */
    void unequip(Accessory a);

    /**
     * ค่าสถานะจริงของ Hunter เมื่อนับ accessory
     * <p>
     * effects: ไม่มี
     *
     * @return {@link #baseStats()} บวกโบนัสค่าสถานะของ accessory ทุกชิ้นใน {@link #equipped()}
     */
    default Stats effectiveStats() {
        Stats s = baseStats();
        for (Accessory a : equipped()) {
            s = s.plus(a.statBonus());
        }
        return s;
    }

    /**
     * ความเร็วเคลื่อนที่ของ Hunter
     * <p>
     * effects: ไม่มี
     *
     * @return 0.1 คูณ AGI ของ {@link #effectiveStats()} บวกโบนัสความเร็วของ
     *         accessory ทุกชิ้นใน {@link #equipped()}
     */
    default double moveSpeed() {
        double bonus = 0;
        for (Accessory a : equipped()) {
            bonus += a.moveSpeedBonus();
        }
        return effectiveStats().agility() * 0.1 + bonus;
    }
}
