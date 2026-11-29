package uts;

import java.util.Scanner;
public class remidiQuiz {
    public static void main(String[] args) {
        Scanner opik = new Scanner(System.in);
        
        int hargaNasi = 12500;
        int modal = 350000;
        int jumlahPegawai = 5;
        double jamOperasi = 6;

        System.out.print("MAsukkan jumlah nasi kotak : ");
        int nasiKotak = opik.nextInt();

        int pendapatan = nasiKotak * hargaNasi;
        int laba = pendapatan - modal;
        int bagiaTiapPegawai = laba / jumlahPegawai;
        int sisaKas = laba % jumlahPegawai;
        double rataRataPerJam = (double) pendapatan / jamOperasi;

        System.out.println("pendapatan  :" + pendapatan);
        System.out.println("laba :" + laba);
        System.out.println("bagian tiap pegawai :" + bagiaTiapPegawai);
        System.out.println("sisa kas :" + sisaKas);
        System.out.printf("rata rata per jam : %.2f%n", rataRataPerJam);
    }
}