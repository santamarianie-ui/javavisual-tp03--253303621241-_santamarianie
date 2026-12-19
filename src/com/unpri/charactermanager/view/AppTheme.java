
package com.unpri.charactermanager.view;

import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.border.Border;

import com.unpri.charactermanager.model.CharacterType;

public final class AppTheme {

    private AppTheme() {
    }

    // COLORS
    public static final Color BACKGROUND = new Color(245, 247, 250);
    public static final Color CARD_BACKGROUND = Color.WHITE;
    public static final Color TEXT = new Color(40, 45, 55);
    public static final Color MUTED_TEXT = new Color(110, 118, 130);
    public static final Color GOLD = new Color(190, 145, 20);

    public static final Color WARRIOR_COLOR = new Color(255, 230, 225);
    public static final Color MAGE_COLOR = new Color(230, 225, 255);
    public static final Color ARCHER_COLOR = new Color(225, 245, 230);
    public static final Color HEALER_COLOR = new Color(225, 240, 255);

    // FONTS
    public static final Font TITLE_FONT = new Font(Font.SANS_SERIF, Font.BOLD, 24);

    public static final Font NORMAL_FONT = new Font(Font.SANS_SERIF, Font.PLAIN, 14);

    public static final Font EMPHASIS_FONT = new Font(Font.SANS_SERIF, Font.BOLD, 14);

    public static final Font SMALL_FONT = new Font(Font.SANS_SERIF, Font.PLAIN, 12);

    // BORDERS
    public static final Border HEADER_BORDER = BorderFactory.createEmptyBorder(20, 20, 10, 20);

    public static final Border PANEL_BORDER = BorderFactory.createEmptyBorder(10, 20, 10, 20);

    public static final Border FOOTER_BORDER = BorderFactory.createMatteBorder(1, 0, 0, 0,
            new Color(220, 225, 232));

    public static final Border SCROLL_BORDER = BorderFactory.createEmptyBorder();

    public static final Border WARRIOR_BORDER = BorderFactory.createLineBorder(new Color(210, 100, 80), 2);

    public static final Border MAGE_BORDER = BorderFactory.createLineBorder(new Color(125, 95, 200), 2);

    public static final Border ARCHER_BORDER = BorderFactory.createLineBorder(new Color(75, 155, 95), 2);

    public static final Border HEALER_BORDER = BorderFactory.createLineBorder(new Color(75, 130, 190), 2);

    public static final int HIGH_LEVEL_THRESHOLD = 5;

    public static Color colorFor(CharacterType type) {

        if (type == null) {
            return CARD_BACKGROUND;
        }

        switch (type) {
            case WARRIOR:
                return WARRIOR_COLOR;
            case MAGE:
                return MAGE_COLOR;
            case ARCHER:
                return ARCHER_COLOR;
            case HEALER:
                return HEALER_COLOR;
            default:
                return CARD_BACKGROUND;
        }
    }

    public static Border borderFor(CharacterType type) {

        if (type == null) {
            return BorderFactory.createLineBorder(Color.GRAY);
        }

        switch (type) {
            case WARRIOR:
                return WARRIOR_BORDER;
            case MAGE:
                return MAGE_BORDER;
            case ARCHER:
                return ARCHER_BORDER;
            case HEALER:
                return HEALER_BORDER;
            default:
                return BorderFactory.createLineBorder(Color.GRAY);
        }
    }
}
