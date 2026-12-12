package P15;

import java.util.Scanner;

public class Pegawai17 {
    public static int cariJamTerbanyak(int[] jamPegawai) {
        int maxJam = jamPegawai[0];
        int j = 1;

        while (j < 5) {
            if (jamPegawai[j] > maxJam) {
                maxJam = jamPegawai[j];
            }
            j++;
        }
        return maxJam;
    }

    public static String tentukanStatusLembur(int totalJam) {
        String status;

        if (totalJam > 40) {
            status = "LEMBUR";
        } else {
            status = "TIDAK LEMBUR";
        }

        return status;
    }

    public static void main(String[] args) {
        Scanner opik = new Scanner(System.in);

        int jumlahPegawai;
        int i, j;
        int totalJamPegawai;
        int jamTerbanyak;
        String statusLembur;

        int[] totalPerHari = {0, 0, 0, 0, 0};

        int hariTertinggi = 1;
        int maxJamHari = 0;

        System.out.print("Masukkan jumlah pegawai: ");
        jumlahPegawai = opik.nextInt();

        String[] nama = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];

        i = 0;

        while (i < jumlahPegawai) {

            System.out.println("\nPegawai ke-" + (i + 1));

            System.out.print("Masukkan nama pegawai: ");
            nama[i] = opik.next();

            totalJamPegawai = 0;
            j = 0;

            while (j < 5) {

                System.out.print("Jam kerja hari ke-" + (j + 1) + ": ");
                jamKerja[i][j] = opik.nextInt();

                if (jamKerja[i][j] >= 0 && jamKerja[i][j] <= 12) {

                    totalJamPegawai = totalJamPegawai + jamKerja[i][j];
                    totalPerHari[j] = totalPerHari[j] + jamKerja[i][j];

                    j++;

                } else {
                    System.out.println("Jam tidak valid, ulangi!");
                }
            }

            jamTerbanyak = cariJamTerbanyak(jamKerja[i]);
            statusLembur = tentukanStatusLembur(totalJamPegawai);

            System.out.println("\nNama Pegawai: " + nama[i]);
            System.out.println("Jam kerja terbanyak: " + jamTerbanyak);
            System.out.println("Status: " + statusLembur);

            i++;
        }

        maxJamHari = totalPerHari[0];
        hariTertinggi = 1;
        j = 0;

        while (j < 5) {

            System.out.println("Hari ke-" + (j + 1) +": " + totalPerHari[j] + " jam");

            if (totalPerHari[j] > maxJamHari) {
                maxJamHari = totalPerHari[j];
                hariTertinggi = j + 1;
            }

            j++;
        }
        System.out.println("\nHari tertinggi: Hari ke-" + hariTertinggi);

        opik.close();
    }
}