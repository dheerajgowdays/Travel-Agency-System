package com.travelagency.desktop.ui;

import com.fasterxml.jackson.databind.JsonNode;
import com.travelagency.desktop.api.ApiClient;
import com.travelagency.desktop.api.Session;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginFrame extends JFrame {
    private final ApiClient api = new ApiClient();
    private final JTextField email = new JTextField("admin@travel.com");
    private final JPasswordField password = new JPasswordField("Admin@123");

    public LoginFrame() {
        setTitle("Travel Agency Booking System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(980, 620);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(1, 2));

        JPanel hero = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setPaint(new GradientPaint(0, 0, Theme.BLUE, getWidth(), getHeight(), Theme.TEAL));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        hero.setLayout(new BorderLayout());
        JLabel brand = new JLabel("<html><div style='font-size:34px;color:white;font-weight:700;'>Travel Agency<br/>Tour Booking</div><br/><div style='font-size:15px;color:white;'>Packages, bookings, payments, reports and customer management.</div></html>");
        brand.setBorder(new EmptyBorder(60, 50, 60, 50));
        hero.add(brand, BorderLayout.CENTER);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Theme.BG);
        JPanel box = Theme.card();
        box.setLayout(new GridLayout(0, 1, 0, 12));
        box.add(Theme.title("Welcome back"));
        box.add(new JLabel("Email"));
        box.add(email);
        box.add(new JLabel("Password"));
        box.add(password);
        JButton login = Theme.button("Login");
        JButton register = new JButton("Create customer account");
        box.add(login);
        box.add(register);
        form.add(box, new GridBagConstraints());

        login.addActionListener(e -> login());
        register.addActionListener(e -> register());
        add(hero);
        add(form);
    }

    private void login() {
        try {
            JsonNode auth = api.post("/auth/login", ApiClient.map("email", email.getText(), "password", new String(password.getPassword())));
            Session.set(auth.path("token").asText(), auth.path("userId").asText(), auth.path("name").asText(), auth.path("role").asText());
            new MainFrame().setVisible(true);
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Login failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void register() {
        JTextField name = new JTextField();
        JTextField mail = new JTextField();
        JPasswordField pass = new JPasswordField();
        Object[] fields = {"Name", name, "Email", mail, "Password", pass};
        if (JOptionPane.showConfirmDialog(this, fields, "Register Customer", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
            try {
                api.post("/auth/register", ApiClient.map("name", name.getText(), "email", mail.getText(), "password", new String(pass.getPassword()), "role", "CUSTOMER"));
                JOptionPane.showMessageDialog(this, "Account created. You can login now.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Registration failed", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
