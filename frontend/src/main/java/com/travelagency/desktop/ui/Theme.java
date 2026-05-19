package com.travelagency.desktop.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class Theme {
    public static final Color NAVY = new Color(18, 35, 64);
    public static final Color BLUE = new Color(16, 124, 199);
    public static final Color TEAL = new Color(0, 166, 147);
    public static final Color BG = new Color(246, 248, 252);
    public static final Color CARD = Color.WHITE;

    public static JButton button(String text) {
        JButton button = new JButton(text);
        button.setBackground(BLUE);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(10, 16, 10, 16));
        return button;
    }

    public static JLabel title(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 24));
        label.setForeground(NAVY);
        return label;
    }

    public static JPanel card() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(CARD);
        panel.setBorder(new EmptyBorder(18, 18, 18, 18));
        return panel;
    }
}
