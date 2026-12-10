package accessory;

import stats.Stats;

/** {@link StatAccessory} ที่มีชื่อ ช่อง และโบนัสคงที่ */
public final class BasicStatAccessory implements StatAccessory {
    private final String name;
    private final Slot slot;
    private final Stats bonus;

    /**
     * สร้าง stat accessory
     * <p>
     * requires: name, slot และ bonus ไม่เป็น null
     * <p>
     * effects: ไม่มี นอกจากการสร้างออบเจ็กต์
     *
     * @param name  ชื่อ
     * @param slot  ช่องที่สวม
     * @param bonus ค่าสถานะที่เพิ่มให้ผู้สวม
     * @throws IllegalArgumentException ถ้าทั้งสี่ค่าของ bonus เป็น 0
     */
    public BasicStatAccessory(String name, Slot slot, Stats bonus) {
        if (bonus.strength() == 0 && bonus.agility() == 0
                && bonus.vitality() == 0 && bonus.intelligence() == 0) {
            throw new IllegalArgumentException("StatAccessory ต้องเพิ่มค่าสถานะอย่างน้อยหนึ่งค่า");
        }
        this.name = name;
        this.slot = slot;
        this.bonus = bonus;
    }

    @Override public String name() { return name; }
    @Override public Slot slot() { return slot; }
    @Override public Stats statBonus() { return bonus; }
}
