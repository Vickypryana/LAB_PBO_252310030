package Tugas_04;

import javax.swing.JOptionPane;

public class Latihan06 {
    public static void main(String[] args) {
    	int[][] A = new int[2][2];
    	int[][] B = new int[2][2];

    	for (int i = 0; i < 2; i++)
    	    for (int j = 0; j < 2; j++)
    	        A[i][j] = Integer.parseInt(JOptionPane.showInputDialog(null,
    	                "Masukan angka:", "Matrix A[" + i + "][" + j + "]",
    	                JOptionPane.QUESTION_MESSAGE));

    	for (int i = 0; i < 2; i++)
    	    for (int j = 0; j < 2; j++)
    	        B[i][j] = Integer.parseInt(JOptionPane.showInputDialog(null,
    	                "Masukan angka:", "Matrix B[" + i + "][" + j + "]",
    	                JOptionPane.QUESTION_MESSAGE));

    	String output = "Matrix A:\n";
    	for (int i = 0; i < 2; i++)
    	    output += A[i][0] + "  " + A[i][1] + "\n";
    	output += "\nMatrix B:\n";
    	for (int i = 0; i < 2; i++)
    	    output += B[i][0] + "  " + B[i][1] + "\n";

    	JOptionPane.showMessageDialog(null, output, "Output Matrix",
    	        JOptionPane.INFORMATION_MESSAGE);
    }
}