
package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== CHARACTER MANAGER TP3 ===");

        // ===== MEMBUAT 3 KARAKTER =====
        Character hero = new Character(
                "Arjuna", CharacterType.WARRIOR, 5);

        Character wizard = new Character(
                "Merlin", CharacterType.MAGE, 3);

        Character scout = new Character(
                "Athena", CharacterType.ARCHER, 4);

        // Menampilkan ketiga karakter
        System.out.println("\n=== DAFTAR KARAKTER ===");
        System.out.println(hero);
        System.out.println(wizard);
        System.out.println(scout);

        // ===== DEMO LEVEL UP =====
        System.out.println("\n=== DEMO LEVEL UP ===");

        System.out.println("Sebelum level up:");
        System.out.println(hero);

        hero.levelUp();

        System.out.println("Sesudah level up:");
        System.out.println(hero);

        // ===== MINI-CHALLENGE =====
        System.out.println("\n=== MINI-CHALLENGE MANA DAN ISALIVE ===");

        // Membuat satu karakter baru
        Character paladin = new Character(
                "Luna", CharacterType.HEALER, 5);

        // Mengatur mana
        paladin.setMana(100);

        // Menampilkan informasi karakter
        System.out.println(paladin);
        System.out.println("Mana Luna: " + paladin.getMana());

        // Memeriksa status hidup
        System.out.println(
                "Apakah Luna masih hidup? " + paladin.isAlive());

        // ===== VALIDASI MANA NEGATIF =====
        System.out.println("\n=== DEMO VALIDASI MANA ===");

        try {
            paladin.setMana(-10);
            System.out.println("Mana berhasil diubah.");
        } catch (IllegalArgumentException e) {
            System.out.println(
                    "Validasi berhasil: " + e.getMessage());
        }

        // Memastikan mana tetap 100
        System.out.println(
                "Mana Luna setelah pengujian: "
                        + paladin.getMana());

    }
}
