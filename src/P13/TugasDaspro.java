package P13;

import java.util.Scanner;

public class TugasDaspro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Deklarasi array 2 dimensi
        int[][] survei = new int[10][6];

        // Variabel untuk menghitung total keseluruhan
        int totalKeseluruhan = 0;

        // a. Menyimpan hasil survei
        System.out.println("=== INPUT DATA SURVEI ===");

        for (int i = 0; i < 10; i++) {
            System.out.println("\nResponden ke-" + (i + 1));

            for (int j = 0; j < 6; j++) {
                do {
                    System.out.print("Pertanyaan ke-" + (j + 1) + " (1-5): ");
                    survei[i][j] = sc.nextInt();

                    if (survei[i][j] < 1 || survei[i][j] > 5) {
                        System.out.println("Masukkan nilai antara 1-5!");
                    }

                } while (survei[i][j] < 1 || survei[i][j] > 5);

                totalKeseluruhan += survei[i][j];
            }
        }

        // b. Menghitung rata-rata setiap responden
        System.out.println("\n=== RATA-RATA SETIAP RESPONDEN ===");

        for (int i = 0; i < 10; i++) {
            int totalResponden = 0;

            for (int j = 0; j < 6; j++) {
                totalResponden += survei[i][j];
            }

            double rataResponden = (double) totalResponden / 6;

            System.out.println("Responden ke-" + (i + 1)
                    + " : " + rataResponden);
        }

        // c. Menghitung rata-rata setiap pertanyaan
        System.out.println("\n=== RATA-RATA SETIAP PERTANYAAN ===");

        for (int j = 0; j < 6; j++) {
            int totalPertanyaan = 0;

            for (int i = 0; i < 10; i++) {
                totalPertanyaan += survei[i][j];
            }

            double rataPertanyaan = (double) totalPertanyaan / 10;

            System.out.println("Pertanyaan ke-" + (j + 1)
                    + " : " + rataPertanyaan);
        }

        // d. Menghitung rata-rata keseluruhan
        double rataKeseluruhan = (double) totalKeseluruhan / 60;

        System.out.println("\n=== RATA-RATA KESELURUHAN ===");
        System.out.println("Rata-rata seluruh survei : "
                + rataKeseluruhan);

        sc.close();
    }
}
