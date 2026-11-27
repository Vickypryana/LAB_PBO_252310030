package Tugas_04;

import javax.swing.JOptionPane;
import java.util.ArrayList;

public class Latihan10 {
    public static void main(String[] args) {
        String[] field = {"Nama Lengkap", "Alamat", "No Telp"};

        ArrayList<String> data = new ArrayList<>();

        for (int i = 0; i < field.length; i++) {
            String isian = JOptionPane.showInputDialog(null,
                    "Masukan " + field[i] + ":", "Data array ke-" + i,
                    JOptionPane.QUESTION_MESSAGE);
            data.add(isian);
        }

        String output = "";
        for (int i = 0; i < field.length; i++) {
            output += field[i] + ": " + data.get(i) + "\n";
        }

        JOptionPane.showMessageDialog(null, output, "Message",
                JOptionPane.INFORMATION_MESSAGE);
        System.exit(0);
    }
}