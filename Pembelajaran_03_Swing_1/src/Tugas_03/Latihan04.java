package Tugas_03;

import javax.swing.JOptionPane;

public class Latihan04 {
 public static void main(String[] args) {
     Biodata biodata = new Biodata();

     while (true) {
         String fullname = JOptionPane.showInputDialog(null,
                 "Masukan Fullname:", "Form Input Biodata", JOptionPane.QUESTION_MESSAGE);
         if (isCancel(fullname)) continue;

         if (fullname.trim().isEmpty()) {
             JOptionPane.showMessageDialog(null,
                     "Field fullname tidak boleh kosong", "Error", JOptionPane.ERROR_MESSAGE);
             continue;
         }

         String inputUsia = JOptionPane.showInputDialog(null,
                 "Masukan Usia:", "Form Input Biodata", JOptionPane.QUESTION_MESSAGE);
         if (isCancel(inputUsia)) continue;

         if (inputUsia.trim().isEmpty()) {
             JOptionPane.showMessageDialog(null,
                     "Field usia tidak boleh kosong", "Error", JOptionPane.ERROR_MESSAGE);
             continue;
         }
         int usia;
         try {
             usia = Integer.parseInt(inputUsia.trim());
         } catch (NumberFormatException e) {
             JOptionPane.showMessageDialog(null,
                     "Isian usia harus angka", "Error", JOptionPane.ERROR_MESSAGE);
             continue;
         }

         String alamat = JOptionPane.showInputDialog(null,
                 "Masukan Alamat:", "Form Input Biodata", JOptionPane.QUESTION_MESSAGE);
         if (isCancel(alamat)) continue;

         if (alamat.trim().isEmpty()) {
             JOptionPane.showMessageDialog(null,
                     "Field alamat tidak boleh kosong", "Error", JOptionPane.ERROR_MESSAGE);
             continue;
         }
         if (alamat.trim().length() < 10) {
             JOptionPane.showMessageDialog(null,
                     "Masukan alamat minimum 10 karakter", "Warning", JOptionPane.WARNING_MESSAGE);
             continue;
         }

         biodata.setBiodata(fullname, usia, alamat);
         JOptionPane.showMessageDialog(null,
                 "Fullname : " + biodata.getFullname()
               + "\nUsia     : " + biodata.getUsia()
               + "\nAlamat   : " + biodata.getAlamat(),
                 "Data Biodata", JOptionPane.INFORMATION_MESSAGE);

         int keluar = JOptionPane.showConfirmDialog(null,
                 "Apakah anda ingin keluar ?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
         if (keluar == JOptionPane.YES_OPTION) {
             System.exit(0);
         }
     }
 }

 private static boolean isCancel(String input) {
     if (input != null) return false;
     int pilih = JOptionPane.showConfirmDialog(null,
             "Apakah anda ingin keluar ?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
     if (pilih == JOptionPane.YES_OPTION) {
         System.exit(0);
     }
     return true;
 }
}

// Start → input Fullname → cek Cancel → cek kosong → input Usia → cek Cancel
// → cek kosong/angka → input Alamat → cek Cancel → cek kosong/10 karakter
// → tampilkan info → klik OK → konfirmasi keluar (Yes = End, No = kembali ke form Fullname).