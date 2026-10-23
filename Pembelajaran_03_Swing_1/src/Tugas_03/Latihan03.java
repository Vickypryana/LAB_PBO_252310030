package Tugas_03;

import javax.swing.JOptionPane;

public class Latihan03 {
 public static void main(String[] args) {
     Biodata biodata = new Biodata();
     boolean valid = false;

     while (!valid) {
         String fullname = JOptionPane.showInputDialog(null,
                 "Masukan Fullname:", "Form Input Biodata", JOptionPane.QUESTION_MESSAGE);
         if (fullname == null || fullname.trim().isEmpty()) {
             JOptionPane.showMessageDialog(null,
                     "Field fullname tidak boleh kosong", "Error", JOptionPane.ERROR_MESSAGE);
             continue;
         }

         String inputUsia = JOptionPane.showInputDialog(null,
                 "Masukan Usia:", "Form Input Biodata", JOptionPane.QUESTION_MESSAGE);
         if (inputUsia == null || inputUsia.trim().isEmpty()) {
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
         if (alamat == null || alamat.trim().isEmpty()) {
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
         valid = true;
     }
     System.exit(0);
 }
}