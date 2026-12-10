package accessory;

import stats.Stats;

/** Accessory ที่เพิ่มหรือลด ค่าสถานะของผู้สวม */
public interface StatAccessory extends Accessory {
    /**
     * โบนัสค่าสถานะที่ accessory เพิ่มให้ผู้สวม
     * <p>
     * effects: ไม่มี
     *
     * @return โบนัสที่อย่างน้อยหนึ่งในสี่ค่าไม่เป็นศูนย์
     */
    @Override
    Stats statBonus();
}
