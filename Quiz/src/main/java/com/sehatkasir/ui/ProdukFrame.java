package com.sehatkasir.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import com.sehatkasir.model.Produk;
import com.sehatkasir.service.ProdukService;
import com.sehatkasir.util.RupiahFormatter;

public class ProdukFrame extends JFrame {

    private static final long serialVersionUID = 1L;

	private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Nama", "Kategori", "Harga", "Stok"}, 0) {
        @Override
        public boolean isCellEditable(int row, int col) {
            return false;
        }
    };

    private final JTable table = new JTable(model);
    private final JTextField namaField = new JTextField(14);
    private final JComboBox<String> kategoriCombo = new JComboBox<>(
            new String[]{"Obat", "Vitamin", "Obat Herbal", "Alat Kesehatan", "Nutrisi"});
    private final JTextField hargaField = new JTextField(8);
    private final JTextField stokField = new JTextField(5);

    public ProdukFrame() {
        setTitle("Kasir Sehat - Kelola Produk");
        setSize(820, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBackground(Theme.BG);
        root.setBorder(new EmptyBorder(12, 12, 12, 12));
        setContentPane(root);

        root.add(header(), BorderLayout.NORTH);
        root.add(formPanel(), BorderLayout.CENTER);

        table.setRowHeight(24);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        refreshTabel();
    }

    private JPanel header() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Theme.BG);
        JLabel t = new JLabel("Kelola Produk");
        t.setFont(Theme.font(Font.BOLD, 20));
        t.setForeground(Theme.TEXT);
        JButton kembali = Theme.secondary("Kembali");
        kembali.addActionListener(e -> dispose());
        p.add(t, BorderLayout.WEST);
        p.add(kembali, BorderLayout.EAST);
        return p;
    }

    private JPanel formPanel() {
        JPanel p = new JPanel(new BorderLayout(8, 8));
        p.setBackground(Color.WHITE);
        p.setBorder(new EmptyBorder(12, 12, 12, 12));

        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createTitledBorder("Tambah Produk Baru"));

        JButton tambahBtn = Theme.primary("Tambah Produk");
        tambahBtn.addActionListener(e -> tambahProduk());

        form.add(new JLabel("Nama"));
        form.add(namaField);
        form.add(new JLabel("Kategori"));
        form.add(kategoriCombo);
        form.add(new JLabel("Harga (Rp)"));
        form.add(hargaField);
        form.add(new JLabel("Stok"));
        form.add(stokField);
        form.add(tambahBtn);

        JPanel bawah = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 6));
        bawah.setBackground(Color.WHITE);
        JButton hapusBtn = Theme.danger("Hapus Produk Terpilih");
        hapusBtn.addActionListener(e -> hapusProduk());
        bawah.add(hapusBtn);

        p.add(form, BorderLayout.NORTH);
        p.add(new JScrollPane(table), BorderLayout.CENTER);
        p.add(bawah, BorderLayout.SOUTH);
        return p;
    }

    private void refreshTabel() {
        model.setRowCount(0);
        for (Produk prod : ProdukService.getAll()) {
            model.addRow(new Object[]{
                    prod.getId(), prod.getNama(), prod.getKategori(),
                    RupiahFormatter.format(prod.getHarga()), prod.getStok()});
        }
    }

    private void tambahProduk() {
        String nama = namaField.getText().trim();
        String kategori = (String) kategoriCombo.getSelectedItem();
        try {
            double harga = Double.parseDouble(hargaField.getText().trim());
            int stok = Integer.parseInt(stokField.getText().trim());
            if (nama.isEmpty()) {
                throw new IllegalArgumentException("Nama produk tidak boleh kosong.");
            }
            if (harga <= 0 || stok < 0) {
                throw new IllegalArgumentException("Harga harus > 0 dan stok >= 0.");
            }
            ProdukService.tambah(new Produk(nama, kategori, harga, stok));
            namaField.setText("");
            hargaField.setText("");
            stokField.setText("");
            refreshTabel();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Harga dan stok harus berupa angka.",
                    "Input salah", JOptionPane.WARNING_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Input salah", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void hapusProduk() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih produk yang mau dihapus.",
                    "Perhatian", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int id = (Integer) model.getValueAt(row, 0);
        int konfirmasi = JOptionPane.showConfirmDialog(this,
                "Yakin hapus produk "" + model.getValueAt(row, 1) + ""?",
                "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (konfirmasi == JOptionPane.YES_OPTION) {
            ProdukService.hapus(id);
            refreshTabel();
        }
    }
}
