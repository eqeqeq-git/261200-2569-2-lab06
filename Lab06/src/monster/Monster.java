package monster;

import accessory.Accessory;
import accessory.ResistAccessory;
import hunter.Hunter;

/** Monster หนึ่งธาตุที่ต่อสู้กับ Hunter มี HP และยังมีชีวิตตราบที่ HP มากกว่า 0 */
public class Monster {
    private final String name;
    private final int maxHp;
    private final Element element;
    private final int attackPower;
    private int currentHp;

    /**
     * สร้าง Monster ที่ HP เต็ม
     * <p>
     * requires: name และ element ไม่เป็น null และ attackPower ไม่ติดลบ
     *
     * @param name        ชื่อ Monster
     * @param maxHp       HP สูงสุด (และ HP เริ่มต้น)
     * @param element     ธาตุของ Monster
     * @param attackPower ความเสียหายต่อการโจมตีหนึ่งครั้งก่อนหักค่าต้านธาตุ
     * @throws IllegalArgumentException ถ้า maxHp เป็น 0 หรือติดลบ
     */
    public Monster(String name, int maxHp, Element element, int attackPower) {
        if (maxHp <= 0) throw new IllegalArgumentException("maxHp ต้องมากกว่า 0");
        this.name = name;
        this.maxHp = maxHp;
        this.element = element;
        this.attackPower = attackPower;
        this.currentHp = maxHp;
    }

    /**
     * ชื่อของ Monster
     *
     * @return ชื่อ
     */
    public String name() { return name; }

    /**
     * HP สูงสุดของ Monster
     *
     * @return HP สูงสุด มากกว่า 0
     */
    public int maxHp() { return maxHp; }

    /**
     * ธาตุของ Monster
     *
     * @return ธาตุ
     */
    public Element element() { return element; }

    /**
     * HP ปัจจุบันของ Monster
     *
     * @return HP ที่ 0 &lt;= HP &lt;= {@link #maxHp()}
     */
    public int currentHp() { return currentHp; }

    /**
     * ตรวจว่า Monster ยังมีชีวิตอยู่หรือไม่
     *
     * @return true ก็ต่อเมื่อ {@link #currentHp()} มากกว่า 0
     */
    public boolean isAlive() { return currentHp > 0; }

    /**
     * รับความเสียหาย
     * <p>
     * effects: ลด {@link #currentHp()} ลง amount แต่ไม่ต่ำกว่า 0
     *
     * @param amount ความเสียหายที่ได้รับ
     * @throws IllegalArgumentException ถ้า amount ติดลบ
     */
    public void takeDamage(int amount) {
        if (amount < 0) throw new IllegalArgumentException("amount ต้องไม่ติดลบ");
        currentHp = Math.max(0, currentHp - amount);
    }

    /**
     * โจมตี Hunter
     * <p>
     * requires: target ไม่เป็น null
     * <p>
     * effects: ถ้า Monster ยังมีชีวิต จะเรียก target.takeDamage(d) หนึ่งครั้ง
     * โดย d คือ attackPower คูณ (1 - r) ปัดเป็นจำนวนเต็มที่ใกล้ที่สุด
     * และ r คือค่าต้านธาตุของ Monster ที่สูงที่สุดในบรรดา ResistAccessory
     * ที่ target สวมอยู่ (0.0 ถ้าไม่ได้สวม) ถ้า Monster ไม่มีชีวิตจะไม่ทำอะไร
     *
     * @param target Hunter ที่จะโจมตี
     */
    public void attack(Hunter target) {
        if (!isAlive()) return;
        double resist = 0.0;
        for (Accessory a : target.equipped()) {
            if (a instanceof ResistAccessory r) {
                resist = Math.max(resist, r.resistance(element));
            }
        }
        target.takeDamage((int) Math.round(attackPower * (1.0 - resist)));
    }
}
