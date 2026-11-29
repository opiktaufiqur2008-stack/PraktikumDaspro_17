package P10;

import java.util.Scanner;

public class rekapPenjualan17 {
    public static void main(String[] args) {
        Scanner opik = new Scanner(System.in);

        int jumlahTerjual,jumlahProduk=3,totalPerProduk = 0,jumlahHari=4,totalPenjualan=0;

        for (int i = 0; i <= jumlahProduk; i++) {
            for (int j = 0; j <= jumlahHari; j++) {
                System.out.print("Masukkan jumlah terjual " + i + ":");
                jumlahTerjual = opik.nextInt();

                totalPenjualan += jumlahTerjual;
            }
            System.out.println("Total penjualan produk ke " + i + ":" + totalPerProduk);
            totalPenjualan += totalPerProduk;

            totalPerProduk = 0;
            System.out.println("Total penjualan sementara: " + totalPenjualan);
        }

        opik.close();
    }
}
