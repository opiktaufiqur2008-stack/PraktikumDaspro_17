package Latihan;

import java.util.Scanner;

public class RekapProduksiRoti {
    public static void main(String[] args) {
        Scanner opik = new Scanner(System.in);

        int jumlahPabrik;

        // Input jumlah pabrik
        
        do {
            System.out.print("Masukkan jumlah pabrik: ");
            jumlahPabrik = opik.nextInt();

            if (jumlahPabrik < 1) {
                System.out.println("Jumlah pabrik minimal 1!");
            }
        } while (jumlahPabrik < 1);

        int totalSeluruhProduksi = 0;
        int pabrikTerbanyak = 0;
        int produksiTerbanyak = -1;

        // Perulangan setiap pabrik
        for (int i = 1; i <= jumlahPabrik; i++) {
            int jumlahHari;

            System.out.println("\n=== PABRIK " + i + " ===");

            // Input jumlah hari produksi
            do {
                System.out.print("Masukkan jumlah hari produksi: ");
                jumlahHari = opik.nextInt();

                if (jumlahHari < 1) {
                    System.out.println("Jumlah hari minimal 1!");
                }
            } while (jumlahHari < 1);

            int totalProduksiPabrik = 0;

            // Perulangan setiap hari
            for (int j = 1; j <= jumlahHari; j++) {
                int jumlahRoti;

                // Input jumlah roti
                do {
                    System.out.print("Produksi hari ke-" + j + ": ");
                    jumlahRoti = opik.nextInt();

                    if (jumlahRoti < 0) {
                        System.out.println("Jumlah roti tidak boleh negatif!");
                    }
                } while (jumlahRoti < 0);

                totalProduksiPabrik += jumlahRoti;
            }

            // Menghitung total seluruh produksi
            totalSeluruhProduksi += totalProduksiPabrik;

            // Menghitung rata-rata produksi
            double rataRata = (double) totalProduksiPabrik / jumlahHari;

            // Menampilkan hasil setiap pabrik
            System.out.println("Total produksi: "
                    + totalProduksiPabrik + " roti");

            System.out.printf("Rata-rata produksi per hari: %.2f roti%n",
                    rataRata);

            // Mencari pabrik dengan produksi terbanyak
            if (totalProduksiPabrik > produksiTerbanyak) {
                produksiTerbanyak = totalProduksiPabrik;
                pabrikTerbanyak = i;
            }
        }

        // Menampilkan hasil akhir
        System.out.println("\n===== HASIL AKHIR =====");
        System.out.println("Total seluruh produksi: "
                + totalSeluruhProduksi + " roti");

        System.out.println("Pabrik dengan produksi terbanyak: Pabrik "
                + pabrikTerbanyak);

        System.out.println("Jumlah produksi tertinggi: "
                + produksiTerbanyak + " roti");

        opik.close();
    }
}
