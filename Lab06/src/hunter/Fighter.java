package hunter;

import monster.Monster;

/** Hunter สายต่อสู้ด้วยการโจมตีทางกายภาพ */
public interface Fighter extends Hunter {
    /**
     * โจมตี Monster ด้วยพลังทางกายภาพ
     * <p>
     * requires: target ไม่เป็น null และ STR จริงไม่ติดลบ
     * <p>
     * effects: ถ้า HP ของ Fighter มากกว่า 0 และ target ยังมีชีวิต
     * target จะรับความเสียหายตามที่ implementation กำหนด โดย HP ไม่ต่ำกว่า 0
     * มิฉะนั้นไม่เปลี่ยนแปลงอะไร
     *
     * @param target Monster ที่จะโจมตี
     * @return HP ที่ target เสียไปจริง เป็น 0 ถ้าไม่ได้โจมตี
     */
    int attack(Monster target);
}
