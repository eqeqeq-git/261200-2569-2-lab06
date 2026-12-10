package accessory;

import stats.Stats;

/**
 * ไอเท็มที่ Hunter สวมใน Slot เดียวพอดี
 * accessory ทุกชิ้นอาจให้โบนัสค่าสถานะและโบนัสความเร็ว
 * ซึ่งโดยปกติ (default) คือไม่ให้โบนัส
 */
public interface Accessory {
    /**
     * ชื่อของ accessory
     *
     * @return ชื่อ ไม่เป็น null
     */
    String name();

    /**
     * ช่องที่ต้องสวม accessory ชิ้นนี้
     *
     * @return ช่อง ไม่เป็น null
     */
    Slot slot();

    /**
     * โบนัสค่าสถานะที่ accessory เพิ่มให้ผู้สวม
     *<p>
     * effects: ไม่มี
     *
     * @return โบนัส ค่าเริ่มต้นคือ {@link Stats#ZERO}
     */
    default Stats statBonus() {
        return Stats.ZERO;
    }

    /**
     * โบนัสความเร็วเคลื่อนที่ที่ accessory เพิ่มให้ผู้สวม
     *<p>
     * effects: ไม่มี
     *
     * @return โบนัส ค่าเริ่มต้นคือ 0.0
     */
    default double moveSpeedBonus() {
        return 0.0;
    }
}
