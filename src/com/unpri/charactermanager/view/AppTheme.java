package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.CharacterType;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JButton;

public class AppTheme {

    public static final Color BACKGROUND = new Color(245, 247, 250);

    public static final Color TEXT_PRIMARY = new Color(35, 40, 50);

    public static final Color TEXT_SECONDARY = new Color(100, 110, 125);

    public static final Color GOLD = new Color(180, 130, 30);

    public static final Color ERROR = new Color(210, 45, 45);

    public static final Font NORMAL_FONT = new Font("Segoe UI", Font.PLAIN, 13);

    public static final Font BOLD_FONT = new Font("Segoe UI", Font.BOLD, 13);

    public static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 25);

    public static final Font GOLD_FONT = new Font("Segoe UI", Font.BOLD, 13);

    public static final int GOLD_LEVEL_LIMIT = 50;

    private AppTheme() {
    }

    public static Color colorFor(CharacterType type) {

        switch (type) {

            case WARRIOR:
                return new Color(255, 220, 215);

            case MAGE:
                return new Color(220, 215, 255);

            case ARCHER:
                return new Color(215, 240, 220);

            case HEALER:
                return new Color(255, 240, 200);

            default:
                return Color.WHITE;
        }
    }

    public static void styleButton(JButton button) {

        button.setFont(BOLD_FONT);
        button.setFocusPainted(false);
        button.setBackground(new Color(55, 100, 170));
        button.setForeground(Color.WHITE);
    }
}