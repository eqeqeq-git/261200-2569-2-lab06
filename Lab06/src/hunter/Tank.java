package hunter;

/** Hunter สายป้องกันตัวเองด้วยการตั้งท่าป้องกัน (guard) */
public interface Tank extends Hunter {
    /**
     * ตั้งท่าป้องกัน
     * <p>
     * effects: ถ้า HP ของ Tank มากกว่า 0 การเรียก {@link #takeDamage(int)} ครั้งถัดไป
     * จะลด HP น้อยกว่าปกติ ตามที่ implementation กำหนด แล้วท่าป้องกันก็สิ้นสุด
     * ถ้า HP เป็น 0 จะไม่เปลี่ยนแปลงอะไร
     */
    void guard();
}
