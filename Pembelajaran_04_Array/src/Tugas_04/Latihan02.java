package Tugas_04;

public class Latihan02 {
    public static void main(String[] args) {
        int[] nilai = new int[5];

        for (int i = 0; i < nilai.length; i++) {
            nilai[i] = i * 10;
        }

        System.out.println("Isi array:");
        for (int i = 0; i < nilai.length; i++) {
            System.out.println("nilai[" + i + "] = " + nilai[i]);
        }
    }
}