package com.ibk.pbo.Pembelajaran;

import java.util.ArrayList;
import java.util.Locale;
import javax.swing.JOptionPane;

public class AppLogistik {
    private static final ArrayList<ArrayList<String>> daftarPesanan = new ArrayList<>();
    private static int nomorUrutResi = 1;

    public static void main(String[] args) {
        menuUtama();
    }

    private static void menuUtama() {
        while (true) {
            String[] pilihan = {"Input Pesanan", "Tracking Pesanan", "Lihat Semua Pesanan", "Keluar"};
            int pilih = JOptionPane.showOptionDialog(
                    null,
                    "SISTEM LOGISTIK PT. XYZ",
                    "Menu Utama",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    pilihan,
                    pilihan[0]);

            switch (pilih) {
                case 0 -> inputPesanan();
                case 1 -> trackingPesanan();
                case 2 -> tampilkanSemuaPesanan();
                default -> {
                    int konfirmasi = JOptionPane.showConfirmDialog(
                            null, "Apakah anda ingin keluar?", "Konfirmasi Keluar",
                            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

                    if (konfirmasi == JOptionPane.YES_OPTION || konfirmasi == JOptionPane.CLOSED_OPTION) {
                        JOptionPane.showMessageDialog(null, "Program selesai.");
                        return;
                    }
                }
            }
        }
    }

    private static void inputPesanan() {
        String pengirim = inputTeks("Masukkan nama pengirim:");
        if (pengirim == null) return;

        String penerima = inputTeks("Masukkan nama penerima:");
        if (penerima == null) return;

        String alamat = inputTeks("Masukkan alamat tujuan:");
        if (alamat == null) return;

        Double berat = inputAngka("Masukkan berat barang (gram):");
        if (berat == null) return;

        Double jarak = inputAngka("Masukkan jarak pengiriman (km):");
        if (jarak == null) return;

        if (berat <= 0 || jarak <= 0) {
            JOptionPane.showMessageDialog(null, "Berat dan jarak harus lebih dari 0.",
                    "Error Info", JOptionPane.ERROR_MESSAGE);
            return;
        }

        long biayaBerat = (long) Math.ceil(berat / 100.0) * 5000L;
        long biayaJarak = (long) Math.ceil(jarak / 10.0) * 8000L;
        long totalBiaya = biayaBerat + biayaJarak;

        String nomorResi = String.format("XYZ%06d", nomorUrutResi++);

        ArrayList<String> pesanan = new ArrayList<>();
        pesanan.add(nomorResi);
        pesanan.add(pengirim);
        pesanan.add(penerima);
        pesanan.add(alamat);
        pesanan.add(String.valueOf(berat));
        pesanan.add(String.valueOf(jarak));
        pesanan.add(String.valueOf(totalBiaya));
        pesanan.add("Pesanan diterima");

        daftarPesanan.add(pesanan);

        String ringkasan = "PESANAN BERHASIL DISIMPAN\n\n"
                + "Nomor Resi : " + nomorResi + "\n"
                + "Pengirim   : " + pengirim + "\n"
                + "Penerima   : " + penerima + "\n"
                + "Alamat     : " + alamat + "\n"
                + "Berat      : " + formatAngka(berat) + " gram\n"
                + "Jarak      : " + formatAngka(jarak) + " km\n"
                + "Biaya berat: " + rupiah(biayaBerat) + "\n"
                + "Biaya jarak: " + rupiah(biayaJarak) + "\n"
                + "Total biaya: " + rupiah(totalBiaya) + "\n\n"
                + "Simpan nomor resi untuk melakukan tracking.";
        JOptionPane.showMessageDialog(null, ringkasan, "Bukti Pesanan",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private static String inputTeks(String pesan) {
        while (true) {
            String nilai = JOptionPane.showInputDialog(null, pesan);
            if (nilai == null) {
                konfirmasiBatal();
                return null;
            }
            nilai = nilai.trim();
            if (!nilai.isEmpty()) return nilai;
            JOptionPane.showMessageDialog(null, "Input tidak boleh kosong.",
                    "Error Info", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static Double inputAngka(String pesan) {
        while (true) {
            String nilai = JOptionPane.showInputDialog(null, pesan);
            if (nilai == null) {
                konfirmasiBatal();
                return null;
            }

            try {
                double angka = Double.parseDouble(nilai.trim().replace(',', '.'));
                return angka;
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Masukan angka.",
                        "Error Info", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private static void konfirmasiBatal() {
        int pilihan = JOptionPane.showConfirmDialog(
                null, "Apakah anda ingin keluar?", "Konfirmasi Keluar",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

        if (pilihan == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(null, "Program selesai.");
            System.exit(0);
        }
    }

    private static void trackingPesanan() {
        if (daftarPesanan.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "Belum melakukan input pesanan. Silakan input pesanan terlebih dahulu.",
                    "Informasi", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String nomorResi = JOptionPane.showInputDialog(null, "Masukkan nomor resi:");
        if (nomorResi == null) {
            konfirmasiBatal();
            return;
        }

        nomorResi = nomorResi.trim();
        for (ArrayList<String> pesanan : daftarPesanan) {
            if (pesanan.get(0).equalsIgnoreCase(nomorResi)) {
                String detail = "DATA TRACKING PESANAN\n\n"
                        + "Nomor Resi : " + pesanan.get(0) + "\n"
                        + "Pengirim   : " + pesanan.get(1) + "\n"
                        + "Penerima   : " + pesanan.get(2) + "\n"
                        + "Alamat     : " + pesanan.get(3) + "\n"
                        + "Berat      : " + pesanan.get(4) + " gram\n"
                        + "Jarak      : " + pesanan.get(5) + " km\n"
                        + "Biaya      : " + rupiah(Long.parseLong(pesanan.get(6))) + "\n"
                        + "Status     : " + pesanan.get(7);
                JOptionPane.showMessageDialog(null, detail, "Tracking",
                        JOptionPane.INFORMATION_MESSAGE);
                return;
            }
        }

        JOptionPane.showMessageDialog(null, "Data tidak ditemukan.",
                "Error Info", JOptionPane.ERROR_MESSAGE);
    }

    private static void tampilkanSemuaPesanan() {
        if (daftarPesanan.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Belum ada pesanan.");
            return;
        }

        StringBuilder hasil = new StringBuilder("DAFTAR PESANAN\n\n");
        for (ArrayList<String> p : daftarPesanan) {
            hasil.append("Resi: ").append(p.get(0))
                 .append("\nPengirim: ").append(p.get(1))
                 .append("\nPenerima: ").append(p.get(2))
                 .append("\nTotal biaya: ").append(rupiah(Long.parseLong(p.get(6))))
                 .append("\nStatus: ").append(p.get(7))
                 .append("\n------------------------------\n");
        }
        JOptionPane.showMessageDialog(null, hasil.toString(), "Semua Pesanan",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private static String rupiah(long nilai) {
        return String.format(Locale.forLanguageTag("id-ID"), "Rp%,d", nilai)
                .replace(',', '.');
    }

    private static String formatAngka(double nilai) {
        if (nilai == Math.floor(nilai)) return String.valueOf((long) nilai);
        return String.valueOf(nilai);
    }
}
