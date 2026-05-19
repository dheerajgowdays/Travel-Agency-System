package com.travelagency.desktop;

import com.formdev.flatlaf.FlatLightLaf;
import com.travelagency.desktop.ui.LoginFrame;

import javax.swing.*;

public class DesktopApplication {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FlatLightLaf.setup();
            UIManager.put("Button.arc", 10);
            UIManager.put("Component.arc", 10);
            UIManager.put("TextComponent.arc", 10);
            new LoginFrame().setVisible(true);
        });
    }
}
