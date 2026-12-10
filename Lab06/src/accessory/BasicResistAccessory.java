package accessory;

import monster.Element;
import java.util.EnumMap;
import java.util.Map;

/** {@link ResistAccessory} ที่มีชื่อ ช่อง และค่าต้านทานของแต่ละธาตุคงที่ */
public final class BasicResistAccessory implements ResistAccessory {
    private final String name;
    private final Slot slot;
    private final Map<Element, Double> resist = new EnumMap<>(Element.class);

    /**
     * สร้าง resist accessory ธาตุที่ไม่อยู่ใน resist จะไม่ถูกต้าน
     * <p>
     * requires: name, slot และ resist ไม่เป็น null และไม่มีค่าใดใน resist เป็น NaN
     * <p>
     * effects: ไม่มี นอกจากการสร้างออบเจ็กต์ การแก้ map ที่ส่งเข้ามาในภายหลัง
     * ไม่กระทบ accessory ชิ้นนี้
     *
     * @param name   ชื่อ
     * @param slot   ช่องที่สวม
     * @param resist ค่าต้านทานของแต่ละธาตุที่ป้องกันได้
     * @throws IllegalArgumentException ถ้าค่าใดใน resist ต่ำกว่า 0.0 หรือสูงกว่า 1.0
     */
    public BasicResistAccessory(String name, Slot slot, Map<Element, Double> resist) {
        for (double v : resist.values()) {
            if (v < 0.0 || v > 1.0) {
                throw new IllegalArgumentException("resistance ต้องอยู่ระหว่าง 0.0 ถึง 1.0");
            }
        }
        this.name = name;
        this.slot = slot;
        this.resist.putAll(resist);
    }

    @Override public String name() { return name; }
    @Override public Slot slot() { return slot; }

    /**
     * @return ค่าที่ให้ไว้สำหรับ e ตอนสร้าง หรือ 0.0 ถ้าไม่ได้ให้ค่าของ e ไว้
     */
    @Override public double resistance(Element e) { return resist.getOrDefault(e, 0.0); }
}
