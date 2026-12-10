package hunter;

import monster.Monster;
import stats.Stats;

/** {@link Mage} ที่ยิงเวทครั้งละ 10 MP และทำความเสียหาย 3 เท่าของ INT จริง */
public class BasicMage extends AbstractHunter implements Mage {
    /** MP ที่ใช้ต่อการยิงเวทหนึ่งครั้ง */
    public static final int BLAST_COST = 10;
    private int currentMp;

    /**
     * สร้าง Mage ที่ HP เต็มและยังไม่สวม accessory
     * <p>
     * requires: name และ baseStats ไม่เป็น null และ mp ไม่ติดลบ
     *
     * @param name      ชื่อ Mage
     * @param baseStats ค่าสถานะที่ไม่นับ accessory
     * @param maxHp     HP สูงสุด (และ HP เริ่มต้น)
     * @param mp        MP เริ่มต้น
     * @throws IllegalArgumentException ถ้า maxHp เป็น 0 หรือติดลบ
     */
    public BasicMage(String name, Stats baseStats, int maxHp, int mp) {
        super(name, baseStats, maxHp);
        this.currentMp = mp;
    }

    @Override public int currentMp() { return currentMp; }

    /**
     * effects: เมื่อร่ายเวทสำเร็จ MP ลดลง {@link #BLAST_COST} และ target รับความเสียหาย
     * 3 เท่าของ INT จริงของ Mage (HP ไม่ต่ำกว่า 0) โดย Mage ต้องมี MP อย่างน้อย
     * {@link #BLAST_COST}
     */
    @Override
    public boolean castBlast(Monster target) {
        if (isDown() || !target.isAlive() || currentMp < BLAST_COST) return false;
        currentMp -= BLAST_COST;
        target.takeDamage(effectiveStats().intelligence() * 3);
        return true;
    }
}
