
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.CharacterType;
import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.border.Border;

public final class AppTheme {

    private AppTheme() {
    }

    // WARNA UTAMA
    public static final Color BG_MAIN =
            new Color(24, 24, 38);

    public static final Color BG_CARD =
            new Color(38, 38, 56);

    public static final Color BG_STATUS =
            new Color(30, 30, 47);

    public static final Color TEXT_MAIN =
            Color.WHITE;

    public static final Color TEXT_MUTED =
            new Color(180, 180, 195);

    public static final Color GOLD =
            new Color(255, 193, 7);

    // WARNA ROLE
    public static final Color WARRIOR_COLOR =
            new Color(231, 76, 60);

    public static final Color MAGE_COLOR =
            new Color(52, 152, 219);

    public static final Color ARCHER_COLOR =
            new Color(46, 204, 113);

    public static final Color ASSASSIN_COLOR =
            new Color(155, 89, 182);

    // FONT
    public static final Font FONT_TITLE =
            new Font(Font.SANS_SERIF, Font.BOLD, 22);

    public static final Font FONT_BODY =
            new Font(Font.SANS_SERIF, Font.PLAIN, 14);

    public static final Font FONT_SMALL =
            new Font(Font.SANS_SERIF, Font.PLAIN, 12);

    public static final Font FONT_MONO =
            new Font(Font.MONOSPACED, Font.PLAIN, 13);

    public static final Font FONT_GOLD =
            new Font(Font.SANS_SERIF, Font.BOLD, 15);

    // BORDER
    public static final Border PANEL_BORDER =
            BorderFactory.createLineBorder(
                    new Color(108, 92, 231), 1
            );

    public static final Border CARD_BORDER =
            BorderFactory.createEmptyBorder(10, 12, 10, 12);

    // MENGAMBIL WARNA BERDASARKAN ROLE
    public static Color colorFor(CharacterType type) {

        if (type == null) {
            return TEXT_MUTED;
        }

        switch (type) {
            case WARRIOR:
                return WARRIOR_COLOR;

            case MAGE:
                return MAGE_COLOR;

            case ARCHER:
                return ARCHER_COLOR;

            case ASSASSIN:
                return ASSASSIN_COLOR;

            default:
                return TEXT_MUTED;
        }
    }

    // BORDER BERDASARKAN ROLE
    public static Border borderFor(CharacterType type) {

        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(colorFor(type), 2),
                CARD_BORDER
        );
    }

    // DESKRIPSI ROLE
    public static String describe(CharacterType type) {

        if (type == null) {
            return "Unknown Role";
        }

        switch (type) {
            case WARRIOR:
                return "Petarung dengan kekuatan fisik tinggi";

            case MAGE:
                return "Karakter dengan kemampuan sihir";

            case ARCHER:
                return "Penyerang dengan kemampuan jarak jauh";

            case ASSASSIN:
                return "Karakter dengan serangan cepat";

            default:
                return "Unknown Role";
        }
    }
}
