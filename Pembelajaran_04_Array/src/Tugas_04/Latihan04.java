package Tugas_04;

import javax.swing.JOptionPane;

public class Latihan04 {
    public static void main(String[] args) {
        String inputJumlah = JOptionPane.showInputDialog(null,
                "Masukan jumlah array:", "Input", JOptionPane.QUESTION_MESSAGE);
        int jumlah = Integer.parseInt(inputJumlah);

        int[] nilai = new int[jumlah];

        for (int i = 0; i < jumlah; i++) {
            String angka = JOptionPane.showInputDialog(null,
                    "Masukan angka:", "Data array ke-" + i, JOptionPane.QUESTION_MESSAGE);
            nilai[i] = Integer.parseInt(angka);
        }

        int terbesar = nilai[0];
        int terkecil = nilai[0];
        for (int i = 1; i < jumlah; i++) {
            if (nilai[i] > terbesar) terbesar = nilai[i];
            if (nilai[i] < terkecil) terkecil = nilai[i];
        }

        String output = "";
        for (int i = 0; i < jumlah; i++) {
            output += "x[" + i + "]=" + nilai[i] + "\n";
        }
        output += "Nilai terbesar adalah " + terbesar + "\n";
        output += "Nilai terkecil adalah " + terkecil;

        JOptionPane.showMessageDialog(null, output, "Output Array",
                JOptionPane.INFORMATION_MESSAGE);
    }
}