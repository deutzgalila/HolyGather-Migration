package com.church.holygather.ui;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class StyleConstants {
    // Legacy mapping to fix compilation errors
    public static final Color SOFT_WHITE = new Color(250, 248, 255);
    public static final Color TEXT_PRIMARY = new Color(60, 60, 60);
    public static final Color DEEP_PURPLE = new Color(75, 0, 130);

    // Professional "Holy Ladies" Palette
    public static final Color BURGUNDY = new Color(101, 21, 44);
    public static final Color ROSE_GOLD = new Color(183, 110, 121);
    public static final Color SOFT_CREAM = new Color(255, 253, 245);
    public static final Color GOLD_ACCENT = new Color(212, 175, 55);
    public static final Color TEXT_DARK = new Color(44, 44, 44);
    public static final Color WHITE = Color.WHITE;

    // High-Resolution (2.8k) Font Scaling
    public static final Font TITLE_FONT = new Font("Georgia", Font.BOLD, 72);
    public static final Font HEADER_FONT = new Font("Georgia", Font.BOLD, 42);
    public static final Font SUBHEADER_FONT = new Font("Verdana", Font.BOLD, 28);
    public static final Font REGULAR_FONT = new Font("Verdana", Font.PLAIN, 24);
    public static final Font BUTTON_FONT = new Font("Verdana", Font.BOLD, 26);
    public static final Font INPUT_FONT = new Font("Verdana", Font.PLAIN, 24);

    public static final Border GOLD_BORDER = BorderFactory.createLineBorder(GOLD_ACCENT, 3);

    public static void styleButton(JButton btn) {
        btn.setFont(BUTTON_FONT);
        btn.setBackground(BURGUNDY);
        btn.setForeground(WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createCompoundBorder(
            GOLD_BORDER,
            BorderFactory.createEmptyBorder(15, 30, 15, 30)
        ));
    }

    public static void styleTextField(JTextField field) {
        field.setFont(INPUT_FONT);
        field.setBackground(WHITE);
        field.setForeground(TEXT_DARK);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ROSE_GOLD, 2),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
    }
}
