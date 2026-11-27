package com.sehatkasir.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.RowFilter;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.TableModelEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import com.sehatkasir.model.CartItem;
import com.sehatkasir.model.Produk;
import com.sehatkasir.model.Transaksi;
import com.sehatkasir.service.ProdukService;
import com.sehatkasir.service.TransaksiService;
import com.sehatkasir.util.RupiahFormatter;

public class KasirFrame extends JFrame {

    private static final long serialVersionUID = 1L;

	private final DefaultTableModel produkModel = new DefaultTableModel(
            new String[]{"ID", "Nama", "Kategori", "Harga", "Stok"}, 0) {
        @Override
        public boolean isCellEditable(int row, int col) {
            return false;
        }
    };

    private final DefaultTableModel cartModel = new DefaultTableModel(
            new String[]{"ID", "Nama", "Harga", "Qty", "Subtotal"}, 0) {
        @Override
        public boolean isCellEditable(int row, int col) {
            return col == 3;
        }
    };

    private final JTable tabelProduk = new JTable(produkModel);
    private final JTable tabelCart = new JTable(cartModel);
    private final List<CartItem> cart = new ArrayList<>();

    private final JLabel totalLabel = new JLabel();
    private final JTextField bayarField = new JTextField(10);
    private final JLabel kembalianLabel = new JLabel();

    private double total = 0;
    private boolean updating = false;

    public KasirFrame() {
        setTitle("Kasir Sehat - Kasir (POS)");
        setSize(1000, 600);
        setMinimumSize(new Dimension(900, 560));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBackground(Theme.BG);
        root.setBorder(new EmptyBorder(12, 12, 12, 12));
        setContentPane(root);

        root.add(header(), BorderLayout.NORTH);
        root.add(body(), BorderLayout.CENTER);

        refreshTabelProduk();
        refreshTotal();

        // Reaksi ketika kolom Qty di keranjang diedit langsung
        cartModel.addTableModelListener(e -> {
            if (updating || e.getType() != TableModelEvent.UPDATE || e.getColumn() != 3) {
                return;
            }
            int row = e.getFirstRow();
            CartItem item = cart.get(row);
            try {
                int qty = Integer.parseInt(cartModel.getValueAt(row, 3).toString().trim());
                if (qty < 1) {
                    throw new NumberFormatException();
                }
                if (qty > item.getProduk().getStok()) {
                    warning("Stok tidak mencukupi (stok: " + item.getProduk().getStok() + ").");
                    updating = true;
                    cartModel.setValueAt(item.getQty(), row, 3);
                    updating = false;
                    return;
                }
                item.setQty(qty);
                updating = true;
                cartModel.setValueAt(RupiahFormatter.format(item.getSubtotal()), row, 4);
                updating = false;
                refreshTotal();
            } catch (NumberFormatException ex) {
                updating = true;
                cartModel.setValueAt(item.getQty(), row, 3);
                updating = false;
            }
        });

        bayarField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                refreshKembalian();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                refreshKembalian();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                refreshKembalian();
            }
        });
    }

    private JPanel header() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Theme.BG);
        JLabel t = new JLabel("Kasir / Point of Sale");
        t.setFont(Theme.font(Font.BOLD, 20));
        t.setForeground(Theme.TEXT);
        JButton kembali = Theme.secondary("Kembali");
        kembali.addActionListener(e -> dispose());
        p.add(t, BorderLayout.WEST);
        p.add(kembali, BorderLayout.EAST);
        return p;
    }

    private JSplitPane body() {
        // ---- Panel kiri: daftar produk ----
        JPanel kiri = new JPanel(new BorderLayout(8, 8));
        kiri.setBackground(Color.WHITE);
        kiri.setBorder(new EmptyBorder(12, 12, 12, 12));

        JLabel judulKiri = new JLabel("Daftar Produk");
        judulKiri.setFont(Theme.font(Font.BOLD, 16));
        judulKiri.setForeground(Theme.TEXT);

        JTextField cariField = new JTextField();
        cariField.setToolTipText("Cari nama / kategori produk");
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(produkModel);
        tabelProduk.setRowSorter(sorter);
        tabelProduk.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabelProduk.setRowHeight(24);
        cariField.getDocument().addDocumentListener(new DocumentListener() {
            private void filter() {
                String teks = cariField.getText().trim();
                if (teks.isEmpty()) {
                    sorter.setRowFilter(null);
                } else {
                    sorter.setRowFilter(RowFilter.regexFilter("(?i)" + Pattern.quote(teks)));
                }
            }

            @Override
            public void insertUpdate(DocumentEvent e) {
                filter();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                filter();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                filter();
            }
        });

        JButton tambahBtn = Theme.primary("Tambah ke Keranjang");
        tambahBtn.addActionListener(e -> tambahKeCart());

        JPanel atasKiri = new JPanel(new BorderLayout(8, 8));
        atasKiri.setBackground(Color.WHITE);
        atasKiri.add(judulKiri, BorderLayout.WEST);
        atasKiri.add(cariField, BorderLayout.CENTER);

        kiri.add(atasKiri, BorderLayout.NORTH);
        kiri.add(new JScrollPane(tabelProduk), BorderLayout.CENTER);
        kiri.add(tambahBtn, BorderLayout.SOUTH);

        // ---- Panel kanan: keranjang & pembayaran ----
        JPanel kanan = new JPanel(new BorderLayout(8, 8));
        kanan.setBackground(Color.WHITE);
        kanan.setBorder(new EmptyBorder(12, 12, 12, 12));

        JLabel judulKanan = new JLabel("Keranjang Belanja");
        judulKanan.setFont(Theme.font(Font.BOLD, 16));
        judulKanan.setForeground(Theme.TEXT);
        tabelCart.setRowHeight(24);
        tabelCart.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JPanel bayarPanel = new JPanel(new GridLayout(3, 2, 8, 8));
        bayarPanel.setBackground(Color.WHITE);
        bayarPanel.setBorder(new EmptyBorder(8, 0, 8, 0));

        JLabel l1 = new JLabel("Total");
        l1.setFont(Theme.font(Font.BOLD, 14));
        totalLabel.setFont(Theme.font(Font.BOLD, 18));
        totalLabel.setForeground(Theme.PRIMARY);
        JLabel l2 = new JLabel("Uang Bayar");
        l2.setFont(Theme.font(Font.BOLD, 14));
        JLabel l3 = new JLabel("Kembalian");
        l3.setFont(Theme.font(Font.BOLD, 14));
        kembalianLabel.setFont(Theme.font(Font.BOLD, 18));
        kembalianLabel.setForeground(new Color(37, 99, 235));

        bayarPanel.add(l1);
        bayarPanel.add(totalLabel);
        bayarPanel.add(l2);
        bayarPanel.add(bayarField);
        bayarPanel.add(l3);
        bayarPanel.add(kembalianLabel);

        JButton bayarBtn = Theme.primary("Bayar");
        bayarBtn.addActionListener(e -> prosesBayar());
        JButton hapusBtn = Theme.secondary("Hapus Item");
        hapusBtn.addActionListener(e -> hapusItemCart());
        JButton bersihkanBtn = Theme.secondary("Bersihkan");
        bersihkanBtn.addActionListener(e -> bersihkanCart());

        JPanel tombolKanan = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        tombolKanan.setBackground(Color.WHITE);
        tombolKanan.add(bersihkanBtn);
        tombolKanan.add(hapusBtn);
        tombolKanan.add(bayarBtn);

        JPanel southKanan = new JPanel(new BorderLayout(8, 8));
        southKanan.setBackground(Color.WHITE);
        southKanan.add(bayarPanel, BorderLayout.CENTER);
        southKanan.add(tombolKanan, BorderLayout.SOUTH);

        kanan.add(judulKanan, BorderLayout.NORTH);
        kanan.add(new JScrollPane(tabelCart), BorderLayout.CENTER);
        kanan.add(southKanan, BorderLayout.SOUTH);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, kiri, kanan);
        split.setResizeWeight(0.55);
        split.setBorder(null);
        return split;
    }

    private void refreshTabelProduk() {
        produkModel.setRowCount(0);
        for (Produk p : ProdukService.getAll()) {
            produkModel.addRow(new Object[]{
                    p.getId(), p.getNama(), p.getKategori(),
                    RupiahFormatter.format(p.getHarga()), p.getStok()});
        }
    }

    private CartItem findCartItem(int produkId) {
        for (CartItem item : cart) {
            if (item.getProduk().getId() == produkId) {
                return item;
            }
        }
        return null;
    }

    private void tambahKeCart() {
        int viewRow = tabelProduk.getSelectedRow();
        if (viewRow < 0) {
            warning("Pilih produk terlebih dahulu.");
            return;
        }
        int row = tabelProduk.convertRowIndexToModel(viewRow);
        int id = (Integer) produkModel.getValueAt(row, 0);
        Produk p = ProdukService.findById(id);
        if (p == null) {
            return;
        }
        CartItem existing = findCartItem(id);
        int qtyBaru = (existing == null) ? 1 : existing.getQty() + 1;
        if (qtyBaru > p.getStok()) {
            warning("Stok "" + p.getNama() + "" tidak mencukupi (stok: " + p.getStok() + ").");
            return;
        }
        updating = true;
        if (existing == null) {
            cart.add(new CartItem(p, 1));
            cartModel.addRow(new Object[]{
                    p.getId(), p.getNama(), RupiahFormatter.format(p.getHarga()),
                    1, RupiahFormatter.format(p.getHarga())});
        } else {
            existing.setQty(qtyBaru);
            int r = cart.indexOf(existing);
            cartModel.setValueAt(qtyBaru, r, 3);
            cartModel.setValueAt(RupiahFormatter.format(existing.getSubtotal()), r, 4);
        }
        updating = false;
        refreshTotal();
    }

    private void hapusItemCart() {
        int row = tabelCart.getSelectedRow();
        if (row < 0) {
            warning("Pilih item keranjang yang mau dihapus.");
            return;
        }
        cart.remove(row);
        cartModel.removeRow(row);
        refreshTotal();
    }

    private void bersihkanCart() {
        cart.clear();
        cartModel.setRowCount(0);
        bayarField.setText("");
        refreshTotal();
    }

    private void refreshTotal() {
        total = 0;
        for (CartItem item : cart) {
            total += item.getSubtotal();
        }
        totalLabel.setText(RupiahFormatter.format(total));
        refreshKembalian();
    }

    private void refreshKembalian() {
        double bayar = parseUang(bayarField.getText());
        double kembali = bayar - total;
        kembalianLabel.setText(kembali >= 0 ? RupiahFormatter.format(kembali) : "-");
    }

    private void prosesBayar() {
        if (cart.isEmpty()) {
            warning("Keranjang masih kosong.");
            return;
        }
        double bayar = parseUang(bayarField.getText());
        if (bayar < total) {
            warning("Uang pembayaran kurang dari total belanja.");
            return;
        }
        double kembali = bayar - total;

        StringBuilder sb = new StringBuilder();
        for (CartItem item : cart) {
            ProdukService.kurangiStok(item.getProduk().getId(), item.getQty());
            sb.append("- ").append(item.getProduk().getNama())
              .append("  x").append(item.getQty())
              .append("  =  ").append(RupiahFormatter.format(item.getSubtotal()))
              .append("\n");
        }

        Transaksi trx = new Transaksi(new ArrayList<>(cart), total, bayar, kembali);
        TransaksiService.catat(trx);

        JOptionPane.showMessageDialog(this,
                "Pembayaran berhasil!\n\n"
                        + "No. Transaksi : " + trx.getId() + "\n"
                        + "Waktu         : " + trx.getWaktuFormatted() + "\n\n"
                        + sb
                        + "------------------------------\n"
                        + "Total   : " + RupiahFormatter.format(total) + "\n"
                        + "Bayar   : " + RupiahFormatter.format(bayar) + "\n"
                        + "Kembali : " + RupiahFormatter.format(kembali),
                "Struk Kasir Sehat", JOptionPane.INFORMATION_MESSAGE);

        bersihkanCart();
        refreshTabelProduk();
    }

    private static double parseUang(String s) {
        if (s == null) {
            return 0;
        }
        String clean = s.replaceAll("[^0-9]", "");
        if (clean.isEmpty()) {
            return 0;
        }
        try {
            return Double.parseDouble(clean);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private void warning(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Perhatian", JOptionPane.WARNING_MESSAGE);
    }
}
