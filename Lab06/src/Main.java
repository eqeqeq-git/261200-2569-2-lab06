import accessory.*;
import hunter.*;
import monster.*;
import stats.*;

import java.util.Map;

/** โปรแกรมสาธิตการทำงานของคลาส hunter, accessory และ monster */
public class Main {
    /**
     * ลองสาธิต สวม accessory แล้วให้ Hunter สี่คนสู้กับ Ice Bear
     * <p>
     * effects: พิมพ์ขั้นตอนและผลลัพธ์ทางหน้าจอ ไม่อ่านข้อมูลนำเข้า
     *
     * @param args ไม่ใช้
     */
    public static void main(String[] args) {
        // ---- Hunters ----
        BasicFighter haein = new BasicFighter("Cha Hae-In", Stats.of(30, 25, 15, 5), 200);
        BasicMage jinwoo   = new BasicMage("Sung Jin-woo", Stats.of(10, 20, 10, 35), 150, 50);
        BasicTank yoonho   = new BasicTank("Baek Yoon-ho", Stats.of(20, 10, 40, 5), 300);
        BasicHealer soohyun = new BasicHealer("Yoo Soo-hyun", Stats.of(5, 10, 10, 30), 120);

        // ---- Accessories ----
        Accessory gauntlets = new BasicStatAccessory("Hunter's Gauntlets", Slot.HAND, Stats.of(10, 0, 0, 0));
        Accessory boots = new BasicMovementAccessory("Shadow Step Boots", Slot.FEET, 1.5);
        Accessory amulet = new BasicResistAccessory("Frost Ward Amulet", Slot.NECK, Map.of(Element.ICE, 0.5));
        Accessory gauntlets2 = new BasicStatAccessory("Knight's Gloves", Slot.HAND, Stats.of(5, 0, 0, 0));

        System.out.println("== Equip ==");
        System.out.println("equip gauntlets : " + haein.equip(gauntlets));
        System.out.println("equip boots     : " + haein.equip(boots));
        System.out.println("equip 2nd HAND  : " + haein.equip(gauntlets2) + " (ช่องไม่ว่าง)");
        System.out.println("base stats      : " + haein.baseStats());
        System.out.println("effective stats : " + haein.effectiveStats());
        System.out.println("moveSpeed       : " + haein.moveSpeed());
        haein.unequip(boots);
        System.out.println("after unequip   : " + haein.moveSpeed());
        haein.equip(boots);

        yoonho.equip(amulet);

        // ---- Battle ----
        Monster bear = new Monster("Ice Bear", 300, Element.ICE, 40);
        System.out.println("\n== Battle vs " + bear.name() + " (HP " + bear.currentHp() + ") ==");

        System.out.println("Hae-In attack   : " + haein.attack(bear) + " dmg, monster HP " + bear.currentHp());
        System.out.println("Jin-woo blast   : " + jinwoo.castBlast(bear)
                + ", MP " + jinwoo.currentMp() + ", monster HP " + bear.currentHp());

        yoonho.guard();
        bear.attack(yoonho); // ต้านน้ำแข็ง 50% + guard
        System.out.println("Yoon-ho HP      : " + yoonho.currentHp() + "/" + yoonho.maxHp());

        bear.attack(haein); // ไม่มี resist
        System.out.println("Hae-In HP       : " + haein.currentHp() + "/" + haein.maxHp());
        soohyun.heal(haein, 30);
        System.out.println("after heal      : " + haein.currentHp() + "/" + haein.maxHp());
        soohyun.heal(haein, 999);
        System.out.println("overheal capped : " + haein.currentHp() + "/" + haein.maxHp());

        while (bear.isAlive()) {
            haein.attack(bear);
        }
        System.out.println("monster alive?  : " + bear.isAlive() + ", HP " + bear.currentHp());

        // ---- MP ไม่พอ ----
        BasicMage low = new BasicMage("Low MP", Stats.of(0, 0, 0, 10), 50, 5);
        Monster dummy = new Monster("Dummy", 50, Element.FIRE, 1);
        System.out.println("\nlow-MP blast    : " + low.castBlast(dummy) + " (MP " + low.currentMp() + ")");

        // ---- Polymorphism ----
        Hunter h = haein;
        if (h instanceof Fighter f) {
            System.out.println("Hunter ref is a Fighter -> " + f.name());
        }
    }
}
