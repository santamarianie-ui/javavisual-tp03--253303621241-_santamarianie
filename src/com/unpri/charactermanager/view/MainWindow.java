
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class MainWindow extends JFrame {

    private final CharacterManager manager;

    private JPanel characterPanel;
    private JLabel totalLabel;
    private JLabel averageLabel;

    public MainWindow(CharacterManager manager) {

        this.manager = manager;

        setTitle("Character Manager - Sprint #4 v0.4");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));

        getContentPane().setBackground(AppTheme.BACKGROUND);

        createHeader();
        createCharacterPanel();
        createFooter();

        // Mengatur ukuran jendela berdasarkan komponen.
        pack();
        setLocationRelativeTo(null);
    }

    private void createHeader() {

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(AppTheme.BACKGROUND);
        header.setBorder(AppTheme.HEADER_BORDER);

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(
                new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setBackground(AppTheme.BACKGROUND);

        JLabel title = new JLabel("CHARACTER MANAGER");
        title.setFont(AppTheme.TITLE_FONT);
        title.setForeground(AppTheme.TEXT);

        JLabel subtitle = new JLabel(
                "Character Dashboard - Sprint #4 v0.4");
        subtitle.setFont(AppTheme.SMALL_FONT);
        subtitle.setForeground(AppTheme.MUTED_TEXT);

        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(subtitle);

        header.add(titlePanel, BorderLayout.WEST);

        add(header, BorderLayout.NORTH);
    }

    private void createCharacterPanel() {

        characterPanel = new JPanel(
                new GridLayout(0, 2, 15, 15));

        characterPanel.setBackground(AppTheme.BACKGROUND);
        characterPanel.setBorder(AppTheme.PANEL_BORDER);

        refreshCharacterList();

        JScrollPane scrollPane = new JScrollPane(characterPanel);
        scrollPane.setBorder(AppTheme.SCROLL_BORDER);
        scrollPane.setBackground(AppTheme.BACKGROUND);
        scrollPane.getViewport().setBackground(AppTheme.BACKGROUND);
        scrollPane.setPreferredSize(new Dimension(650, 400));

        add(scrollPane, BorderLayout.CENTER);
    }

    private JPanel createCharacterCard(Character character) {

        JPanel card = new JPanel();
        card.setLayout(
                new BoxLayout(card, BoxLayout.Y_AXIS));

        // Warna kartu sesuai role.
        card.setBackground(
                AppTheme.colorFor(character.getType()));

        // Agar warna background kartu terlihat.
        card.setOpaque(true);

        // Border sesuai role.
        card.setBorder(
                AppTheme.borderFor(character.getType()));

        // Properti tambahan 1: tooltip HP dan ATK.
        card.setToolTipText(
                "HP: " + character.getHitPoints()
                        + " | ATK: " + character.getAttackPower());

        JLabel nameLabel = new JLabel(character.getName());
        nameLabel.setFont(AppTheme.EMPHASIS_FONT);
        nameLabel.setForeground(AppTheme.TEXT);

        JLabel roleLabel = new JLabel(
                "Role: " + character.getType());
        roleLabel.setFont(AppTheme.NORMAL_FONT);
        roleLabel.setForeground(AppTheme.TEXT);

        JLabel levelLabel = new JLabel(
                "Level: " + character.getLevel());

        // Mini-Challenge: level minimal 5 berwarna emas dan tebal.
        if (character.getLevel() >= AppTheme.HIGH_LEVEL_THRESHOLD) {

            levelLabel.setForeground(AppTheme.GOLD);
            levelLabel.setFont(AppTheme.EMPHASIS_FONT);

        } else {

            levelLabel.setForeground(AppTheme.TEXT);
            levelLabel.setFont(AppTheme.NORMAL_FONT);
        }

        JLabel hpLabel = new JLabel(
                "HP: " + character.getHitPoints());
        hpLabel.setFont(AppTheme.SMALL_FONT);
        hpLabel.setForeground(AppTheme.MUTED_TEXT);

        JLabel attackLabel = new JLabel(
                "ATK: " + character.getAttackPower());
        attackLabel.setFont(AppTheme.SMALL_FONT);
        attackLabel.setForeground(AppTheme.MUTED_TEXT);

        card.add(nameLabel);
        card.add(Box.createVerticalStrut(6));
        card.add(roleLabel);
        card.add(Box.createVerticalStrut(4));
        card.add(levelLabel);
        card.add(Box.createVerticalStrut(4));
        card.add(hpLabel);
        card.add(attackLabel);

        return card;
    }

    private void refreshCharacterList() {

        characterPanel.removeAll();

        ArrayList<Character> characters = manager.getAllCharacters();

        for (Character character : characters) {
            characterPanel.add(createCharacterCard(character));
        }

        characterPanel.revalidate();
        characterPanel.repaint();
    }

    private void createFooter() {

        JPanel footer = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 30, 15));

        footer.setBackground(AppTheme.CARD_BACKGROUND);
        footer.setBorder(AppTheme.FOOTER_BORDER);

        totalLabel = new JLabel(
                "Total Karakter: " + manager.getTotalCharacters());

        averageLabel = new JLabel(
                "Rata-rata Level: "
                        + String.format("%.2f", manager.getAverageLevel()));

        totalLabel.setFont(AppTheme.EMPHASIS_FONT);
        totalLabel.setForeground(AppTheme.TEXT);

        averageLabel.setFont(AppTheme.EMPHASIS_FONT);
        averageLabel.setForeground(AppTheme.TEXT);

        footer.add(totalLabel);
        footer.add(averageLabel);

        add(footer, BorderLayout.SOUTH);
    }
}
