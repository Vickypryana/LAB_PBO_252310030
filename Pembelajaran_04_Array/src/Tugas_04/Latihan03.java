package Tugas_04;

import javax.swing.JOptionPane;

public class Latihan03 {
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

        String output = "";
        for (int i = 0; i < jumlah; i++) {
            output += "x[" + i + "]=" + nilai[i] + "\n";
        }

        JOptionPane.showMessageDialog(null, output, "Output Array",
                JOptionPane.INFORMATION_MESSAGE);
        System.exit(0);
    }
}