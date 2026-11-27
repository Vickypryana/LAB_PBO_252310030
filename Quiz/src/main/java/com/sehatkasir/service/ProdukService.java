package com.sehatkasir.service;

import java.util.ArrayList;
import java.util.List;

import com.sehatkasir.model.Produk;

public final class ProdukService {

    private static final List<Produk> DAFTAR = new ArrayList<>();
    private static int nextId = 1;

    static {
        // Data awal produk kesehatan
        tambah(new Produk("Paracetamol 500mg (strip)", "Obat", 5000, 100));
        tambah(new Produk("Vitamin C 1000mg", "Vitamin", 35000, 60));
        tambah(new Produk("Masker Medis (box 50 pcs)", "Alat Kesehatan", 45000, 40));
        tambah(new Produk("Hand Sanitizer 500ml", "Alat Kesehatan", 28000, 55));
        tambah(new Produk("Minyak Kayu Putih 60ml", "Obat Herbal", 22000, 70));
        tambah(new Produk("Tolak Angin Cair", "Obat Herbal", 5000, 150));
        tambah(new Produk("Betadine 30ml", "Obat", 15000, 45));
        tambah(new Produk("Termometer Digital", "Alat Kesehatan", 65000, 25));
        tambah(new Produk("Susu Formula Nutrisi 400g", "Nutrisi", 78000, 30));
        tambah(new Produk("Plester Luka (box)", "Alat Kesehatan", 12000, 80));
    }

    private ProdukService() {
    }

    public static synchronized Produk tambah(Produk p) {
        p.setId(nextId++);
        DAFTAR.add(p);
        return p;
    }

    public static List<Produk> getAll() {
        return new ArrayList<>(DAFTAR);
    }

    public static Produk findById(int id) {
        for (Produk p : DAFTAR) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public static boolean hapus(int id) {
        return DAFTAR.removeIf(p -> p.getId() == id);
    }

    public static int totalProduk() {
        return DAFTAR.size();
    }

    public static void kurangiStok(int id, int qty) {
        Produk p = findById(id);
        if (p != null) {
            p.setStok(p.getStok() - qty);
        }
    }
}
