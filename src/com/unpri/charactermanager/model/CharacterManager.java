package com.unpri.charactermanager.model;

import java.util.ArrayList;
import java.util.List;

public class CharacterManager {

    private static final int MAX_CHARACTERS = 20;

    private final List<Character> characters;

    public CharacterManager() {
        characters = new ArrayList<>();
    }

    public boolean addCharacter(Character character) {

        if (character == null) {
            return false;
        }

        // Periksa duplikasi terlebih dahulu
        if (isNameTaken(character.getName())) {
            return false;
        }

        // Aturan tambahan: maksimal 20 karakter
        if (characters.size() >= MAX_CHARACTERS) {
            throw new IllegalArgumentException(
                    "Daftar karakter sudah mencapai batas maksimal 20 karakter!");
        }

        characters.add(character);
        return true;
    }

    public boolean isNameTaken(String name) {

        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        return findByName(name) != null;
    }

    public Character findByName(String name) {

        if (name == null || name.trim().isEmpty()) {
            return null;
        }

        for (Character character : characters) {

            if (character.getName().equalsIgnoreCase(name.trim())) {
                return character;
            }
        }

        return null;
    }

    public List<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }

    public int getTotalCharacters() {
        return characters.size();
    }

    public double getAverageLevel() {

        if (characters.isEmpty()) {
            return 0.0;
        }

        int total = 0;

        for (Character character : characters) {
            total += character.getLevel();
        }

        return (double) total / characters.size();
    }
}