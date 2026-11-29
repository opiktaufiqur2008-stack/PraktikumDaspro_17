package P4;

import java.util.Scanner;
public class remidiQuiz {
    public static void main(String[] args) {
        Scanner opik = new Scanner(System.in);

        int sepuluhKg = 70000;
        int perKg = 6000;
        int biayaPewangi = 2500;

        System.out.print("Masukkan nama pelanggan : ");
        String nama= opik.nextLine();
        System.out.print("Masukkan jumlah berat cucian : ");
        int berat= opik.nextInt();
        System.out.print("Apakah berat cucian sepuluh kilogram pertama (true/false)");
        boolean pertama = opik.nextBoolean();

        int beratKelebihan = sepuluhKg + perKg + biayaPewangi;
        // int beratKelebihan;
        int biayakelebihan = berat * perKg + biayaPewangi ;
        int totalTagihan= biayakelebihan + biayaPewangi;
        
        System.out.println("Berat Kelebihan diatas paket :" + beratKelebihan);
        System.out.println("biaya kelebihan :" + biayakelebihan);
        System.out.println("Total tagihan : " + totalTagihan);

        opik.close();
    }
}