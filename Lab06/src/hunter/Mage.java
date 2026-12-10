package hunter;

import monster.Monster;

/** Hunter สายเวทมนตร์ ที่ใช้พลังเวท (MP) ในการร่าย */
public interface Mage extends Hunter {
    /**
     * MP ปัจจุบัน
     *
     * @return MP ตั้งแต่ 0 ขึ้นไป
     */
    int currentMp();

    /**
     * ยิงเวท (blast) ใส่ Monster
     * <p>
     * requires: target ไม่เป็น null และ INT จริงไม่ติดลบ
     * <p>
     * effects: ถ้าผลลัพธ์เป็น true MP จะลดลงตามค่าร่ายของเวท และ target จะรับ
     * ความเสียหายตามที่ implementation กำหนด โดย HP ไม่ต่ำกว่า 0
     * ถ้าเป็น false จะไม่เปลี่ยนแปลงอะไร
     *
     * @param target Monster ที่จะยิงเวทใส่
     * @return true ก็ต่อเมื่อ HP ของเมจมากกว่า 0, target ยังมีชีวิต และ MP พอ
     *         จึงร่ายเวทได้
     */
    boolean castBlast(Monster target);
}
