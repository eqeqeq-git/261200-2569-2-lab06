package accessory;

/** {@link MovementAccessory} ที่มีชื่อ ช่อง และโบนัสความเร็วคงที่ */
public final class BasicMovementAccessory implements MovementAccessory {
    private final String name;
    private final Slot slot;
    private final double speedBonus;

    /**
     * สร้าง movement accessory
     * <p>
     * requires: name และ slot ไม่เป็น null และ speedBonus ไม่เป็น NaN
     * <p>
     * effects: ไม่มี นอกจากการสร้างออบเจ็กต์
     *
     * @param name       ชื่อ
     * @param slot       ช่องที่สวม
     * @param speedBonus ความเร็วที่เพิ่มให้ผู้สวม
     * @throws IllegalArgumentException ถ้า speedBonus เป็น 0 หรือติดลบ
     */
    public BasicMovementAccessory(String name, Slot slot, double speedBonus) {
        if (speedBonus <= 0) {
            throw new IllegalArgumentException("MovementAccessory ต้องมี moveSpeedBonus > 0");
        }
        this.name = name;
        this.slot = slot;
        this.speedBonus = speedBonus;
    }

    @Override public String name() { return name; }
    @Override public Slot slot() { return slot; }
    @Override public double moveSpeedBonus() { return speedBonus; }
}
