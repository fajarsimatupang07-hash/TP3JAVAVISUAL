
package com.unpri.charactermanager.model;

public class Character {

    private String name;
    private CharacterType type;
    private int level;
    private int hitPoints;
    private int attackPower;
    private int defense;
    private int mana;

    // Constructor 2 parameter
    public Character(String name, CharacterType type) {
        this(name, type, 1, 100, 20, 10);
    }

    // Constructor 3 parameter
    public Character(String name, CharacterType type, int level) {
        this(name, type, level, 100, 20, 10);
    }

    // Constructor 5 parameter
    public Character(String name, CharacterType type,
                     int level, int hitPoints, int attackPower) {
        this(name, type, level, hitPoints, attackPower, 10);
    }

    // Constructor 6 parameter
    public Character(String name, CharacterType type,
                     int level, int hitPoints,
                     int attackPower, int defense) {

        validateCharacter(name, type, level);

        this.name = name;
        this.type = type;
        this.level = level;
        this.hitPoints = hitPoints;
        this.attackPower = attackPower;
        this.defense = defense;
        this.mana = 0;
    }

    // VALIDASI MODEL
    private void validateCharacter(
            String name, CharacterType type, int level) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Nama karakter tidak boleh kosong!"
            );
        }

        if (type == null) {
            throw new IllegalArgumentException(
                    "Role karakter harus dipilih!"
            );
        }

        if (level < 1 || level > 99) {
            throw new IllegalArgumentException(
                    "Level harus berada antara 1 sampai 99!"
            );
        }

        if (type == CharacterType.MAGE && level > 60) {
            throw new IllegalArgumentException(
                    "Karakter MAGE tidak boleh memiliki level di atas 60!"
            );
        }
    }

    // GETTER DAN SETTER
    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Nama karakter tidak boleh kosong!"
            );
        }
        this.name = name;
    }

    public CharacterType getType() {
        return type;
    }

    public void setType(CharacterType type) {
        if (type == null) {
            throw new IllegalArgumentException(
                    "Role tidak boleh kosong!"
            );
        }

        if (type == CharacterType.MAGE && level > 60) {
            throw new IllegalArgumentException(
                    "Mage tidak boleh memiliki level di atas 60!"
            );
        }

        this.type = type;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        if (level < 1 || level > 99) {
            throw new IllegalArgumentException(
                    "Level harus antara 1 sampai 99!"
            );
        }

        if (type == CharacterType.MAGE && level > 60) {
            throw new IllegalArgumentException(
                    "Mage tidak boleh memiliki level di atas 60!"
            );
        }

        this.level = level;
    }

    public int getHitPoints() {
        return hitPoints;
    }

    public void setHitPoints(int hitPoints) {
        this.hitPoints = hitPoints;
    }

    public int getAttackPower() {
        return attackPower;
    }

    public int getAttack() {
        return attackPower;
    }

    public void setAttackPower(int attackPower) {
        this.attackPower = attackPower;
    }

    public int getDefense() {
        return defense;
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        if (mana < 0) {
            throw new IllegalArgumentException(
                    "Mana tidak boleh negatif!"
            );
        }

        this.mana = mana;
    }

    public boolean isAlive() {
        return hitPoints > 0;
    }

    @Override
    public String toString() {
        return "Character{" +
                "name='" + name + '\'' +
                ", type=" + type +
                ", level=" + level +
                ", hitPoints=" + hitPoints +
                ", attackPower=" + attackPower +
                ", defense=" + defense +
                ", mana=" + mana +
                '}';
    }
}
