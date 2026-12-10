package accessory;

import monster.Element;

/** Accessory ที่ลดความเสียหายจาก Monster ธาตุต่าง ๆ */
public interface ResistAccessory extends Accessory {
    /**
     * สัดส่วนความเสียหายของธาตุที่กำหนดที่ accessory ชิ้นนี้ลดให้
     * <p>
     * effects: ไม่มี
     *
     * @param e ธาตุ ต้องไม่เป็น null
     * @return ค่า r ที่ 0.0 &lt;= r &lt;= 1.0 คือสัดส่วนความเสียหายที่ถูกลด
     *         0.0 คือไม่ป้องกันเลย 1.0 คือไม่รับความเสียหายธาตุนั้นเลย
     */
    double resistance(Element e);
}
