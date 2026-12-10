package hunter;

import accessory.Accessory;
import accessory.Slot;
import stats.Stats;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * พฤติกรรมร่วมของ Hunter ทุกสาย ได้แก่ ชื่อ ค่าสถานะ HP และ accessory
 */
public abstract class AbstractHunter implements Hunter {
    private final String name;
    private final Stats baseStats;
    private final int maxHp;
    private int currentHp;
    private final Map<Slot, Accessory> slots = new EnumMap<>(Slot.class);

    /**
     * สร้าง Hunter ที่ HP เต็มและยังไม่สวม accessory
     * <p>
     * requires: name และ baseStats ไม่เป็น null
     *
     * @param name      ชื่อ Hunter
     * @param baseStats ค่าสถานะที่ไม่นับ accessory
     * @param maxHp     HP สูงสุด (และ HP เริ่มต้น)
     * @throws IllegalArgumentException ถ้า maxHp เป็น 0 หรือติดลบ
     */
    protected AbstractHunter(String name, Stats baseStats, int maxHp) {
        if (maxHp <= 0) throw new IllegalArgumentException("maxHp ต้องมากกว่า 0");
        this.name = name;
        this.baseStats = baseStats;
        this.maxHp = maxHp;
        this.currentHp = maxHp;
    }

    @Override public String name() { return name; }
    @Override public Stats baseStats() { return baseStats; }
    @Override public int currentHp() { return currentHp; }
    @Override public int maxHp() { return maxHp; }

    /**
     * ตรวจว่า Hunter ล้มหรือไม่
     *
     * @return true ก็ต่อเมื่อ {@link #currentHp()} เป็น 0
     */
    protected boolean isDown() { return currentHp == 0; }

    @Override
    public void takeDamage(int amount) {
        if (amount < 0) throw new IllegalArgumentException("amount ต้องไม่ติดลบ");
        currentHp = Math.max(0, currentHp - amount);
    }

    @Override
    public void restoreHp(int amount) {
        if (amount < 0) throw new IllegalArgumentException("amount ต้องไม่ติดลบ");
        if (isDown()) return; // ผู้ที่ล้มแล้วฟื้นฟูด้วย heal ไม่ได้
        currentHp = Math.min(maxHp, currentHp + amount);
    }

    @Override
    public List<Accessory> equipped() {
        return Collections.unmodifiableList(new ArrayList<>(slots.values()));
    }

    @Override
    public boolean equip(Accessory a) {
        if (a == null || slots.containsKey(a.slot())) {
            return false; // ช่องไม่ว่าง
        }
        slots.put(a.slot(), a);
        return true;
    }

    @Override
    public void unequip(Accessory a) {
        if (a != null && slots.get(a.slot()) == a) {
            slots.remove(a.slot());
        }
    }
}
