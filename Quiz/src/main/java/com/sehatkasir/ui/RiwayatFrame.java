package com.sehatkasir.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import com.sehatkasir.model.CartItem;
import com.sehatkasir.model.Transaksi;
import com.sehatkasir.service.TransaksiService;
import com.sehatkasir.util.RupiahFormatter;

public class RiwayatFrame extends JFrame {

    private static final long serialVersionUID = 1L;

	private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Waktu", "Jml Item", "Total", "Bayar", "Kembali"}, 0) {
        @Override
        public boolean isCellEditable(int row, int col) {
            return false;
        }
    };

    private final JTable table = new JTable(model);
    private List<Transaksi> daftar;

    public RiwayatFrame() {
        setTitle("Kasir Sehat - Riwayat Transaksi");
        setSize(860, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBackground(Theme.BG);
        root.setBorder(new EmptyBorder(12, 12, 12, 12));
        setContentPane(root);

        root.add(header(), BorderLayout.NORTH);

        JPanel tengah = new JPanel(new BorderLayout(8, 8));
        tengah.setBackground(Color.WHITE);
        tengah.setBorder(new EmptyBorder(12, 12, 12, 12));
        tengah.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bawah = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 6));
        bawah.setBackground(Color.WHITE);
        JButton detailBtn = Theme.primary("Lihat Detail");
        detailBtn.addActionListener(e -> lihatDetail());
        bawah.add(detailBtn);
        tengah.add(bawah, BorderLayout.SOUTH);

        root.add(tengah, BorderLayout.CENTER);

        table.setRowHeight(24);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        refreshTabel();
    }

    private JPanel header() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Theme.BG);
        JLabel t = new JLabel("Riwayat Transaksi");
        t.setFont(Theme.font(Font.BOLD, 20));
        t.setForeground(Theme.TEXT);
        JButton kembali = Theme.secondary("Kembali");
        kembali.addActionListener(e -> dispose());
        p.add(t, BorderLayout.WEST);
        p.add(kembali, BorderLayout.EAST);
        return p;
    }

    private void refreshTabel() {
        daftar = TransaksiService.getAll();
        model.setRowCount(0);
        for (Transaksi trx : daftar) {
            model.addRow(new Object[]{
                    trx.getId(), trx.getWaktuFormatted(), trx.getItems().size(),
                    RupiahFormatter.format(trx.getTotal()),
                    RupiahFormatter.format(trx.getBayar()),
                    RupiahFormatter.format(trx.getKembalian())});
        }
    }

    private void lihatDetail() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih transaksi dulu.",
                    "Perhatian", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Transaksi trx = daftar.get(row);
        StringBuilder sb = new StringBuilder();
        sb.append("No: ").append(trx.getId())
          .append("   |   ").append(trx.getWaktuFormatted()).append("\n\n");
        for (CartItem item : trx.getItems()) {
            sb.append("- ").append(item.getProduk().getNama())
              .append("  x").append(item.getQty())
              .append("  =  ").append(RupiahFormatter.format(item.getSubtotal()))
              .append("\n");
        }
        sb.append("\nTotal   : ").append(RupiahFormatter.format(trx.getTotal()))
          .append("\nBayar   : ").append(RupiahFormatter.format(trx.getBayar()))
          .append("\nKembali : ").append(RupiahFormatter.format(trx.getKembalian()));

        JOptionPane.showMessageDialog(this, sb.toString(),
                "Detail " + trx.getId(), JOptionPane.INFORMATION_MESSAGE);
    }
}
