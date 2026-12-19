
package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.model.CharacterManager;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== CHARACTER MANAGER AP6 ===");

        CharacterManager manager = new CharacterManager();

        // Membuat karakter
        Character arjuna = new Character(
                "Arjuna", CharacterType.WARRIOR, 5);

        Character merlin = new Character(
                "Merlin", CharacterType.MAGE, 3);

        Character athena = new Character(
                "Athena", CharacterType.ARCHER, 4);

        Character luna = new Character(
                "Luna", CharacterType.WARRIOR, 8);

        // A. Pengujian addCharacter()
        System.out.println("\n=== PENGUJIAN ADD CHARACTER ===");

        System.out.println("Arjuna ditambahkan: "
                + manager.addCharacter(arjuna));

        System.out.println("Merlin ditambahkan: "
                + manager.addCharacter(merlin));

        System.out.println("Athena ditambahkan: "
                + manager.addCharacter(athena));

        System.out.println("Luna ditambahkan: "
                + manager.addCharacter(luna));

        // Pengujian nama duplikat
        Character duplicate = new Character(
                "Arjuna", CharacterType.MAGE, 7);

        System.out.println("Arjuna duplikat ditambahkan: "
                + manager.addCharacter(duplicate));

        // Pengujian findByName()
        System.out.println("\n=== PENCARIAN KARAKTER ===");

        Character found = manager.findByName("Merlin");

        if (found != null) {
            System.out.println("Karakter ditemukan: " + found);
        } else {
            System.out.println("Karakter tidak ditemukan.");
        }

        // Pengujian getTotalCharacters()
        System.out.println("\nTotal karakter: "
                + manager.getTotalCharacters());

        // Pengujian getAllCharacters()
        System.out.println("\n=== DAFTAR KARAKTER ===");

        for (Character character : manager.getAllCharacters()) {
            System.out.println(character);
        }

        // Eksperimen salinan ArrayList
        System.out.println("\n=== EKSPERIMEN SALINAN LIST ===");

        ArrayList<Character> copy = manager.getAllCharacters();

        System.out.println("Jumlah sebelum clear: "
                + manager.getTotalCharacters());

        copy.clear();

        System.out.println("Jumlah list salinan setelah clear: "
                + copy.size());

        System.out.println("Jumlah list asli setelah clear: "
                + manager.getTotalCharacters());

        // B. Pengujian getAverageLevel()
        System.out.println("\n=== RATA-RATA LEVEL ===");

        System.out.println("Rata-rata level: "
                + manager.getAverageLevel());

        // Pengujian findByType()
        System.out.println("\n=== PENCARIAN BERDASARKAN TIPE ===");

        ArrayList<Character> warriors = manager.findByType(CharacterType.WARRIOR);

        System.out.println("Daftar karakter WARRIOR:");

        for (Character character : warriors) {
            System.out.println(character);
        }

        // C. Pengujian countByType()
        System.out.println("\n=== FITUR ANALITIK ===");

        System.out.println("Jumlah WARRIOR: "
                + manager.countByType(CharacterType.WARRIOR));

        System.out.println("Jumlah MAGE: "
                + manager.countByType(CharacterType.MAGE));

        // Pengujian removeCharacter()
        System.out.println("\n=== PENGHAPUSAN KARAKTER ===");

        System.out.println("Arjuna berhasil dihapus: "
                + manager.removeCharacter("Arjuna"));

        System.out.println("Total setelah penghapusan: "
                + manager.getTotalCharacters());

        // Pengujian rata-rata saat list kosong
        System.out.println("\n=== PENGUJIAN LIST KOSONG ===");

        CharacterManager emptyManager = new CharacterManager();

        System.out.println("Rata-rata level list kosong: "
                + emptyManager.getAverageLevel());

        // Pengujian static
        System.out.println("\n=== TOTAL OBJECT CHARACTER ===");

        System.out.println("Total objek Character dibuat: "
                + Character.getTotalCharacterCreated());
    }
}
