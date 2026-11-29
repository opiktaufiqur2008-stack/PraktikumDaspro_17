package Latihan;

import java.util.Scanner;

public class latihanQuizKonser {
    public static void main(String[] args) {
        Scanner opik = new Scanner(System.in);

         int jumlahKategori;

        // Input jumlah kategori
        do {
            System.out.print("Masukkan jumlah kategori tiket: ");
            jumlahKategori = opik.nextInt();

            if (jumlahKategori < 1) {
                System.out.println("Jumlah kategori minimal 1!");
            }
        } while (jumlahKategori < 1);

        int totalSeluruhTiket = 0;
        int kategoriTerlaris = 0;
        int tiketTerbanyak = -1;

        // Perulangan setiap kategori
        for (int i = 1; i <= jumlahKategori; i++) {
            int jumlahPembeli;

            do {
                System.out.print("\nMasukkan jumlah pembeli kategori " + i + ": ");
                jumlahPembeli = opik.nextInt();

                if (jumlahPembeli < 0) {
                    System.out.println("Jumlah pembeli tidak boleh negatif!");
                }
            } while (jumlahPembeli < 0);

            int totalTiketKategori = 0;

            // Perulangan setiap pembeli
            for (int j = 1; j <= jumlahPembeli; j++) {
                int jumlahTiket;

                do {
                    System.out.print("Jumlah tiket pembeli ke-" + j + ": ");
                    jumlahTiket = opik.nextInt();

                    if (jumlahTiket < 0) {
                        System.out.println("Jumlah tiket tidak boleh negatif!");
                    }
                } while (jumlahTiket < 0);

                totalTiketKategori += jumlahTiket;
            }

            totalSeluruhTiket += totalTiketKategori;

            // Menampilkan total tiket setiap kategori
            System.out.println("Total tiket kategori " + i + ": "
                    + totalTiketKategori);

            // Mencari kategori dengan penjualan terbanyak
            // Jika sama, kategori dengan nomor terkecil dipilih
            if (totalTiketKategori > tiketTerbanyak) {
                tiketTerbanyak = totalTiketKategori;
                kategoriTerlaris = i;
            }

            // Menghitung rata-rata tiket per pembeli
            if (jumlahPembeli > 0) {
                double rataRata = (double) totalTiketKategori / jumlahPembeli;
                System.out.println("Rata-rata tiket per pembeli: "
                        + rataRata);
            } else {
                System.out.println("Tidak ada pembeli.");
            }
        }

        // Menampilkan hasil akhir
        System.out.println("\n===== HASIL PENJUALAN TIKET =====");
        System.out.println("Total seluruh tiket: " + totalSeluruhTiket);
        System.out.println("Kategori terlaris: " + kategoriTerlaris);
        System.out.println("Jumlah tiket terbanyak: " + tiketTerbanyak);

        opik.close();
    }
}
