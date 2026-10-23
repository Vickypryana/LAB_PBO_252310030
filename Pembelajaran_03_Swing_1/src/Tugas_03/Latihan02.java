package Tugas_03;

import javax.swing.JOptionPane;

class Biodata {
    private String fullname;
    private int usia;
    private String alamat;

    public void setBiodata(String fullname, int usia, String alamat) {
        this.fullname = fullname;
        this.usia = usia;
        this.alamat = alamat;
    }

    public String getFullname() { return fullname; }
    public int getUsia() { return usia; }
    public String getAlamat() { return alamat; }
}

public class Latihan02 {
    public static void main(String[] args) {
        Biodata biodata = new Biodata();

        String fullname = JOptionPane.showInputDialog(null,
                "Masukan Fullname:", "Form Input Biodata", JOptionPane.QUESTION_MESSAGE);
        String inputUsia = JOptionPane.showInputDialog(null,
                "Masukan Usia:", "Form Input Biodata", JOptionPane.QUESTION_MESSAGE);
        String alamat = JOptionPane.showInputDialog(null,
                "Masukan Alamat:", "Form Input Biodata", JOptionPane.QUESTION_MESSAGE);

        biodata.setBiodata(fullname, Integer.parseInt(inputUsia), alamat);

        JOptionPane.showMessageDialog(null,
                "Fullname : " + biodata.getFullname()
              + "\nUsia     : " + biodata.getUsia()
              + "\nAlamat   : " + biodata.getAlamat(),
                "Data Biodata", JOptionPane.INFORMATION_MESSAGE);
    }
}