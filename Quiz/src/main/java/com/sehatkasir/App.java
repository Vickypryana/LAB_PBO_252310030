package com.sehatkasir;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import com.sehatkasir.ui.LoginFrame;

public class App {

    public static void main(String[] args) {
        // Pakai look & feel Nimbus supaya tampilan lebih modern
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ignored) {
            // fallback ke look & feel default
        }

        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
