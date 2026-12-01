
package com.unpri.charactermanager.model;

import java.util.ArrayList;

public class CharacterManager {

    private ArrayList<Character> characters;

    private static final int MAX_CHARACTERS = 20;

    public CharacterManager() {
        characters = new ArrayList<>();
    }

    // MEMERIKSA NAMA DUPLIKAT
    public boolean isNameTaken(String name) {

        if (name == null) {
            return false;
        }

        for (Character c : characters) {
            if (c.getName().equalsIgnoreCase(name.trim())) {
                return true;
            }
        }

        return false;
    }

    // MENAMBAHKAN KARAKTER
    public boolean addCharacter(Character character) {

        if (character == null) {
            throw new IllegalArgumentException(
                    "Karakter tidak boleh null!"
            );
        }

        if (characters.size() >= MAX_CHARACTERS) {
            throw new IllegalArgumentException(
                    "Jumlah karakter maksimal 20!"
            );
        }

        if (isNameTaken(character.getName())) {
            throw new IllegalArgumentException(
                    "Nama " + character.getName()
                    + " sudah digunakan!"
            );
        }

        characters.add(character);

        System.out.println(
                character.getName() + " berhasil ditambahkan."
        );

        return true;
    }

    // TOTAL KARAKTER
    public int getTotalCharacters() {
        return characters.size();
    }

    // RATA-RATA LEVEL
    public double getAverageLevel() {

        if (characters.isEmpty()) {
            return 0;
        }

        int total = 0;

        for (Character c : characters) {
            total += c.getLevel();
        }

        return (double) total / characters.size();
    }

    // MENCARI BERDASARKAN ROLE
    public ArrayList<Character> findByType(CharacterType type) {

        ArrayList<Character> result = new ArrayList<>();

        for (Character c : characters) {
            if (c.getType() == type) {
                result.add(c);
            }
        }

        return result;
    }

    // MENCARI KARAKTER TERKUAT
    public Character findStrongest() {

        if (characters.isEmpty()) {
            return null;
        }

        Character strongest = characters.get(0);

        for (Character c : characters) {
            if (c.getAttackPower() > strongest.getAttackPower()) {
                strongest = c;
            }
        }

        return strongest;
    }

    // MENGAMBIL SEMUA KARAKTER
    public ArrayList<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }
}
