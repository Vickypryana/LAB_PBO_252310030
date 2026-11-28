package com.ibk.pbo.Pembelajaran;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class AppBukuTel {

    private static final ArrayList<String> daftarNama = new ArrayList<>();

    private static final ArrayList<ArrayList<String>> daftarKontak = new ArrayList<>();

    public static void main(String[] args) {
        isiDataAwal();
        menuUtama();
    }

    private static void isiDataAwal() {
        tambahKontak("Septian Cahyadi", "Dramaga cantik residence II, Bogor", "+62 899-9506-210");
        tambahKontak("Isnan Mulia", "Jl. Manunggal, Bogor", "+62 819-3208-0875");
        tambahKontak("Edi Nurachmand", "Taman Cimanggu Permai, Bogor", "+62 856-9380-0384");
    }

    private static void tambahKontak(String nama, String alamat, String telepon) {
        daftarNama.add(nama);

        ArrayList<String> data = new ArrayList<>();
        data.add(nama);
        data.add(alamat);
        data.add(telepon);
        daftarKontak.add(data);
    }

    private static void menuUtama() {
        while (true) {
            String[] pilihan = {"Lihat Semua Kontak", "Tambah Kontak", "Cari Kontak", "Keluar"};
            int pilih = JOptionPane.showOptionDialog(
                    null,
                    "APLIKASI BUKU TELEPON",
                    "Buku Telepon",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    pilihan,
                    pilihan[0]);

            if (pilih == 0) {
                tampilkanKontak();
            } else if (pilih == 1) {
                formTambahKontak();
            } else if (pilih == 2) {
                cariKontak();
            } else {
                int konfirmasi = JOptionPane.showConfirmDialog(
                        null, "Apakah Anda ingin keluar?", "Konfirmasi",
                        JOptionPane.YES_NO_OPTION);
                if (konfirmasi == JOptionPane.YES_OPTION || konfirmasi == JOptionPane.CLOSED_OPTION) {
                    JOptionPane.showMessageDialog(null, "Program selesai.");
                    return;
                }
            }
        }
    }

    private static void tampilkanKontak() {
        if (daftarKontak.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Belum ada kontak.");
            return;
        }

        StringBuilder hasil = new StringBuilder("DAFTAR BUKU TELEPON\n\n");
        hasil.append(String.format("%-22s | %-42s | %s%n", "Nama Lengkap", "Alamat", "No. Telepon"));
        hasil.append("---------------------------------------------------------------------------------------------\n");

        for (ArrayList<String> kontak : daftarKontak) {
            hasil.append(String.format("%-22s | %-42s | %s%n",
                    kontak.get(0), kontak.get(1), kontak.get(2)));
        }

        JOptionPane.showMessageDialog(null, hasil.toString(), "Daftar Kontak",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private static void formTambahKontak() {
        String nama = JOptionPane.showInputDialog(null, "Masukkan nama lengkap:");
        if (nama == null) return;
        nama = nama.trim();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nama tidak boleh kosong.");
            return;
        }

        String alamat = JOptionPane.showInputDialog(null, "Masukkan alamat:");
        if (alamat == null) return;
        alamat = alamat.trim();
        if (alamat.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Alamat tidak boleh kosong.");
            return;
        }

        String telepon = JOptionPane.showInputDialog(null, "Masukkan nomor telepon:");
        if (telepon == null) return;
        telepon = telepon.trim();
        if (telepon.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nomor telepon tidak boleh kosong.");
            return;
        }

        tambahKontak(nama, alamat, telepon);
        JOptionPane.showMessageDialog(null, "Kontak berhasil ditambahkan.");
    }

    private static void cariKontak() {
        String kataKunci = JOptionPane.showInputDialog(null, "Masukkan nama yang dicari:");
        if (kataKunci == null) return;

        StringBuilder hasil = new StringBuilder();
        String kunci = kataKunci.trim().toLowerCase();

        for (ArrayList<String> kontak : daftarKontak) {
            if (kontak.get(0).toLowerCase().contains(kunci)) {
                hasil.append("Nama: ").append(kontak.get(0))
                     .append("\nAlamat: ").append(kontak.get(1))
                     .append("\nNo. Telepon: ").append(kontak.get(2))
                     .append("\n\n");
            }
        }

        if (hasil.length() == 0) {
            JOptionPane.showMessageDialog(null, "Kontak tidak ditemukan.");
        } else {
            JOptionPane.showMessageDialog(null, hasil.toString(), "Hasil Pencarian",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
