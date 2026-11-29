package P10;

// import java.util.Scanner;
// public class percobaanDaspro {
//     // public static void main(String[] args) {
//     //     Scanner opik = new Scanner(System.in);
        
//     //     int jumlahTerjual, julah_produk = 3 ,totalPerProduk, jumlah_hari = 4, totalPenjualan = 0;

//     //     for (int i = 0; i < julah_produk; i++) {
//     //         for (int j = 0; j < jumlah_hari; j++) {
//     //             System.out.print("Masukkan jumlah terjual : ");
//     //             jumlahTerjual = opik.nextInt();
                
//     //             totalPenjualan +=jumlahTerjual;

//     //         }
//     //         System.out.println("Total penjualan produk ke " + i + ":" + totalPenjualan);
            
//     //     }
//     // }
//     package Pertemuan10;

import java.util.Scanner;

public class RekapPenjualan24 {
    public static void main(String[] args) {
        Scanner opik = new Scanner(System.in);

        int produkTerjual, totalPnjlnPerProduk = 0, totalPnjlSlrh = 0, jumlahProduk = 3, jumlahHari = 4;

        for (int j = 1; j <= jumlahHari; j++) {
            for (int i = 1; i <= jumlahProduk; i++) {
                System.out.print("Masukkan jumlah terjual produk ke " + i + ":");
                produkTerjual = opik.nextInt();

                totalPnjlnPerProduk += produkTerjual;

            }
            System.out.println("total penjualan produk hari ke " + j + ":" + totalPnjlnPerProduk);
            totalPnjlSlrh += totalPnjlnPerProduk;

            totalPnjlnPerProduk = 0;
            System.out.println("Total penjualan seluruh sementara:" + totalPnjlSlrh);
        }
        System.out.println("Total seluruh penjualan :" + totalPnjlSlrh);

        // for (int i = 1; i <= jumlahProduk; i++) {
        // for (int j = 0; j < jumlahHari; j++) {
        // System.out.print("Masukkan jumlah terjual :");
        // produkTerjual = alka.nextInt();

        // totalPnjlnPerProduk += produkTerjual;

        // }
        // System.out.println("total penjualan produk ke " + i + ":" +
        // totalPnjlnPerProduk);
        // totalPnjlSlrh += totalPnjlnPerProduk;

        // totalPnjlnPerProduk = 0;
        // System.out.println("Total penjualan seluruh sementara:" + totalPnjlSlrh);
        // }
        // System.out.println("Total seluruh penjualan :" + totalPnjlSlrh);
        opik.close();
    }
}
// }
