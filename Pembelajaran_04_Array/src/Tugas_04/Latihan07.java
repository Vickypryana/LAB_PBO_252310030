package Tugas_04;

import javax.swing.JOptionPane;

public class Latihan07 {
    public static void main(String[] args) {
        long npm = 252310030;

        int[][] A = new int[2][2];
        int[][] B = new int[2][2];
        int[][] C = new int[2][2];

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                String input = JOptionPane.showInputDialog(null,
                        "Masukan angka:", "Matrix A[" + i + "][" + j + "]",
                        JOptionPane.QUESTION_MESSAGE);
                A[i][j] = Integer.parseInt(input);
            }
        }
        
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                String input = JOptionPane.showInputDialog(null,
                        "Masukan angka:", "Matrix B[" + i + "][" + j + "]",
                        JOptionPane.QUESTION_MESSAGE);
                B[i][j] = Integer.parseInt(input);
            }
        }
        
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                if (npm % 2 == 0) {
                    C[i][j] = A[i][j] - B[i][j];
                } else {
                    C[i][j] = A[i][j] + B[i][j];
                }
            }
        }

        String output = "Matrix C (" + (npm % 2 == 0 ? "A - B" : "A + B") + "):\n";
        for (int i = 0; i < 2; i++) {
            output += C[i][0] + "  " + C[i][1] + "\n";
        }

        JOptionPane.showMessageDialog(null, output, "Output Matrix C",
                JOptionPane.INFORMATION_MESSAGE);
        System.exit(0);
    }
}