package P14;

import java.util.Scanner;

public class Kafe17 {
    public static void Menu(String namaPelanggan, boolean isMember,int jamKunjung) {
        System.out.println("\nSelamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }
         if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman!");
        }

        System.out.println("====== MENU RESTO KAFE ======");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappucino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("=============================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }
    public static int hitungTotalHarga17(int pilihanMenu, int banyakItem){
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }
    public static void main(String[] args) {
       Scanner opik = new Scanner(System.in);
       Menu("Andi", true, 15);
       int totalBayar = 0;
       String tambah = null;
       // MODIFIKASI A:
        // Menggunakan perulangan agar bisa memesan beberapa menu
       do {
           System.out.print("\nMasukkan nomor menu yang ingin Anda pesan: ");
           int pilihanMenu = opik.nextInt();
            // MODIFIKASI B:
            // Memeriksa apakah nomor menu tersedia
           if (pilihanMenu <1 || pilihanMenu >6) {
            System.out.println("Menu tidak tersedia");
            continue;
           }

           System.out.print("Masukkan jumlah item yang ingin dipesan: ");
           int banyakItem = opik.nextInt();
           
           int harga = hitungTotalHarga17(pilihanMenu, banyakItem);
           totalBayar += harga;
           
           System.out.print("Apakah ingin memesan menu lain? (y/n): ");
           tambah = opik.next();
        
       } while (tambah.equalsIgnoreCase("y"));
       System.out.println("Total harga untuk pesanan Anda: Rp " + totalBayar);
       
       opik.close();
    }
}
