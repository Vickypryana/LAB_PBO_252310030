package Tugas_04;

import javax.swing.JOptionPane;
import java.util.ArrayList;

public class Latihan09 {
    public static void main(String[] args) {
        String inputJumlah = JOptionPane.showInputDialog(null,
                "Masukan jumlah array:", "Input", JOptionPane.QUESTION_MESSAGE);
        int jumlah = Integer.parseInt(inputJumlah);

        ArrayList<Integer> nilai = new ArrayList<>();

        for (int i = 0; i < jumlah; i++) {
            String angka = JOptionPane.showInputDialog(null,
                    "Masukan angka:", "Data array ke-" + i, JOptionPane.QUESTION_MESSAGE);
            nilai.add(Integer.parseInt(angka));
        }

        int terbesar = nilai.get(0);
        int terkecil = nilai.get(0);
        for (int i = 1; i < nilai.size(); i++) {
            if (nilai.get(i) > terbesar) terbesar = nilai.get(i);
            if (nilai.get(i) < terkecil) terkecil = nilai.get(i);
        }

        String output = "";
        for (int i = 0; i < nilai.size(); i++) {
            output += "x[" + i + "]=" + nilai.get(i) + "\n";
        }
        output += "Nilai terbesar adalah " + terbesar + "\n";
        output += "Nilai terkecil adalah " + terkecil;

        JOptionPane.showMessageDialog(null, output, "Output Array",
                JOptionPane.INFORMATION_MESSAGE);
        System.exit(0);
    }
}