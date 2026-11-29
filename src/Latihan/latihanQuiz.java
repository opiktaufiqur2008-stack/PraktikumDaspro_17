package Latihan;

import java.util.Scanner;

public class latihanQuiz {
    public static void main(String[] args) {
        Scanner opik = new Scanner(System.in);

        // Deklarasi variabel
        int jumlahTim;
        int jumlahPertandingan;
        int jumlahGol = 0;
        int totalGolTim = 0;
        double rataRataGol = 0;
        int totalSeluruhGol = 0;
        int golTerbanyak = -1;
        int timTerbanyak = 0;

        // Input jumlah tim
        do {
            System.out.print("Masukkan Jumlah Tim: ");
            jumlahTim = opik.nextInt();
            
            if (jumlahTim < 1) {
                System.out.println("Jumlah Tim Minimal 1 !");
            }
        } while (jumlahTim < 1);

        // Perulangan setiap tim
        for (int i = 1; i <= jumlahTim; i++) {
            
            // Inpput jumlah pertandingan
            do {
                System.out.print("\nTim " + i + " - jumlah pertandingan: ");
                jumlahPertandingan = opik.nextInt();
                
                if (jumlahPertandingan < 0) {
                    System.out.println("Tidak boleh negatif !");
                }
            } while (jumlahPertandingan < 0);
            
            // Perulangan setiap pertandingan
            for (int j = 1; j <= jumlahPertandingan; j++) {
                
                // Input jumlah gol
                do {
                    System.out.print("\nPertandingan " + j + " Jumlah Gol: ");
                    jumlahGol = opik.nextInt();
                    
                    if (jumlahGol < 0) {
                        System.out.println("Tidak boleh negatif");
                    }
                } while (jumlahGol < 0);

                totalGolTim += jumlahGol;
            }

            // Menghitung rata rata gol
            if (jumlahPertandingan > 0) {
                rataRataGol = (double) totalGolTim / jumlahPertandingan;
            }

             // Menampilkan hasil setiap tim
            System.out.println("Tim " + i
                    + " - pertandingan: " + jumlahPertandingan
                    + ", total gol: " + totalGolTim
                    + ", rata-rata gol: " + rataRataGol);

             // Menghitung total seluruh gol
            totalSeluruhGol += totalGolTim;

            // Mencari tim dengan gol terbanyak
             if (totalGolTim > golTerbanyak) {
                golTerbanyak = totalGolTim;
                timTerbanyak = i;
            }
        }

        // Menampilkan rekap akhir
        System.out.println("\n===== REKAP TURNAMEN =====");
        System.out.println("Total seluruh gol: " + totalSeluruhGol);
        System.out.println("Tim dengan gol terbanyak: " + timTerbanyak);

        opik.close();

    }
}
