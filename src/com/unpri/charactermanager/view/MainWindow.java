
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javax.swing.*;
import java.awt.*;

public class MainWindow extends JFrame {

    private final CharacterManager manager;

    private JPanel characterListPanel;
    private JPanel legendPanel;
    private JPanel statisticsPanel;

    private JLabel totalLabel;
    private JLabel averageLabel;
    private JLabel highLevelLabel;
    private JLabel roleLabel;

    public MainWindow(CharacterManager manager) {

        this.manager = manager;

        setTitle("CHARACTER MANAGER v0.5");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);

        // Layout utama
        JPanel mainPanel = new JPanel(new BorderLayout(12, 12));
        mainPanel.setBackground(AppTheme.BACKGROUND);
        mainPanel.setBorder(AppTheme.PANEL_BORDER);

        // Empat wilayah BorderLayout
        mainPanel.add(createHeaderPanel(), BorderLayout.NORTH);
        mainPanel.add(createCharacterScrollPane(), BorderLayout.CENTER);
        mainPanel.add(createLegendPanel(), BorderLayout.EAST);
        mainPanel.add(createStatusPanel(), BorderLayout.SOUTH);

        setContentPane(mainPanel);

        refreshStatistics();

        pack();
        setMinimumSize(new Dimension(650, 420));
        setLocationRelativeTo(null);
    }

    // =========================
    // NORTH: HEADER + STATISTIK
    // =========================
    private JPanel createHeaderPanel() {

        JPanel headerPanel = new JPanel(new BorderLayout(8, 8));
        headerPanel.setBackground(AppTheme.BACKGROUND);
        headerPanel.setBorder(AppTheme.HEADER_BORDER);

        JLabel titleLabel = new JLabel("CHARACTER MANAGER");
        titleLabel.setFont(AppTheme.TITLE_FONT);
        titleLabel.setForeground(AppTheme.TEXT);

        headerPanel.add(titleLabel, BorderLayout.NORTH);

        // Panel tambahan menggunakan GridLayout 2x2
        statisticsPanel = new JPanel(new GridLayout(2, 2, 10, 8));
        statisticsPanel.setBackground(AppTheme.BACKGROUND);

        totalLabel = createStatisticLabel("Total Karakter: 0");
        averageLabel = createStatisticLabel("Rata-rata Level: 0.00");
        highLevelLabel = createStatisticLabel("Level Tinggi: 0");
        roleLabel = createStatisticLabel("Jumlah Role: 0");

        statisticsPanel.add(totalLabel);
        statisticsPanel.add(averageLabel);
        statisticsPanel.add(highLevelLabel);
        statisticsPanel.add(roleLabel);

        headerPanel.add(statisticsPanel, BorderLayout.SOUTH);

        return headerPanel;
    }

    private JLabel createStatisticLabel(String text) {

        JLabel label = new JLabel(text);

        label.setFont(AppTheme.NORMAL_FONT);
        label.setForeground(AppTheme.TEXT);
        label.setOpaque(true);
        label.setBackground(AppTheme.CARD_BACKGROUND);
        label.setBorder(AppTheme.PANEL_BORDER);

        return label;
    }

    // =========================
    // CENTER: DAFTAR KARAKTER
    // =========================
    private JScrollPane createCharacterScrollPane() {

        // Panel untuk menampung kartu karakter
        characterListPanel = new JPanel();
        characterListPanel.setLayout(
                new BoxLayout(characterListPanel, BoxLayout.Y_AXIS));

        characterListPanel.setBackground(AppTheme.BACKGROUND);

        // Panel pembungkus menggunakan BorderLayout
        JPanel wrapperPanel = new JPanel(new BorderLayout());
        wrapperPanel.setBackground(AppTheme.BACKGROUND);

        // Kartu diletakkan di NORTH panel pembungkus
        wrapperPanel.add(characterListPanel, BorderLayout.NORTH);

        // ScrollPane membungkus panel pembungkus
        JScrollPane scroll = new JScrollPane(wrapperPanel);

        scroll.setPreferredSize(new Dimension(650, 400));
        scroll.setBorder(AppTheme.SCROLL_BORDER);
        scroll.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        refreshCharacterList();

        return scroll;
    }

    private void refreshCharacterList() {

        characterListPanel.removeAll();

        for (Character character : manager.getAllCharacters()) {

            JPanel card = createCharacterCard(character);

            card.setAlignmentX(Component.LEFT_ALIGNMENT);

            characterListPanel.add(card);
            characterListPanel.add(Box.createVerticalStrut(10));
        }

        characterListPanel.revalidate();
        characterListPanel.repaint();
    }

    private JPanel createCharacterCard(Character character) {

        JPanel card = new JPanel(new BorderLayout(10, 5));

        card.setBackground(
                AppTheme.colorFor(character.getType()));

        card.setBorder(
                AppTheme.borderFor(character.getType()));

        card.setOpaque(true);

        JLabel nameLabel = new JLabel(character.getName());
        nameLabel.setFont(AppTheme.EMPHASIS_FONT);
        nameLabel.setForeground(AppTheme.TEXT);

        JLabel roleLabel = new JLabel(
                "Role: " + character.getType());

        roleLabel.setFont(AppTheme.NORMAL_FONT);
        roleLabel.setForeground(AppTheme.TEXT);

        JLabel levelLabel = new JLabel(
                "Level: " + character.getLevel());

        if (character.getLevel() >= AppTheme.HIGH_LEVEL_THRESHOLD) {

            levelLabel.setForeground(AppTheme.GOLD);
            levelLabel.setFont(AppTheme.EMPHASIS_FONT);

        } else {

            levelLabel.setForeground(AppTheme.TEXT);
            levelLabel.setFont(AppTheme.NORMAL_FONT);
        }

        JPanel informationPanel = new JPanel(
                new GridLayout(2, 1, 3, 3));

        informationPanel.setOpaque(false);

        informationPanel.add(roleLabel);
        informationPanel.add(levelLabel);

        card.add(nameLabel, BorderLayout.NORTH);
        card.add(informationPanel, BorderLayout.CENTER);

        card.setToolTipText(
                "HP: " + character.getHitPoints()
                        + " | ATK: " + character.getAttackPower());

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        AppTheme.borderFor(character.getType()),
                        BorderFactory.createEmptyBorder(10, 12, 10, 12)));

        card.setPreferredSize(new Dimension(500, 85));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 85));

        return card;
    }

    // =========================
    // EAST: LEGENDA ROLE
    // =========================
    private JPanel createLegendPanel() {

        legendPanel = new JPanel();

        legendPanel.setLayout(
                new BoxLayout(legendPanel, BoxLayout.Y_AXIS));

        legendPanel.setBackground(AppTheme.BACKGROUND);
        legendPanel.setBorder(AppTheme.PANEL_BORDER);

        JLabel title = new JLabel("LEGENDA ROLE");

        title.setFont(AppTheme.EMPHASIS_FONT);
        title.setForeground(AppTheme.TEXT);

        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        legendPanel.add(title);
        legendPanel.add(Box.createVerticalStrut(15));

        // Legenda dibuat berdasarkan enum CharacterType
        for (CharacterType type : CharacterType.values()) {

            JLabel item = new JLabel(type.name());

            item.setFont(AppTheme.NORMAL_FONT);
            item.setForeground(AppTheme.TEXT);
            item.setBackground(AppTheme.colorFor(type));
            item.setBorder(AppTheme.borderFor(type));
            item.setOpaque(true);

            item.setAlignmentX(Component.LEFT_ALIGNMENT);

            legendPanel.add(item);
            legendPanel.add(Box.createVerticalStrut(10));
        }

        // Mengisi ruang kosong
        legendPanel.add(Box.createVerticalGlue());

        return legendPanel;
    }

    // =========================
    // SOUTH: STATUS BAR
    // =========================
    private JPanel createStatusPanel() {

        JPanel statusPanel = new JPanel(new BorderLayout());

        statusPanel.setBackground(AppTheme.BACKGROUND);
        statusPanel.setBorder(AppTheme.FOOTER_BORDER);

        JLabel statusLabel = new JLabel(
                "Character Manager | Data karakter berhasil dimuat");

        statusLabel.setFont(AppTheme.SMALL_FONT);
        statusLabel.setForeground(AppTheme.MUTED_TEXT);

        JLabel versionLabel = new JLabel("v0.5");

        versionLabel.setFont(AppTheme.EMPHASIS_FONT);
        versionLabel.setForeground(AppTheme.GOLD);

        statusPanel.add(statusLabel, BorderLayout.WEST);
        statusPanel.add(versionLabel, BorderLayout.EAST);

        return statusPanel;
    }

    // =========================
    // STATISTIK
    // =========================
    private void refreshStatistics() {

        int total = manager.getTotalCharacters();

        int highLevel = 0;

        for (Character character : manager.getAllCharacters()) {

            if (character.getLevel() >= AppTheme.HIGH_LEVEL_THRESHOLD) {
                highLevel++;
            }
        }

        totalLabel.setText("Total Karakter: " + total);

        averageLabel.setText(
                String.format(
                        "Rata-rata Level: %.2f",
                        manager.getAverageLevel()));

        highLevelLabel.setText(
                "Level Tinggi: " + highLevel);

        roleLabel.setText(
                "Jumlah Role: " + CharacterType.values().length);
    }
}
