package hunter;

/** Hunter สายรักษา ที่ฟื้นฟู HP ให้ Hunter คนอื่น */
public interface Healer extends Hunter {
    /**
     * รักษา Hunter (อาจเป็นตัว Healer เองก็ได้)
     * <p>
     * requires: target ไม่เป็น null
     * <p>
     * effects: ถ้า HP ของ Healer และของ target มากกว่า 0 ทั้งคู่
     * HP ของ target จะเพิ่มตามปริมาณที่ขึ้นกับ INT ของ Healer (ดูที่ implementation)
     * แต่ไม่เกิน target.maxHp() มิฉะนั้นไม่เปลี่ยนแปลงอะไร
     *
     * @param target Hunter ที่จะรักษา
     * @param amount ปริมาณพื้นฐานที่จะฟื้นฟู
     * @throws IllegalArgumentException ถ้า amount ติดลบ
     */
    void heal(Hunter target, int amount);
}
