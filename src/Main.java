import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== Character Manager v0.1 — Demo AP3 ===");
        System.out.println();

        // 1. Tiga Karakter Utama
        Character char1 = new Character("Arthur", CharacterType.WARRIOR, 1);
        Character char2 = new Character("Merlin", CharacterType.MAGE, 5);
        Character char3 = new Character("Robin", CharacterType.ARCHER, 3);

        System.out.println("--- Daftar 3 Karakter Awal ---");
        System.out.println(char1);
        System.out.println(char2);
        System.out.println(char3);
        System.out.println();

        // 2. Demo Level Up
        System.out.println("--- Demo Level Up Arthur ---");
        System.out.println("Sebelum: " + char1);
        char1.setLevel(2);
        System.out.println("Sesudah: " + char1);
        System.out.println();

        // 3. Demo Fitur Mana
        System.out.println("--- Demo Fitur Mana ---");

        Character hero = new Character(
            "Lancelot", CharacterType.WARRIOR, 3
        );

        
        hero.setMana(100);

        System.out.println("Detail Karakter: " + hero);
        System.out.println("Nilai Mana: " + hero.getMana());
        System.out.println();

        // 4. Demo Validasi Mana
        System.out.println("--- Demo Validasi Mana ---");

        try {
            hero.setMana(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Validasi berhasil: " + e.getMessage());
        }

        System.out.println();

        // 5. Demo isAlive()
        System.out.println("--- Demo isAlive ---");

        System.out.println(
            "Apakah " + hero.getName() +
            " masih hidup? " + hero.isAlive()
        );
    }
}