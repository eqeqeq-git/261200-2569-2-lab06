package stats;

/**
 * {@link Stats} แบบเปลี่ยนค่าไม่ได้ เก็บค่า int สี่ค่า
 *
 * @param strength     STR
 * @param agility      AGI
 * @param vitality     VIT
 * @param intelligence INT
 */
public record BasicStats(int strength, int agility, int vitality, int intelligence) implements Stats {

    @Override
    public Stats plus(Stats other) {
        return new BasicStats(
                strength + other.strength(),
                agility + other.agility(),
                vitality + other.vitality(),
                intelligence + other.intelligence());
    }

    /**
     * อธิบายค่าสถานะเป็นข้อความ
     * <p>
     * effects: ไม่มี
     *
     * @return ข้อความรูปแบบ "STR s / AGI a / VIT v / INT i" โดยแทนด้วยสี่ค่านี้
     */
    @Override
    public String toString() {
        return "STR " + strength + " / AGI " + agility + " / VIT " + vitality + " / INT " + intelligence;
    }
}
