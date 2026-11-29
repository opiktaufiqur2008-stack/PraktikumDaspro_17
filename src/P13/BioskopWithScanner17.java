package P13;

import java.util.Scanner;

public class BioskopWithScanner17 {
    public static void main(String[] args) {
        Scanner opik = new Scanner(System.in);
        int baris,kolom;
        String nama,pilihan;
        String[][]penonton = new String[4][2];

        while (true) {
            System.out.print("Masukkan nama: ");
            nama = opik.nextLine();

            System.out.print("Masukkan baris: ");
            baris = opik.nextInt();

            System.out.print("Masukkan kolom: ");
            kolom = opik.nextInt();
            opik.nextLine();

            penonton[baris - 1][kolom - 1] = nama;

            System.out.print("Input penonton lainnya? (y/n): ");
            pilihan = opik.nextLine();

            if (pilihan.equalsIgnoreCase("n")) {
                break;
            }
        }
    }
}
