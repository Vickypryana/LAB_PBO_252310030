package com.sehatkasir.ui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class LoginFrame extends JFrame {

    private final JTextField userField = new JTextField();
    private final JPasswordField passField = new JPasswordField();
    private final JLabel errorLabel = new JLabel(" ", SwingConstants.CENTER);

    public LoginFrame() {
        setTitle("Kasir Sehat - Login");
        setSize(400, 400);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBackground(Theme.BG);
        setContentPane(root);

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(new EmptyBorder(28, 32, 24, 32));

        JLabel title = new JLabel("Kasir Sehat");
        title.setFont(Theme.font(Font.BOLD, 26));
        title.setForeground(Theme.PRIMARY);
        title.setAlignmentX(CENTER_ALIGNMENT);

        JLabel sub = new JLabel("Sistem Kasir Toko Kesehatan & Online");
        sub.setFont(Theme.font(Font.PLAIN, 12));
        sub.setForeground(Theme.MUTED);
        sub.setAlignmentX(CENTER_ALIGNMENT);

        userField.setAlignmentX(CENTER_ALIGNMENT);
        userField.setMaximumSize(new Dimension(280, 34));
        passField.setAlignmentX(CENTER_ALIGNMENT);
        passField.setMaximumSize(new Dimension(280, 34));

        JButton loginBtn = Theme.primary("Login");
        loginBtn.setAlignmentX(CENTER_ALIGNMENT);
        loginBtn.setMaximumSize(new Dimension(280, 40));
        loginBtn.addActionListener(this::doLogin);

        errorLabel.setFont(Theme.font(Font.PLAIN, 12));
        errorLabel.setForeground(Theme.DANGER);
        errorLabel.setAlignmentX(CENTER_ALIGNMENT);

        JLabel hint = new JLabel("Demo: username admin / password admin");
        hint.setFont(Theme.font(Font.ITALIC, 11));
        hint.setForeground(Theme.MUTED);
        hint.setAlignmentX(CENTER_ALIGNMENT);

        card.add(title);
        card.add(Box.createVerticalStrut(4));
        card.add(sub);
        card.add(Box.createVerticalStrut(20));
        card.add(label("Username"));
        card.add(Box.createVerticalStrut(4));
        card.add(userField);
        card.add(Box.createVerticalStrut(10));
        card.add(label("Password"));
        card.add(Box.createVerticalStrut(4));
        card.add(passField);
        card.add(Box.createVerticalStrut(16));
        card.add(loginBtn);
        card.add(Box.createVerticalStrut(10));
        card.add(errorLabel);
        card.add(Box.createVerticalStrut(6));
        card.add(hint);

        root.add(card);
        passField.addActionListener(this::doLogin);
    }

    private JLabel label(String text) {
        JLabel l = new JLabel(text);
        l.setFont(Theme.font(Font.BOLD, 13));
        l.setForeground(Theme.TEXT);
        l.setAlignmentX(CENTER_ALIGNMENT);
        return l;
    }

    private void doLogin(ActionEvent e) {
        String user = userField.getText().trim();
        String pass = new String(passField.getPassword());
        if ("admin".equals(user) && "admin".equals(pass)) {
            dispose();
            new DashboardFrame(user).setVisible(true);
        } else {
            errorLabel.setText("Username atau password salah!");
        }
    }
}
