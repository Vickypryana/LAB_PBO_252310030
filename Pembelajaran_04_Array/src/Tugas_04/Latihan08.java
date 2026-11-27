package Tugas_04;

import javax.swing.JOptionPane;

public class Latihan08 {
    public static void main(String[] args) {
    	String[] field = {"Nama Lengkap", "Alamat", "No Telp"};

    	String[][] data = {
    	    {"Septian Cahyadi", "Dramaga cantik residence II, Bogor", "+62 899-9506-210"},
    	    {"Insan Mulia",     "Jl. Menanggal, Bogor",             "+62 819-3208-0875"},
    	    {"Edi Nurachmand",  "Tanaman Cimanggu Permai, Bogor",   "+62 856-9380-0384"}
    	};

    	String output = "";
    	for (int i = 0; i < data.length; i++) {
    	    for (int j = 0; j < field.length; j++) {
    	        output += field[j] + ": " + data[i][j] + "\n";
    	    }
    	    output += "\n";
    	}
    	JOptionPane.showMessageDialog(null, output, "Data Biodata",
    	        JOptionPane.INFORMATION_MESSAGE);
    }
}