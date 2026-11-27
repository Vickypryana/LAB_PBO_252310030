package com.sehatkasir.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import com.sehatkasir.service.ProdukService;
import com.sehatkasir.service.TransaksiService;
import com.sehatkasir.util.RupiahFormatter;

public class DashboardFrame extends JFrame {

    private final JLabel statProduk = new JLabel();
    private final JLabel statTrx = new JLabel();
    private final JLabel statPendapatan = new JLabel();

    public DashboardFrame(String user) {
        setTitle("Kasir Sehat - Dashboard");
        setSize(780, 540);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBackground(Theme.BG);
        root.setBorder(new EmptyBorder(12, 12, 12, 12));
        setContentPane(root);

        root.add(header(user), BorderLayout.NORTH);
        root.add(content(), BorderLayout.CENTER);

        refreshStats();
        addWindowFocusListener(new WindowAdapter() {
            @Override
            public void windowGainedFocus(WindowEvent e) {
                refreshStats();
            }
        });
    }

    private JPanel header(String user) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Theme.BG);

        JLabel t = new JLabel("Kasir Sehat");
        t.setFont(Theme.font(Font.BOLD, 22));
        t.setForeground(Theme.PRIMARY);

        JLabel u = new JLabel("Halo, " + user + "   ");
        u.setFont(Theme.font(Font.PLAIN, 14));
        u.setForeground(Theme.TEXT);

        JButton logout = Theme.danger("Logout");
        logout.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        right.setBackground(Theme.BG);
        right.add(u);
        right.add(logout);

        p.add(t, BorderLayout.WEST);
        p.add(right, BorderLayout.EAST);
        return p;
    }

    private JPanel content() {
        JPanel p = new JPanel(new BorderLayout(12, 12));
        p.setBackground(Theme.BG);
        p.add(statsPanel(), BorderLayout.NORTH);
        p.add(menuPanel(), BorderLayout.CENTER);
        return p;
    }

    private JPanel statsPanel() {
        JPanel p = new JPanel(new GridLayout(1, 3, 12, 12));
        p.setBackground(Theme.BG);
        p.add(statCard("Total Produk", statProduk, Theme.PRIMARY));
        p.add(statCard("Transaksi", statTrx, new Color(37, 99, 235)));
        p.add(statCard("Pendapatan", statPendapatan, new Color(217, 119, 6)));
        return p;
    }

    private JPanel statCard(String title, JLabel value, Color accent) {
        JPanel c = new JPanel(new BorderLayout());
        c.setBackground(Color.WHITE);
        c.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER),
                new EmptyBorder(16, 16, 16, 16)));
        JLabel t = new JLabel(title);
        t.setForeground(Theme.MUTED);
        t.setFont(Theme.font(Font.PLAIN, 13));
        value.setFont(Theme.font(Font.BOLD, 24));
        value.setForeground(accent);
        c.add(t, BorderLayout.NORTH);
        c.add(value, BorderLayout.CENTER);
        return c;
    }

    private JPanel menuPanel() {
        JPanel p = new JPanel(new GridLayout(1, 3, 12, 12));
        p.setBackground(Theme.BG);

        JButton kasir = menuButton("Kasir", "Transaksi penjualan / POS");
        kasir.addActionListener(e -> new KasirFrame().setVisible(true));

        JButton produk = menuButton("Kelola Produk", "Tambah & hapus produk kesehatan");
        produk.addActionListener(e -> new ProdukFrame().setVisible(true));

        JButton riwayat = menuButton("Riwayat Transaksi", "Laporan penjualan");
        riwayat.addActionListener(e -> new RiwayatFrame().setVisible(true));

        p.add(kasir);
        p.add(produk);
        p.add(riwayat);
        return p;
    }

    private JButton menuButton(String title, String desc) {
        JButton b = new JButton("<html><center><font size=6><b>" + title
                + "</b></font><br><font size=3 color=#6b7280>" + desc + "</font></center></html>");
        b.setBackground(Color.WHITE);
        b.setFocusPainted(false);
        b.setFont(Theme.font(Font.PLAIN, 13));
        b.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER),
                new EmptyBorder(20, 10, 20, 10)));
        b.setCursor(java.awt.Cursor.getPredefinedCursor(java.awt.Cursor.HAND_CURSOR));
        return b;
    }

    private void refreshStats() {
        statProduk.setText(String.valueOf(ProdukService.totalProduk()));
        statTrx.setText(String.valueOf(TransaksiService.jumlah()));
        statPendapatan.setText(RupiahFormatter.format(TransaksiService.totalPendapatan()));
    }
}
