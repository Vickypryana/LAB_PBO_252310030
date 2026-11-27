# Kasir Sehat

Sistem kasir (POS) untuk toko kesehatan / apotek / online shop produk kesehatan.
Dibuat dengan **Java Swing** + **Maven**, cocok dibuka di **Eclipse IDE**.

## Fitur

- **Login** (frame 1) — autentikasi sederhana, akun demo: `admin` / `admin`
- **Dashboard** (frame 2) — statistik produk, jumlah transaksi, pendapatan + menu utama
- **Kasir / POS** (frame 3) — cari produk, tambah ke keranjang, ubah qty, hitung total,
  pembayaran & kembalian, stok otomatis berkurang, cetak struk
- **Kelola Produk** (frame 4) — tambah & hapus produk kesehatan
- **Riwayat Transaksi** (frame 5) — laporan penjualan + detail per transaksi

## Menjalankan di Eclipse

1. `File > Import > Maven > Existing Maven Projects` → pilih folder ini.
2. Tunggu Eclipse mengunduh dependency (Maven).
3. Buka `src/main/java/com/sehatkasir/App.java` → klik kanan → `Run As > Java Application`.

## Menjalankan via terminal

```bash
mvn compile exec:java
```

## Mengumpulkan ke GitHub

```bash
git init
git add .
git commit -m "Kasir Sehat - Ujian Maven UI"
git branch -M main
git remote add origin https://github.com/<username>/<repo>.git
git push -u origin main
```

## Struktur Project

```
src/main/java/com/sehatkasir/
├── App.java                  # entry point
├── model/                    # Produk, CartItem, Transaksi
├── service/                  # ProdukService, TransaksiService (data in-memory)
├── ui/                       # LoginFrame, DashboardFrame, KasirFrame,
│                             # ProdukFrame, RiwayatFrame, Theme
└── util/                     # RupiahFormatter
```
