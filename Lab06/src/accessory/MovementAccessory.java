package accessory;

/** Accessory ที่ทำให้ผู้สวมเคลื่อนที่เร็วขึ้น */
public interface MovementAccessory extends Accessory {
    /**
     * โบนัสความเร็วเคลื่อนที่ที่ accessory เพิ่มให้ผู้สวม
     * <p>
     * effects: ไม่มี
     *
     * @return โบนัสที่มากกว่า 0
     */
    @Override
    double moveSpeedBonus();
}
