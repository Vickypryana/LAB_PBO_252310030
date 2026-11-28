# Diagram Class dan Activity

## Class Diagram

```mermaid
classDiagram
    class AppBukuTel {
        -ArrayList~String~ daftarNama
        -ArrayList~ArrayList~String~~ daftarKontak
        +main(String[] args)
        -isiDataAwal()
        -tambahKontak(nama, alamat, telepon)
        -menuUtama()
        -tampilkanKontak()
        -formTambahKontak()
        -cariKontak()
    }

    class AppLogistik {
        -ArrayList~ArrayList~String~~ daftarPesanan
        -int nomorUrutResi
        +main(String[] args)
        -menuUtama()
        -inputPesanan()
        -inputTeks(pesan) String
        -inputAngka(pesan) Double
        -konfirmasiBatal()
        -trackingPesanan()
        -tampilkanSemuaPesanan()
        -rupiah(nilai) String
    }
```

## Activity Diagram AppBukuTel

```mermaid
flowchart TD
    A([Mulai]) --> B[Isi tiga data kontak awal]
    B --> C[Tampilkan menu buku telepon]
    C --> D{Pilihan}
    D -->|Lihat kontak| E[Tampilkan ArrayList multidimensi]
    D -->|Tambah kontak| F[Input nama, alamat, telepon]
    F --> G[Tambahkan nama ke ArrayList 1D]
    G --> H[Tambahkan data ke ArrayList multidimensi]
    D -->|Cari kontak| I[Input nama yang dicari]
    I --> J[Cari dan tampilkan hasil]
    D -->|Keluar| K{Konfirmasi keluar?}
    E --> C
    H --> C
    J --> C
    K -->|Tidak| C
    K -->|Ya| L([Selesai])
```

## Activity Diagram AppLogistik

```mermaid
flowchart TD
    A([Mulai]) --> B[Tampilkan menu utama]
    B --> C{Pilihan}
    C -->|Input pesanan| D[Input pengirim, penerima, alamat]
    D --> E[Input berat dan jarak]
    E --> F{Input angka valid?}
    F -->|Tidak| G[Dialog Error Info: Masukan angka]
    G --> E
    F -->|Ya| H[Hitung biaya berat dan biaya jarak]
    H --> I[Buat nomor resi dan simpan pesanan]
    I --> J[Tampilkan bukti pesanan]
    C -->|Tracking| K{Sudah ada pesanan?}
    K -->|Belum| L[Tampilkan informasi belum ada pesanan]
    K -->|Sudah| M[Input nomor resi]
    M --> N{Resi ditemukan?}
    N -->|Tidak| O[Dialog Error Info: Data tidak ditemukan]
    N -->|Ya| P[Tampilkan detail dan status]
    C -->|Lihat semua| Q[Tampilkan seluruh pesanan]
    C -->|Keluar| R{Konfirmasi keluar?}
    R -->|Tidak| B
    R -->|Ya| S([Selesai])
    J --> B
    L --> B
    O --> B
    P --> B
    Q --> B
```
