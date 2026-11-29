package Latihan;

import java.util.Scanner;

public class latihanNestedLoop {
    public static void main(String[] args) {
        Scanner opik = new Scanner(System.in);

        int jumlahToko;
        do {
            System.out.print("Masukkan Jumlah Toko: ");
            jumlahToko = opik.nextInt();
            if (jumlahToko < 1) {
                System.out.println("jumlah Toko Minimal 1");
            }
        } while (jumlahToko < 1);

        for (int i = 1; i < jumlahToko; i++) {
            int jumlahPelanggan;
            do {
                System.out.print("\nToko " + i + " - jumlah pelanggan: ");
                jumlahPelanggan = opik.nextInt();
                if (jumlahPelanggan < 0 ) {
                    System.out.println("Jumlah Jumlah Pelanggan Tidak Boleh Negatif! ");
                }
            } while (jumlahPelanggan < 0);
            
            int jumlahBarangToko;
            
            for (int t = 1; t <= jumlahPelanggan; t++) {
                int barang;
                do {
                    System.out.print("  Pelanggan " + i + " - jumlah barang: ");
                    barang = opik.nextInt();
    
                    if (barang < 0) {
                        System.out.println(" tidak boleh negatif!");
                    }
                } while (barang <0);

                
            }

        }

    }
}
