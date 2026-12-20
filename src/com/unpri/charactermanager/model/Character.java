package com.unpri.charactermanager.model;

import java.util.Objects;
import java.util.Locale;

public class Character {

    private String name;
    private CharacterType type;
    private int level;

    public Character(String name, CharacterType type, int level) {

        // Validasi kelengkapan nama
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Nama karakter wajib diisi!");
        }

        // Validasi panjang nama
        if (name.trim().length() > 20) {
            throw new IllegalArgumentException(
                    "Nama karakter maksimal 20 karakter!");
        }

        // Validasi role
        if (type == null) {
            throw new IllegalArgumentException(
                    "Role karakter wajib dipilih!");
        }

        // Validasi level
        if (level < 1 || level > 99) {
            throw new IllegalArgumentException(
                    "Level harus berada antara 1 sampai 99!");
        }

        // Mini Challenge: Mage maksimal level 60
        if (type == CharacterType.MAGE && level > 60) {
            throw new IllegalArgumentException(
                    "Level Mage maksimal 60!");
        }

        this.name = name.trim();
        this.type = type;
        this.level = level;
    }

    public String getName() {
        return name;
    }

    public CharacterType getType() {
        return type;
    }

    public int getLevel() {
        return level;
    }

    public int getHP() {
        return 100 + (level * 10);
    }

    public int getAP() {
        return level * 5;
    }

    public void setLevel(int level) {

        if (level < 1 || level > 99) {
            throw new IllegalArgumentException(
                    "Level harus berada antara 1 sampai 99!");
        }

        if (type == CharacterType.MAGE && level > 60) {
            throw new IllegalArgumentException(
                    "Level Mage maksimal 60!");
        }

        this.level = level;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Character)) {
            return false;
        }

        Character other = (Character) obj;

        return name.equalsIgnoreCase(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name.toLowerCase(Locale.ROOT));
    }

    @Override
    public String toString() {
        return name + " (" + type + ") - Level " + level;
    }
}