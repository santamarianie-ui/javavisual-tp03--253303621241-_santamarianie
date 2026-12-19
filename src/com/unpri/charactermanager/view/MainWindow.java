
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;

public class MainWindow extends JFrame {

    private final CharacterManager manager;

    private JPanel listPanel;
    private JLabel totalLabel;
    private JLabel averageLabel;

    public MainWindow(CharacterManager manager) {

        this.manager = manager;

        setTitle("Character Manager | TP8");
        setSize(750, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(15, 15));

        getContentPane().setBackground(new Color(245, 247, 250));

        createHeader();
        createCharacterList();
        createFooter();

        refreshCharacterList();
    }

    // Bagian header aplikasi
    private void createHeader() {

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(38, 55, 77));
        header.setBorder(new EmptyBorder(20, 25, 20, 25));

        JLabel title = new JLabel("CHARACTER MANAGER");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        JLabel subtitle = new JLabel(
                "Dashboard Data Karakter");
        subtitle.setForeground(new Color(210, 220, 230));
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setBackground(new Color(38, 55, 77));

        textPanel.add(title);
        textPanel.add(Box.createVerticalStrut(5));
        textPanel.add(subtitle);

        header.add(textPanel, BorderLayout.WEST);

        add(header, BorderLayout.NORTH);
    }

    // Bagian daftar karakter
    private void createCharacterList() {

        listPanel = new JPanel();
        listPanel.setLayout(new GridLayout(0, 2, 12, 12));
        listPanel.setBackground(new Color(245, 247, 250));
        listPanel.setBorder(new EmptyBorder(15, 20, 15, 20));

        JScrollPane scrollPane = new JScrollPane(listPanel);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(
                new Color(245, 247, 250));

        add(scrollPane, BorderLayout.CENTER);
    }

    // Bagian statistik
    private void createFooter() {

        JPanel footer = new JPanel(new GridLayout(1, 2, 15, 0));
        footer.setBackground(Color.WHITE);
        footer.setBorder(new EmptyBorder(15, 25, 15, 25));

        totalLabel = new JLabel();
        totalLabel.setFont(new Font("Arial", Font.BOLD, 15));

        averageLabel = new JLabel();
        averageLabel.setFont(new Font("Arial", Font.BOLD, 15));

        footer.add(totalLabel);
        footer.add(averageLabel);

        add(footer, BorderLayout.SOUTH);
    }

    // Mengambil dan menampilkan data karakter secara dinamis
    private void refreshCharacterList() {

        listPanel.removeAll();

        ArrayList<Character> characters = manager.getAllCharacters();

        for (Character character : characters) {

            JPanel card = new JPanel();
            card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
            card.setBackground(Color.WHITE);
            card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(
                            new Color(220, 225, 230)),
                    new EmptyBorder(15, 15, 15, 15)));

            JLabel nameLabel = new JLabel(character.getName());
            nameLabel.setFont(
                    new Font("Arial", Font.BOLD, 18));

            JLabel typeLabel = new JLabel(
                    "Tipe: " + character.getType());

            JLabel levelLabel = new JLabel(
                    "Level: " + character.getLevel());

            JLabel hpLabel = new JLabel(
                    "Hit Points: " + character.getHitPoints());

            JLabel attackLabel = new JLabel(
                    "Attack Power: " + character.getAttackPower());

            card.add(nameLabel);
            card.add(Box.createVerticalStrut(8));
            card.add(typeLabel);
            card.add(levelLabel);
            card.add(hpLabel);
            card.add(attackLabel);

            listPanel.add(card);
        }

        totalLabel.setText(
                "Total Karakter: " + manager.getTotalCharacters());

        averageLabel.setText(
                String.format(
                        "Rata-rata Level: %.2f",
                        manager.getAverageLevel()));

        listPanel.revalidate();
        listPanel.repaint();
    }
}
