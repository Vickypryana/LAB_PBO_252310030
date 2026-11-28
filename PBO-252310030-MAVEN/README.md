# PBO-252310030-MAVEN

Project Maven Java untuk tugas PBO. Package:
`com.ibk.pbo.Pembelajaran`

## Isi project
- `AppBukuTel.java`: buku telepon menggunakan `ArrayList<String>` satu dimensi dan `ArrayList<ArrayList<String>>` multidimensi.
- `AppLogistik.java`: input pesanan, kalkulasi ongkir, nomor resi, tracking, dan validasi dengan `JOptionPane`.
- `diagram/Diagram.md`: Class Diagram dan Activity Diagram (Mermaid).

## Cara membuka di Eclipse
1. Ekstrak ZIP.
2. Buka Eclipse, pilih **File > Import**.
3. Pilih **Maven > Existing Maven Projects**, lalu Next.
4. Browse ke folder `PBO-252310030-MAVEN` hasil ekstrak.
5. Pastikan `pom.xml` terdeteksi, lalu klik Finish.
6. Jika diperlukan, klik kanan project > **Maven > Update Project**.
7. Buka package `com.ibk.pbo.Pembelajaran`.
8. Jalankan `AppBukuTel.java` atau `AppLogistik.java` dengan **Run As > Java Application**.

## Ketentuan biaya logistik yang diterapkan
- Berat: `ceil(berat dalam gram / 100) x Rp5.000`.
- Jarak: `ceil(jarak dalam km / 10) x Rp8.000`.
- Total biaya = biaya berat + biaya jarak.

Contoh: berat 250 gram dan jarak 25 km menghasilkan biaya berat Rp15.000 + biaya jarak Rp24.000 = **Rp39.000**.

## Catatan
Data pesanan disimpan di ArrayList selama aplikasi berjalan. Data tidak disimpan permanen ke database atau file.
