package com.sehatkasir.ui;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.border.EmptyBorder;

public final class Theme {

    public static final Color PRIMARY = new Color(13, 148, 113);
    public static final Color BG = new Color(243, 247, 245);
    public static final Color TEXT = new Color(31, 41, 55);
    public static final Color MUTED = new Color(107, 114, 128);
    public static final Color DANGER = new Color(220, 38, 38);
    public static final Color BORDER = new Color(228, 234, 231);

    private Theme() {
    }

    public static Font font(int style, int size) {
        return new Font(Font.SANS_SERIF, style, size);
    }

    public static JButton primary(String text) {
        return button(text, PRIMARY, Color.WHITE);
    }

    public static JButton secondary(String text) {
        return button(text, new Color(229, 231, 235), TEXT);
    }

    public static JButton danger(String text) {
        return button(text, DANGER, Color.WHITE);
    }

    private static JButton button(String text, Color bg, Color fg) {
        JButton b = new JButton(text);
        b.setFont(font(Font.BOLD, 14));
        b.setBackground(bg);
        b.setForeground(fg);
        b.setFocusPainted(false);
        b.setBorder(new EmptyBorder(8, 16, 8, 16));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }
}
