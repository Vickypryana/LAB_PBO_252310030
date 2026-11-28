package com.ibik.pbo.Pembelajaran;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class Latihan01 extends JFrame implements ActionListener {

    private JButton btnHalo;
    private JButton btnYouhei;
    private JButton btnIBIK;

    public Latihan01() {
        setTitle("Latihan 01");
        setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        setSize(320, 120);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        btnHalo = new JButton("ハロー");
        btnYouhei = new JButton("ヨウヘイ");
        btnIBIK = new JButton("IBIK");

        btnHalo.addActionListener(this);
        btnYouhei.addActionListener(this);
        btnIBIK.addActionListener(this);

        add(btnHalo);
        add(btnYouhei);
        add(btnIBIK);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String message;
        String title;

        if (e.getSource() == btnHalo) {
            message = "ハロー is a word for 'Hello'";
            title = "You just click ハロー";
        } else if (e.getSource() == btnYouhei) {
            message = "ヨウヘイ is a word for 'Everyone'";
            title = "You just click ヨウヘイ";
        } else { // btnIBIK
            message = "IBIK is an acronym for 'Institute Bisnis dan Informatika Kesatuan'";
            title = "You just click IBIK";
        }

        JOptionPane.showMessageDialog(this, message, title, JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(Latihan01::new);
    }
}
