package P10;
// Uji wajib  jumlahToko 2 + (17 mod 3) = 4
import java.util.Scanner;

public class Tugas317 {
    public static void main(String[] args) {
        Scanner opik = new Scanner(System.in);

        // int jumlahToko;
        // do {
        //     System.out.print("Masukkan jumlah toko: ");
        //     jumlahToko = opik.nextInt();
        //     if (jumlahToko < 1) {
        //         System.out.println("Jumlah toko minimal 1!");
        //     }
        // } while (jumlahToko < 1);

        // int totalSeluruh = 0;
        // int tokoTerbanyak = 0;
        // int barangTerbanyak = -1;

        // for (int t = 1; t <= jumlahToko; t++) {
        //     int jumlahPelanggan;
        //     do {
        //         System.out.print("\nToko " + t + " - jumlah pelanggan: ");
        //         jumlahPelanggan = opik.nextInt();
        //         if (jumlahPelanggan < 0) {
        //             System.out.println("Tidak boleh negatif!");
        //         }
        //     } while (jumlahPelanggan < 0);

        //     int totalBarangToko = 0;

        //     for (int p = 1; p <= jumlahPelanggan; p++) {
        //         int barang;
        //         do {
        //             System.out.print("  Pelanggan " + p + " - jumlah barang: ");
        //             barang = opik.nextInt();
        //             if (barang < 0) {
        //                 System.out.println("  Tidak boleh negatif!");
        //             }
        //         } while (barang < 0);

        //         totalBarangToko += barang;
        //     }
        //     System.out.println("Toko " + t + " - pelanggan: " + jumlahPelanggan
        //             + ", total barang: " + totalBarangToko);

        //     totalSeluruh += totalBarangToko;

        //     if (totalBarangToko > barangTerbanyak) {
        //         barangTerbanyak = totalBarangToko;
        //         tokoTerbanyak = t;
        //     }
        // }
        // System.out.println("\n===== REKAP =====");
        // System.out.println("Total barang seluruh toko: " + totalSeluruh);
        // System.out.println("Toko dengan barang terbanyak: " + tokoTerbanyak);
        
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
