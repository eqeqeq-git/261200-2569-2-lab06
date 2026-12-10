package stats;

/**
 * ค่าสถานะสี่ค่า ได้แก่ พลังโจมตี (STR), ความคล่องตัว (AGI), ความทนทาน (VIT)
 * และพลังเวท (INT) ทุก implementation ต้องเปลี่ยนค่าไม่ได้ (immutable)
 */
public interface Stats {
    /** Stats ที่ทั้งสี่ค่าเป็น 0 */
    Stats ZERO = new BasicStats(0, 0, 0, 0);

    /**
     * พลังโจมตีทางกายภาพ (STR) ใช้กับการโจมตีของ Fighter
     *
     * @return ค่า STR
     */
    int strength();

    /**
     * ความคล่องตัว (AGI) ใช้คำนวณความเร็วเคลื่อนที่
     *
     * @return ค่า AGI
     */
    int agility();

    /**
     * ความทนทาน (VIT) ใช้กับการป้องกันของ Tank
     *
     * @return ค่า VIT
     */
    int vitality();

    /**
     * พลังเวท (INT) ใช้กับเวทของ Mage และปริมาณฟื้นฟูของ Healer
     *
     * @return ค่า INT
     */
    int intelligence();

    /**
     * รวมค่าสถานะสองชุดเข้าด้วยกัน
     * <p>
     * requires: ผลรวมของค่าแต่ละคู่ไม่ทำให้ int ล้น
     * <p>
     * effects: ไม่มี ทั้ง this และ other ไม่ถูกแก้ไข
     *
     * @param other สถานะที่จะบวก ต้องไม่เป็น null
     * @return Stats ใหม่ที่ STR, AGI, VIT และ INT เป็นผลรวมของค่าที่ตรงกันของ this และ other
     */
    Stats plus(Stats other);

    /**
     * สร้าง Stats จากค่าที่กำหนด
     *
     * @param str   พลังโจมตี
     * @param agi   ความคล่องตัว
     * @param vit   ความทนทาน
     * @param intel พลังเวท
     * @return Stats ที่มีสี่ค่านี้พอดี
     */
    static Stats of(int str, int agi, int vit, int intel) {
        return new BasicStats(str, agi, vit, intel);
    }
}
