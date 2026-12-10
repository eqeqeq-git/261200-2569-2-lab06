package hunter;

import monster.Monster;
import stats.Stats;

/** {@link Fighter} ที่โจมตีด้วยความเสียหาย 2 เท่าของ STR จริง */
public class BasicFighter extends AbstractHunter implements Fighter {
    /**
     * สร้าง Fighter ที่ HP เต็มและยังไม่สวม accessory
     * <p>
     * requires: name และ baseStats ไม่เป็น null
     *
     * @param name      ชื่อFighter
     * @param baseStats ค่าสถานะที่ไม่นับ accessory
     * @param maxHp     HP สูงสุด (และ HP เริ่มต้น)
     * @throws IllegalArgumentException ถ้า maxHp เป็น 0 หรือติดลบ
     */
    public BasicFighter(String name, Stats baseStats, int maxHp) {
        super(name, baseStats, maxHp);
    }

    /**
     * effects: เมื่อโจมตี target จะรับความเสียหาย 2 เท่าของ STR จริงของ Fighter
     * (HP ไม่ต่ำกว่า 0)
     */
    @Override
    public int attack(Monster target) {
        if (isDown() || !target.isAlive()) return 0;
        int damage = effectiveStats().strength() * 2;
        int before = target.currentHp();
        target.takeDamage(damage);
        return before - target.currentHp(); // ความเสียหายจริง
    }
}
